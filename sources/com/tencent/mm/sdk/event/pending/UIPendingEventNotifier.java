package com.tencent.mm.sdk.event.pending;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.n;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ws4.a;
import ws4.b;
import ws4.h;
import ws4.i;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B%\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\f\u0010\rJ\b\u0010\u0005\u001a\u00020\u0004H\u0007\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/sdk/event/pending/UIPendingEventNotifier;", "Lws4/a;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/x;", "Loh5/f0;", "onDestroy", "", "delay", "Lws4/b;", "handler", "Landroidx/lifecycle/y;", "lifecycleOwner", "<init>", "(JLws4/b;Landroidx/lifecycle/y;)V", "wechat-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public class UIPendingEventNotifier<T extends a> implements x {

    /* renamed from: d, reason: collision with root package name */
    public final long f181905d;

    /* renamed from: e, reason: collision with root package name */
    public final b f181906e;

    /* renamed from: f, reason: collision with root package name */
    public final y f181907f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f181908g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f181909h;

    /* renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f181910i;

    /* renamed from: m, reason: collision with root package name */
    public final n3 f181911m;

    /* renamed from: n, reason: collision with root package name */
    public final q3 f181912n;

    public UIPendingEventNotifier(long j16, b handler, y lifecycleOwner) {
        o.g(handler, "handler");
        o.g(lifecycleOwner, "lifecycleOwner");
        this.f181905d = j16;
        this.f181906e = handler;
        this.f181907f = lifecycleOwner;
        if (j16 <= 0) {
            throw new IllegalArgumentException("not allow use zero or smaller delay");
        }
        zs4.b.g(new h(this));
        this.f181908g = new Object();
        this.f181909h = new HashMap();
        this.f181910i = new AtomicBoolean(false);
        i iVar = new i(this);
        this.f181911m = iVar;
        this.f181912n = new q3(ee5.b.b(), iVar);
    }

    public final void a(a event, boolean z16) {
        o.g(event, "event");
        if (this.f181907f.getLifecycle().b() != n.DESTROYED) {
            synchronized (this.f181908g) {
                a aVar = (a) this.f181909h.get(event.getKey());
                if (aVar != null) {
                    HashMap map = this.f181909h;
                    String key = aVar.getKey();
                    a aVarMergeEvent = aVar.mergeEvent(event);
                    o.e(aVarMergeEvent, "null cannot be cast to non-null type T of com.tencent.mm.sdk.event.pending.UIPendingEventNotifier.doNotify$lambda$6$lambda$4");
                    if (((a) map.put(key, aVarMergeEvent)) == null) {
                    }
                }
            }
            if (!z16) {
                m2.j("MicroMsg.Mvvm.UIPendingEventNotifier", "send message 0", null);
                this.f181912n.sendEmptyMessage(0);
                return;
            }
            AtomicBoolean atomicBoolean = this.f181910i;
            if (atomicBoolean.get()) {
                return;
            }
            m2.j("MicroMsg.Mvvm.UIPendingEventNotifier", "send pending message 0", null);
            atomicBoolean.set(true);
            this.f181912n.sendEmptyMessageDelayed(0, this.f181905d);
        }
    }

    @l0(m.ON_DESTROY)
    public final void onDestroy() {
        this.f181912n.removeCallbacksAndMessages(null);
        this.f181910i.set(false);
        synchronized (this.f181908g) {
            this.f181909h.clear();
        }
    }
}
