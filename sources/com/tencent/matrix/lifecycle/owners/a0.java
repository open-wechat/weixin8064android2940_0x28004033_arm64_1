package com.tencent.matrix.lifecycle.owners;

import android.app.Activity;
import com.tencent.matrix.lifecycle.IForegroundStatefulOwner;
import java.util.WeakHashMap;

/* loaded from: classes11.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f34120d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(Activity activity) {
        super(1);
        this.f34120d = activity;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        WeakHashMap receiver = (WeakHashMap) obj;
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        receiver.remove(this.f34120d);
        if (receiver.isEmpty()) {
            IForegroundStatefulOwner iForegroundStatefulOwner = f0.f34144m;
            if (iForegroundStatefulOwner == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner.AsyncOwner");
            }
            ((ProcessUILifecycleOwner$AsyncOwner) iForegroundStatefulOwner).turnOffAsync();
        }
        return oh5.f0.f319900a;
    }
}
