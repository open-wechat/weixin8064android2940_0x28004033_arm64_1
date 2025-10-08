package ko2;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import dz0.qa;
import g32.t1;
import p62.b4;
import pp2.h7;
import rg0.j1;
import wq4.rv1;
import wq4.xu4;
import wq4.ym2;
import yc2.n4;

/* loaded from: classes3.dex */
public final class n extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f292674d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(s sVar) {
        super(2);
        this.f292674d = sVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(ko2.s r26) {
        /*
            r0 = r26
            wq4.rv1 r1 = r0.f292694e
            r2 = 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r1.set(r2, r3)
            lf0.g r1 = new lf0.g
            r1.<init>()
            java.lang.String r3 = "source_type"
            r4 = 0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r1.s(r3, r5)
            wq4.rv1 r3 = r0.f292694e
            r5 = 10
            com.tencent.mm.protobuf.f r3 = r3.getCustom(r5)
            wq4.xu4 r3 = (wq4.xu4) r3
            if (r3 == 0) goto L2f
            boolean r3 = r3.getBoolean(r4)
            if (r3 != r2) goto L2f
            r3 = r2
            goto L30
        L2f:
            r3 = r4
        L30:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r5 = "pay_type"
            r1.s(r5, r3)
            wq4.rv1 r3 = r0.f292694e
            r5 = 8
            java.lang.String r3 = r3.getString(r5)
            if (r3 == 0) goto L4f
            int r3 = r3.length()
            if (r3 <= 0) goto L4b
            r3 = r2
            goto L4c
        L4b:
            r3 = r4
        L4c:
            if (r3 != r2) goto L4f
            goto L50
        L4f:
            r2 = r4
        L50:
            java.lang.String r3 = ""
            if (r2 == 0) goto L57
            java.lang.String r2 = "get_ticket"
            goto L58
        L57:
            r2 = r3
        L58:
            java.lang.String r4 = "page_type"
            r1.s(r4, r2)
            java.lang.Class<y00.w0> r2 = y00.w0.class
            bv4.m r2 = bv4.n0.c(r2)
            java.lang.String r4 = "getService(...)"
            kotlin.jvm.internal.o.f(r2, r4)
            r5 = r2
            y00.w0 r5 = (y00.w0) r5
            yc2.n4 r6 = yc2.n4.f434174g
            java.lang.String r7 = r0.f292691b
            r8 = 0
            r10 = 0
            int r2 = r0.f292690a
            java.lang.String r11 = java.lang.String.valueOf(r2)
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            wq4.rv1 r2 = r0.f292694e
            r4 = 3
            java.lang.String r2 = r2.getString(r4)
            if (r2 != 0) goto L88
            r16 = r3
            goto L8a
        L88:
            r16 = r2
        L8a:
            java.lang.String r17 = r1.toString()
            wq4.rv1 r1 = r0.f292694e
            r2 = 4
            java.lang.String r18 = r1.getString(r2)
            lf0.g r1 = r0.f292699j
            if (r1 == 0) goto L9e
            java.lang.String r1 = r1.toString()
            goto L9f
        L9e:
            r1 = 0
        L9f:
            r19 = r1
            long r1 = r0.f292695f
            wq4.al2 r3 = r0.f292693d
            r4 = 5
            int r22 = r3.getInteger(r4)
            r23 = 0
            r24 = 33248(0x81e0, float:4.659E-41)
            r25 = 0
            r20 = r1
            y00.w0.f4(r5, r6, r7, r8, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r22, r23, r24, r25)
            r1 = 2
            ko2.s.a(r0, r1)
            android.app.Activity r1 = r0.f292692c
            r2 = 2131761853(0x7f101abd, float:1.9154766E38)
            java.lang.String r2 = r1.getString(r2)
            r3 = 2131690794(0x7f0f052a, float:1.9010642E38)
            tw4.u7.i(r1, r2, r3)
            di5.p r0 = r0.f292698i
            if (r0 == 0) goto Ld2
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.invoke(r1, r1)
        Ld2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ko2.n.a(ko2.s):void");
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String string;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        s sVar = this.f292674d;
        boolean z16 = false;
        boolean z17 = sVar.f292694e.getInteger(9) == 1;
        if (iIntValue != -1) {
            sVar.f292694e.set(1, 0);
            if (iIntValue == 1) {
                ((d10.i) ((e10.o) bv4.n0.c(e10.o.class))).aa(sVar.f292692c, 2, false, new l(sVar, z17));
                lf0.g gVar = new lf0.g();
                gVar.s("source_type", Integer.valueOf(iIntValue2 == 1 ? 1 : 0));
                xu4 xu4Var = (xu4) sVar.f292694e.getCustom(10);
                gVar.s("pay_type", Integer.valueOf((xu4Var == null || !xu4Var.getBoolean(0)) ? 0 : 1));
                String string2 = sVar.f292694e.getString(8);
                if (string2 != null) {
                    if (string2.length() > 0) {
                        z16 = true;
                    }
                }
                gVar.s("page_type", z16 ? "get_ticket" : "");
                lf0.g gVar2 = sVar.f292699j;
                if (gVar2 == null) {
                    gVar2 = new lf0.g();
                }
                ym2 ym2VarA = md2.o.a(sVar.f292694e);
                gVar2.h("coupon_id", ym2VarA != null ? ym2VarA.getString(1) : null);
                bv4.m mVarC = bv4.n0.c(y00.w0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                y00.w0 w0Var = (y00.w0) mVarC;
                n4 n4Var = n4.f434173f;
                String str = sVar.f292691b;
                String strValueOf = String.valueOf(sVar.f292690a);
                rv1 rv1Var = sVar.f292694e;
                y00.w0.f4(w0Var, n4Var, str, 0L, 0, strValueOf, null, null, null, null, (rv1Var == null || (string = rv1Var.getString(3)) == null) ? "" : string, gVar.toString(), sVar.f292694e.getString(4), gVar2.toString(), sVar.f292695f, sVar.f292693d.getInteger(5), null, 33248, null);
                if (z17) {
                    bv4.m mVarC2 = bv4.n0.c(qa.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    String str2 = sVar.f292691b;
                    String string3 = sVar.f292694e.getString(4);
                    kotlin.jvm.internal.o.d(string3);
                    j1.d().g(qa.wg((qa) mVarC2, str2, string3, 1, sVar.f292693d, sVar.f292692c.getIntent().getStringExtra("key_promotion_token"), Integer.valueOf(sVar.f292697h), null, null, null, null, null, null, 4032, null));
                    qa qaVar = (qa) bv4.n0.c(qa.class);
                    String str3 = sVar.f292691b;
                    String string4 = sVar.f292694e.getString(4);
                    if (string4 == null) {
                        string4 = "";
                    }
                    if (((f12.a1) qaVar).Ia(str3, string4) == null) {
                        qa qaVar2 = (qa) bv4.n0.c(qa.class);
                        String str4 = sVar.f292691b;
                        String string5 = sVar.f292694e.getString(4);
                        if (string5 == null) {
                            string5 = "";
                        }
                        ((f12.a1) qaVar2).da(str4, string5, sVar.f292694e);
                    } else {
                        qa qaVar3 = (qa) bv4.n0.c(qa.class);
                        String str5 = sVar.f292691b;
                        String string6 = sVar.f292694e.getString(4);
                        if (string6 == null) {
                            string6 = "";
                        }
                        rv1 rv1VarIa = ((f12.a1) qaVar3).Ia(str5, string6);
                        if (rv1VarIa != null) {
                            rv1VarIa.set(1, Integer.valueOf(sVar.f292694e.getInteger(1)));
                        }
                    }
                    Activity context = sVar.f292692c;
                    kotlin.jvm.internal.o.g(context, "context");
                    d05.z zVar = d05.z.f207384a;
                    if (!(context instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    ((b4) ((h7) zVar.a((AppCompatActivity) context).c(h7.class))).f324651d.v0(sVar.f292691b);
                } else {
                    s.a(sVar, 1);
                }
                di5.p pVar = sVar.f292698i;
                if (pVar != null) {
                    pVar.invoke(Boolean.TRUE, Boolean.valueOf(z17));
                }
            }
            if (z17) {
                rv1 rv1Var2 = sVar.f292694e;
                String str6 = sVar.f292691b;
                String string7 = rv1Var2.getString(8);
                String str7 = string7 == null ? "" : string7;
                String string8 = rv1Var2.getString(4);
                ma5.g gVarJ = new t1(str7, null, null, 0L, 0L, string8 == null ? "" : string8, 1, false, 158, null).j();
                Activity activity = sVar.f292692c;
                kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                gVarJ.m((MMActivity) activity);
                gVarJ.K(new p(sVar, str6));
            }
        } else if (!z17) {
            if (iIntValue2 != 0) {
                a(sVar);
            } else {
                m mVar = new m(sVar);
                i1 i1Var = new i1((Context) sVar.f292692c, 1, true);
                i1Var.f198461i = new q(sVar);
                i1Var.f198469q = new r(mVar);
                i1Var.u();
            }
        }
        return oh5.f0.f319900a;
    }
}
