package com.google.android.gms.common.api.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes11.dex */
public final class ListenerHolder<L> {
    private final zza zzlh;
    private volatile L zzli;
    private final ListenerKey<L> zzlj;

    public static final class ListenerKey<L> {
        private final L zzli;
        private final String zzll;

        public ListenerKey(L l16, String str) {
            this.zzli = l16;
            this.zzll = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ListenerKey)) {
                return false;
            }
            ListenerKey listenerKey = (ListenerKey) obj;
            return this.zzli == listenerKey.zzli && this.zzll.equals(listenerKey.zzll);
        }

        public final int hashCode() {
            return (System.identityHashCode(this.zzli) * 31) + this.zzll.hashCode();
        }
    }

    public interface Notifier<L> {
        void notifyListener(L l16);

        void onNotifyListenerFailed();
    }

    public final class zza extends Handler {
        public zza(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Preconditions.checkArgument(message.what == 1);
            ListenerHolder.this.notifyListenerInternal((Notifier) message.obj);
        }
    }

    public ListenerHolder(Looper looper, L l16, String str) {
        this.zzlh = new zza(looper);
        this.zzli = (L) Preconditions.checkNotNull(l16, "Listener must not be null");
        this.zzlj = new ListenerKey<>(l16, Preconditions.checkNotEmpty(str));
    }

    public final void clear() {
        this.zzli = null;
    }

    public final ListenerKey<L> getListenerKey() {
        return this.zzlj;
    }

    public final boolean hasListener() {
        return this.zzli != null;
    }

    public final void notifyListener(Notifier<? super L> notifier) {
        Preconditions.checkNotNull(notifier, "Notifier must not be null");
        this.zzlh.sendMessage(this.zzlh.obtainMessage(1, notifier));
    }

    public final void notifyListenerInternal(Notifier<? super L> notifier) {
        L l16 = this.zzli;
        if (l16 == null) {
            notifier.onNotifyListenerFailed();
            return;
        }
        try {
            notifier.notifyListener(l16);
        } catch (RuntimeException e16) {
            notifier.onNotifyListenerFailed();
            throw e16;
        }
    }
}
