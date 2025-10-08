package com.tencent.matrix.lifecycle.owners;

import android.app.Activity;
import java.util.WeakHashMap;

/* loaded from: classes11.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f34181d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(Activity activity) {
        super(1);
        this.f34181d = activity;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        WeakHashMap receiver = (WeakHashMap) obj;
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        return receiver.put(this.f34181d, f0.f34137f);
    }
}
