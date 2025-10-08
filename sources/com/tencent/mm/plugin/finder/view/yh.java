package com.tencent.mm.plugin.finder.view;

import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.jp1;
import wq4.o15;

/* loaded from: classes3.dex */
public final class yh implements zb5.d0 {

    /* renamed from: a */
    public final /* synthetic */ Intent f125377a;

    /* renamed from: b */
    public final /* synthetic */ String f125378b;

    public yh(Intent intent, String str) {
        this.f125377a = intent;
        this.f125378b = str;
    }

    @Override // zb5.d0
    public void b(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
        o15 o15Var = new o15();
        jp1 liveInfo = finderObject.getLiveInfo();
        o15Var.set(1, Long.valueOf(liveInfo != null ? liveInfo.getLong(0) : 0L));
        ((com.tencent.mm.feature.finder.live.v4) x0Var).Zb(this.f125377a, this.f125378b, o15Var);
    }
}
