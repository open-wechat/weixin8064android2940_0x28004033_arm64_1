package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Context;
import com.tencent.mm.ui.MMActivity;
import java.util.HashMap;
import pp2.qa;
import wq4.al2;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class h3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f117714d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v2 f117715e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f117716f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f117717g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ n3 f117718h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(b4 b4Var, v2 v2Var, int i16, boolean z16, n3 n3Var) {
        super(2);
        this.f117714d = b4Var;
        this.f117715e = v2Var;
        this.f117716f = i16;
        this.f117717g = z16;
        this.f117718h = n3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).intValue();
        int i16 = this.f117716f;
        v2 v2Var = this.f117715e;
        b4 b4Var = this.f117714d;
        if (iIntValue != 0) {
            b4Var.c(v2Var, iIntValue == 1 ? 1 : 2, i16);
        }
        if (this.f117717g) {
            HashMap map = new HashMap();
            map.put("finder_username", b4Var.f117628a);
            String string = v2Var.f117910a.getString(8);
            if (string == null) {
                string = "";
            }
            map.put("activityId", string);
            bv4.m mVarC = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            yc2.r1 r1Var = yc2.r1.D1;
            al2 al2Var = b4Var.f117631d;
            qa.w4(qaVar, r1Var, map, al2Var.getString(1), String.valueOf(al2Var.getInteger(5)), null, null, false, 112, null);
            rv1 rv1Var = v2Var.f117910a;
            String string2 = rv1Var.getString(8);
            String str = string2 == null ? "" : string2;
            String string3 = rv1Var.getString(4);
            ma5.g gVarJ = new g32.t1(str, null, null, 0L, 0L, string3 == null ? "" : string3, 1, false, 158, null).j();
            Context context = b4Var.f117629b;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            gVarJ.m((MMActivity) context);
            gVarJ.K(new s3(b4Var));
        }
        b4.b(b4Var);
        this.f117718h.notifyItemChanged(i16);
        return oh5.f0.f319900a;
    }
}
