package p62;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.view.notice.BigGreenNoticeStatusView;
import com.tencent.mm.plugin.finder.view.notice.NoticeStatusView;
import wq4.rv1;
import wq4.xu4;
import wq4.ym2;

/* loaded from: classes3.dex */
public final class x9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ gb f325228d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9(gb gbVar) {
        super(2);
        this.f325228d = gbVar;
    }

    public static final void a(gb gbVar, rv1 rv1Var, int i16) throws Resources.NotFoundException {
        bv4.m mVarC = bv4.n0.c(dz0.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        dz0.qa qaVar = (dz0.qa) mVarC;
        String str = gbVar.L;
        if (str == null) {
            kotlin.jvm.internal.o.o(gl.d4.COL_USERNAME);
            throw null;
        }
        String string = rv1Var.getString(4);
        kotlin.jvm.internal.o.d(string);
        rg0.j1.d().g(dz0.qa.wg(qaVar, str, string, i16, null, gbVar.getContext().getIntent().getStringExtra("key_promotion_token"), 0, null, null, null, null, null, null, 4032, null));
        dz0.qa qaVar2 = (dz0.qa) bv4.n0.c(dz0.qa.class);
        String str2 = gbVar.L;
        if (str2 == null) {
            kotlin.jvm.internal.o.o(gl.d4.COL_USERNAME);
            throw null;
        }
        String string2 = rv1Var.getString(4);
        if (string2 == null) {
            string2 = "";
        }
        if (((f12.a1) qaVar2).Ia(str2, string2) == null) {
            dz0.qa qaVar3 = (dz0.qa) bv4.n0.c(dz0.qa.class);
            String str3 = gbVar.L;
            if (str3 == null) {
                kotlin.jvm.internal.o.o(gl.d4.COL_USERNAME);
                throw null;
            }
            String string3 = rv1Var.getString(4);
            ((f12.a1) qaVar3).da(str3, string3 != null ? string3 : "", rv1Var);
        } else {
            dz0.qa qaVar4 = (dz0.qa) bv4.n0.c(dz0.qa.class);
            String str4 = gbVar.L;
            if (str4 == null) {
                kotlin.jvm.internal.o.o(gl.d4.COL_USERNAME);
                throw null;
            }
            String string4 = rv1Var.getString(4);
            rv1 rv1VarIa = ((f12.a1) qaVar4).Ia(str4, string4 != null ? string4 : "");
            if (rv1VarIa != null) {
                rv1VarIa.set(1, Integer.valueOf(rv1Var.getInteger(1)));
            }
        }
        Activity context = gbVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        b4 b4Var = (b4) ((pp2.h7) zVar.a((AppCompatActivity) context).c(pp2.h7.class));
        String str5 = gbVar.L;
        if (str5 == null) {
            kotlin.jvm.internal.o.o(gl.d4.COL_USERNAME);
            throw null;
        }
        b4Var.f324651d.v0(str5);
        rv1 rv1Var2 = gbVar.I;
        if (rv1Var2 != null) {
            BigGreenNoticeStatusView bigGreenNoticeStatusView = (BigGreenNoticeStatusView) ((oh5.n) gbVar.A).getValue();
            kotlin.jvm.internal.o.f(bigGreenNoticeStatusView, "access$getBookBtn(...)");
            String str6 = gbVar.L;
            if (str6 != null) {
                NoticeStatusView.g(bigGreenNoticeStatusView, str6, false, new w9(rv1Var2), 2, null);
            } else {
                kotlin.jvm.internal.o.o(gl.d4.COL_USERNAME);
                throw null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void d(p62.gb r25) throws android.content.res.Resources.NotFoundException {
        /*
            r0 = r25
            wq4.rv1 r1 = r0.I
            r2 = 1
            if (r1 != 0) goto L8
            goto Lf
        L8:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r1.set(r2, r3)
        Lf:
            lf0.g r1 = new lf0.g
            r1.<init>()
            java.lang.String r3 = "source_type"
            r4 = 0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r1.s(r3, r5)
            wq4.rv1 r3 = r0.I
            if (r3 == 0) goto L34
            r5 = 10
            com.tencent.mm.protobuf.f r3 = r3.getCustom(r5)
            wq4.xu4 r3 = (wq4.xu4) r3
            if (r3 == 0) goto L34
            boolean r3 = r3.getBoolean(r4)
            if (r3 != r2) goto L34
            r3 = r2
            goto L35
        L34:
            r3 = r4
        L35:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r5 = "pay_type"
            r1.s(r5, r3)
            wq4.rv1 r3 = r0.I
            if (r3 == 0) goto L56
            r5 = 8
            java.lang.String r3 = r3.getString(r5)
            if (r3 == 0) goto L56
            int r3 = r3.length()
            if (r3 <= 0) goto L52
            r3 = r2
            goto L53
        L52:
            r3 = r4
        L53:
            if (r3 != r2) goto L56
            goto L57
        L56:
            r2 = r4
        L57:
            if (r2 == 0) goto L5c
            java.lang.String r2 = "get_ticket"
            goto L5e
        L5c:
            java.lang.String r2 = ""
        L5e:
            java.lang.String r3 = "page_type"
            r1.s(r3, r2)
            java.lang.Class<y00.w0> r2 = y00.w0.class
            bv4.m r2 = bv4.n0.c(r2)
            java.lang.String r3 = "getService(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            r4 = r2
            y00.w0 r4 = (y00.w0) r4
            yc2.n4 r5 = yc2.n4.f434174g
            java.lang.String r6 = r0.L
            r2 = 0
            if (r6 == 0) goto Lc2
            r7 = 0
            r9 = 0
            java.lang.String r10 = "200"
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            java.lang.String r16 = r1.toString()
            wq4.rv1 r1 = r0.I
            if (r1 == 0) goto L92
            r2 = 4
            java.lang.String r1 = r1.getString(r2)
            r17 = r1
            goto L94
        L92:
            r17 = r2
        L94:
            r18 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r23 = 62432(0xf3e0, float:8.7486E-41)
            r24 = 0
            y00.w0.f4(r4, r5, r6, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r21, r22, r23, r24)
            wq4.rv1 r1 = r0.I
            if (r1 == 0) goto Lac
            r2 = 2
            a(r0, r1, r2)
        Lac:
            android.app.Activity r1 = r25.getContext()
            android.app.Activity r0 = r25.getContext()
            r2 = 2131761853(0x7f101abd, float:1.9154766E38)
            java.lang.String r0 = r0.getString(r2)
            r2 = 2131690794(0x7f0f052a, float:1.9010642E38)
            tw4.u7.i(r1, r0, r2)
            return
        Lc2:
            java.lang.String r0 = "username"
            kotlin.jvm.internal.o.o(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p62.x9.d(p62.gb):void");
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        ym2 ym2VarA;
        String string;
        xu4 xu4Var;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        gb gbVar = this.f325228d;
        if (iIntValue != -1) {
            rv1 rv1Var = gbVar.I;
            boolean z16 = false;
            if (rv1Var != null) {
                rv1Var.set(1, 0);
            }
            if (iIntValue == 1) {
                ((d10.i) ((e10.o) bv4.n0.c(e10.o.class))).aa(gbVar.getContext(), 2, false, new u9(gbVar));
                lf0.g gVar = new lf0.g();
                gVar.s("source_type", Integer.valueOf(iIntValue2 == 1 ? 1 : 0));
                rv1 rv1Var2 = gbVar.I;
                gVar.s("pay_type", Integer.valueOf((rv1Var2 == null || (xu4Var = (xu4) rv1Var2.getCustom(10)) == null || !xu4Var.getBoolean(0)) ? 0 : 1));
                rv1 rv1Var3 = gbVar.I;
                if (rv1Var3 != null && (string = rv1Var3.getString(8)) != null) {
                    if (string.length() > 0) {
                        z16 = true;
                    }
                }
                gVar.s("page_type", z16 ? "get_ticket" : "");
                lf0.g gVar2 = new lf0.g();
                rv1 rv1Var4 = gbVar.I;
                gVar2.h("coupon_id", (rv1Var4 == null || (ym2VarA = md2.o.a(rv1Var4)) == null) ? null : ym2VarA.getString(1));
                bv4.m mVarC = bv4.n0.c(y00.w0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                y00.w0 w0Var = (y00.w0) mVarC;
                yc2.n4 n4Var = yc2.n4.f434173f;
                String str = gbVar.L;
                if (str == null) {
                    kotlin.jvm.internal.o.o(gl.d4.COL_USERNAME);
                    throw null;
                }
                String string2 = gVar.toString();
                rv1 rv1Var5 = gbVar.I;
                y00.w0.f4(w0Var, n4Var, str, 0L, 0, "200", null, null, null, null, null, string2, rv1Var5 != null ? rv1Var5.getString(4) : null, gVar2.toString(), 0L, 0, null, 58336, null);
                rv1 rv1Var6 = gbVar.I;
                if (rv1Var6 != null) {
                    a(gbVar, rv1Var6, 1);
                }
            }
        } else if (iIntValue2 != 0) {
            d(gbVar);
        } else {
            rv1 rv1Var7 = gbVar.I;
            if (rv1Var7 != null) {
                if (gbVar.L == null) {
                    kotlin.jvm.internal.o.o(gl.d4.COL_USERNAME);
                    throw null;
                }
                v9 v9Var = new v9(gbVar);
                com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) gbVar.getActivity(), 1, true);
                i1Var.O1 = true;
                i1Var.f198461i = new db(gbVar);
                i1Var.f198469q = new eb(rv1Var7, v9Var);
                i1Var.u();
            }
        }
        return oh5.f0.f319900a;
    }
}
