package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Context;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import java.util.HashMap;
import pp2.h7;
import pp2.qa;
import wq4.al2;
import wq4.rv1;
import wq4.ym2;
import yc2.n4;

/* loaded from: classes2.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rv1 f117878d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f117879e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f117880f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f117881g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f117882h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f117883i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(rv1 rv1Var, s1 s1Var, String str, String str2, boolean z16, String str3) {
        super(2);
        this.f117878d = rv1Var;
        this.f117879e = s1Var;
        this.f117880f = str;
        this.f117881g = str2;
        this.f117882h = z16;
        this.f117883i = str3;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        s1 s1Var;
        String str;
        int i16;
        int i17;
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).intValue();
        rv1 rv1Var = this.f117878d;
        String str2 = this.f117880f;
        String str3 = this.f117881g;
        String str4 = this.f117883i;
        s1 s1Var2 = this.f117879e;
        if (iIntValue != -1) {
            rv1Var.set(1, 0);
            if (iIntValue == 1) {
                ((d10.i) ((e10.o) bv4.n0.c(e10.o.class))).aa(s1Var2.f117849b, 2, false, new v0(rv1Var, s1Var2));
                lf0.g gVar = new lf0.g();
                gVar.s("source_type", 0);
                gVar.s("ref_page_type", str2);
                lf0.g gVar2 = new lf0.g();
                ym2 ym2VarA = md2.o.a(rv1Var);
                gVar2.h("coupon_id", ym2VarA != null ? ym2VarA.getString(1) : null);
                gVar2.o("ui_position", 1);
                gVar.o("notice_type", 1);
                bv4.m mVarC = bv4.n0.c(y00.w0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                y00.w0 w0Var = (y00.w0) mVarC;
                n4 n4Var = n4.f434173f;
                String str5 = s1Var2.f117853f;
                String string = rv1Var.getString(3);
                if (string == null) {
                    string = "";
                }
                y00.w0.f4(w0Var, n4Var, str3, 0L, 0, str5, null, null, null, null, string, gVar.toString(), rv1Var.getString(4), gVar2.toString(), s1Var2.d(), s1Var2.c(), null, 33248, null);
                w0 w0Var2 = new w0(str3);
                l1 l1Var = s1Var2.f117847J;
                l1Var.getClass();
                l1Var.f117756d = w0Var2;
                l1Var.f117757e = new x0(this.f117882h);
                l1Var.f117758f = new y0(rv1Var);
                rg0.j1.d().a(6276, l1Var);
                if (s1Var2.B) {
                    s1Var2.f117873z = rv1Var.getInteger(1);
                    HashMap map = new HashMap();
                    map.put("finder_username", str3);
                    String string2 = rv1Var.getString(8);
                    if (string2 == null) {
                        string2 = "";
                    }
                    map.put("activityId", string2);
                    bv4.m mVarC2 = bv4.n0.c(qa.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    yc2.q1 q1Var = yc2.q1.J1;
                    al2 al2Var = s1Var2.f117850c;
                    qa.j5((qa) mVarC2, q1Var, map, al2Var.getString(1), String.valueOf(al2Var.getInteger(5)), null, null, false, 112, null);
                    bv4.m mVarC3 = bv4.n0.c(dz0.qa.class);
                    kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                    dz0.qa qaVar = (dz0.qa) mVarC3;
                    String string3 = rv1Var.getString(4);
                    kotlin.jvm.internal.o.d(string3);
                    AppCompatActivity activity = s1Var2.f117849b;
                    kotlin.jvm.internal.o.g(activity, "activity");
                    d05.z zVar = d05.z.f207384a;
                    rg0.j1.d().g(dz0.qa.wg(qaVar, str3, string3, 1, ((jz) zVar.a(activity).a(jz.class)).J3(), activity.getIntent().getStringExtra("key_promotion_token"), Integer.valueOf(str2 == null || str2.length() == 0 ? 0 : 901), null, null, str4, null, null, null, 3776, null));
                    dz0.qa qaVar2 = (dz0.qa) bv4.n0.c(dz0.qa.class);
                    String string4 = rv1Var.getString(4);
                    if (string4 == null) {
                        string4 = "";
                    }
                    if (((f12.a1) qaVar2).Ia(str3, string4) == null) {
                        dz0.qa qaVar3 = (dz0.qa) bv4.n0.c(dz0.qa.class);
                        String string5 = rv1Var.getString(4);
                        if (string5 == null) {
                            string5 = "";
                        }
                        ((f12.a1) qaVar3).da(str3, string5, rv1Var);
                    } else {
                        dz0.qa qaVar4 = (dz0.qa) bv4.n0.c(dz0.qa.class);
                        String string6 = rv1Var.getString(4);
                        if (string6 == null) {
                            string6 = "";
                        }
                        rv1 rv1VarIa = ((f12.a1) qaVar4).Ia(str3, string6);
                        if (rv1VarIa != null) {
                            rv1VarIa.set(1, Integer.valueOf(rv1Var.getInteger(1)));
                        }
                    }
                    ((p62.b4) ((h7) zVar.a(activity).c(h7.class))).f324651d.v0(str3);
                    s1.i(s1Var2, str3, rv1Var);
                    s1.g(s1Var2, rv1Var, 1);
                    i16 = 4;
                    s1Var = s1Var2;
                    str = str3;
                    i17 = 8;
                } else {
                    i16 = 4;
                    i17 = 8;
                    s1Var = s1Var2;
                    str = str3;
                    s1.f(s1Var2, str3, str2, str4, rv1Var, rv1Var, 1);
                }
            } else {
                s1Var = s1Var2;
                str = str3;
                i16 = 4;
                i17 = 8;
            }
            if (s1Var.B) {
                String string7 = rv1Var.getString(i17);
                String str6 = string7 == null ? "" : string7;
                String string8 = rv1Var.getString(i16);
                ma5.g gVarJ = new g32.t1(str6, null, null, 0L, 0L, string8 == null ? "" : string8, 1, false, 158, null).j();
                AppCompatActivity appCompatActivity = s1Var.f117849b;
                kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                gVarJ.m((MMActivity) appCompatActivity);
                gVarJ.K(new g1(s1Var, str));
            }
        } else if (!s1Var2.B) {
            z0 z0Var = new z0(rv1Var, s1Var2, str3, str2, str4);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) s1Var2.f117849b, 1, true);
            i1Var.f198461i = new q1(s1Var2);
            i1Var.f198469q = new r1(rv1Var, s1Var2, str3, z0Var);
            i1Var.u();
        }
        return oh5.f0.f319900a;
    }
}
