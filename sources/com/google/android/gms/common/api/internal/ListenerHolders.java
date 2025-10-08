package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes11.dex */
public class ListenerHolders {
    private final Set<ListenerHolder<?>> zzlm = Collections.newSetFromMap(new WeakHashMap());

    public static <L> ListenerHolder<L> createListenerHolder(L l16, Looper looper, String str) {
        Preconditions.checkNotNull(l16, "Listener must not be null");
        Preconditions.checkNotNull(looper, "Looper must not be null");
        Preconditions.checkNotNull(str, "Listener type must not be null");
        return new ListenerHolder<>(looper, l16, str);
    }

    public static <L> ListenerHolder.ListenerKey<L> createListenerKey(L l16, String str) {
        Preconditions.checkNotNull(l16, "Listener must not be null");
        Preconditions.checkNotNull(str, "Listener type must not be null");
        Preconditions.checkNotEmpty(str, "Listener type must not be empty");
        return new ListenerHolder.ListenerKey<>(l16, str);
    }

    public final void release() {
        Iterator<ListenerHolder<?>> it = this.zzlm.iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.zzlm.clear();
    }

    public final <L> ListenerHolder<L> zza(L l16, Looper looper, String str) {
        ListenerHolder<L> listenerHolderCreateListenerHolder = createListenerHolder(l16, looper, str);
        this.zzlm.add(listenerHolderCreateListenerHolder);
        return listenerHolderCreateListenerHolder;
    }
}
