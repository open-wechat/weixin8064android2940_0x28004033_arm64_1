package com.tencent.mm.mj_template.sns.compose.widget;

import com.tencent.mm.R;

/* loaded from: classes12.dex */
public final class v3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f66179d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(boolean z16) {
        super(1);
        this.f66179d = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String strR;
        u2.o0 semantics = (u2.o0) obj;
        kotlin.jvm.internal.o.g(semantics, "$this$semantics");
        if (this.f66179d) {
            strR = is4.a.r(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.d_);
            kotlin.jvm.internal.o.d(strR);
        } else {
            strR = is4.a.r(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.f45816db);
            kotlin.jvm.internal.o.d(strR);
        }
        ki5.v[] vVarArr = u2.l0.f369072a;
        u2.l0.f369073b.a(semantics, u2.l0.f369072a[0], strR);
        return oh5.f0.f319900a;
    }
}
