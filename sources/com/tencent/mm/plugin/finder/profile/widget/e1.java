package com.tencent.mm.plugin.finder.profile.widget;

import android.view.View;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.HashMap;
import pp2.qa;
import wq4.al2;
import wq4.rv1;
import wq4.ym2;
import yc2.n4;

/* loaded from: classes2.dex */
public final class e1 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s1 f117683a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f117684b;

    public e1(s1 s1Var, String str) {
        this.f117683a = s1Var;
        this.f117684b = str;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        int i16;
        rv1 rv1Var;
        String string;
        ym2 ym2VarA;
        String string2;
        String string3;
        kotlin.jvm.internal.o.g(view, "view");
        s1 s1Var = this.f117683a;
        boolean z17 = s1Var.B;
        String str = this.f117684b;
        if (z17) {
            HashMap map = new HashMap();
            map.put("finder_username", str);
            map.put("activityId", s1Var.C);
            bv4.m mVarC = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.w4((qa) mVarC, yc2.r1.D1, map, s1Var.f117850c.getString(1), String.valueOf(s1Var.f117850c.getInteger(5)), null, null, false, 112, null);
        }
        if (z16) {
            String str2 = this.f117684b;
            if (s1Var.f117856i.getVisibility() == 0) {
                com.tencent.mm.plugin.finder.profile.uic.j2 j2Var = (com.tencent.mm.plugin.finder.profile.uic.j2) s1Var.f117852e.get(str2);
                String string4 = null;
                rv1 rv1Var2 = j2Var != null ? j2Var.f116962e : null;
                String str3 = (rv1Var2 == null || (string3 = rv1Var2.getString(3)) == null) ? "" : string3;
                String str4 = (rv1Var2 == null || (string2 = rv1Var2.getString(4)) == null) ? "" : string2;
                lf0.g gVar = new lf0.g();
                if (rv1Var2 != null && (ym2VarA = md2.o.a(rv1Var2)) != null) {
                    string4 = ym2VarA.getString(1);
                }
                gVar.h("coupon_id", string4);
                gVar.o("ui_position", 1);
                lf0.g gVar2 = new lf0.g();
                gVar2.s("source_type", 0);
                gVar2.o("notice_type", 1);
                gVar2.s("ref_page_type", s1Var.H);
                y00.w0 w0Var = (y00.w0) bv4.n0.c(y00.w0.class);
                n4 n4Var = n4.f434172e;
                String str5 = s1Var.f117853f;
                String string5 = gVar2.toString();
                String string6 = gVar.toString();
                long jD = s1Var.d();
                int iC = s1Var.c();
                kotlin.jvm.internal.o.d(w0Var);
                i16 = 4;
                y00.w0.f4(w0Var, n4Var, str2, 0L, 0, str5, null, null, null, null, str3, string5, str4, string6, jD, iC, null, 33248, null);
            } else {
                i16 = 4;
            }
            if (s1Var.d() != 0) {
                fk2.i0 i0Var = fk2.i0.f230361a;
                al2 al2Var = s1Var.f117850c;
                FinderItem finderItemH = cl2.k.f24702a.h(s1Var.d());
                com.tencent.mm.plugin.finder.profile.uic.j2 j2Var2 = (com.tencent.mm.plugin.finder.profile.uic.j2) s1Var.f117852e.get(str);
                fk2.i0.e(i0Var, al2Var, finderItemH, 82, (j2Var2 == null || (rv1Var = j2Var2.f116962e) == null || (string = rv1Var.getString(i16)) == null) ? "" : string, 0, 16, null);
            }
        }
    }
}
