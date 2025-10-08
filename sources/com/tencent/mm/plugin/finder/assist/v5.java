package com.tencent.mm.plugin.finder.assist;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper;
import dz0.pa;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class v5 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public static final v5 f97131d = new v5();

    public final boolean a() {
        boolean z16;
        boolean zY = ah0.v.y(k12.b.f285577e.u1().e().getInteger(17), 4);
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderPostPreCheckHelper", "[checkBindPhone] " + zY, null);
        }
        return zY;
    }

    public final boolean b() {
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119273w4).getValue()).p()).intValue();
        if (iIntValue == 0) {
            return a();
        }
        if (iIntValue == 1) {
            return true;
        }
        if (iIntValue != 2) {
            return a();
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00be, code lost:
    
        if (r17 == false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(android.content.Context r21, java.lang.Integer r22, di5.a r23) {
        /*
            r20 = this;
            r1 = r21
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r1, r0)
            com.tencent.mm.plugin.finder.storage.a20 r0 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            oh5.g r2 = com.tencent.mm.plugin.finder.storage.a20.f119243u4
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            o32.g r2 = (o32.g) r2
            java.lang.Object r2 = r2.p()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r15 = 1
            r14 = 0
            java.lang.String r13 = "FinderPostPreCheckHelper"
            if (r2 != r15) goto L29
            java.lang.String r0 = "ignore all pre check"
            com.tencent.mm.sdk.platformtools.m2.j(r13, r0, r14)
            return r15
        L29:
            boolean r2 = r20.b()
            r16 = 0
            if (r2 == 0) goto Lc2
            k12.b r2 = k12.b.f285577e
            q12.e r3 = r2.u1()
            boolean r3 = j42.i.a(r3)
            if (r3 == 0) goto Lc0
            q12.e r2 = r2.u1()
            wq4.t04 r2 = r2.e()
            r3 = 17
            int r2 = r2.getInteger(r3)
            r3 = 8
            boolean r2 = ah0.v.y(r2, r3)
            o32.g r0 = r0.G()
            java.lang.Object r0 = r0.p()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L66
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            r0 = r16
            goto L67
        L66:
            r0 = r15
        L67:
            if (r0 == 0) goto L7a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "[checkAgreeGetPhone] "
            r0.<init>(r3)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r13, r0, r14)
        L7a:
            r17 = r2 ^ 1
            if (r17 == 0) goto Lb7
            com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper$Companion r0 = com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper.INSTANCE
            r2 = 2131762108(0x7f101bbc, float:1.9155284E38)
            java.lang.String r4 = r1.getString(r2)
            r2 = 2131762105(0x7f101bb9, float:1.9155278E38)
            java.lang.String r5 = r1.getString(r2)
            r2 = 2131762106(0x7f101bba, float:1.915528E38)
            java.lang.String r6 = r1.getString(r2)
            r2 = 2131762100(0x7f101bb4, float:1.9155267E38)
            java.lang.String r7 = r1.getString(r2)
            com.tencent.mm.plugin.finder.assist.o5 r9 = com.tencent.mm.plugin.finder.assist.o5.f96960d
            r2 = 0
            r3 = 0
            kotlin.jvm.internal.o.d(r5)
            r8 = 0
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            r11 = 0
            r12 = 0
            r18 = 3206(0xc86, float:4.493E-42)
            r19 = 0
            r1 = r21
            r15 = r13
            r13 = r18
            r14 = r19
            com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper.Companion.showConfirmTextDialog$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            goto Lb8
        Lb7:
            r15 = r13
        Lb8:
            java.lang.String r0 = "[checkHasBindPhone] show argee save phone"
            r1 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r15, r0, r1)
            if (r17 != 0) goto Lc5
        Lc0:
            r15 = 1
            goto Lc7
        Lc2:
            r20.d(r21, r22, r23)
        Lc5:
            r15 = r16
        Lc7:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.v5.c(android.content.Context, java.lang.Integer, di5.a):boolean");
    }

    public final void d(Context context, Integer num, di5.a aVar) {
        String string = "";
        String string2 = (num != null && num.intValue() == 1) ? context.getString(R.string.crc) : (num != null && num.intValue() == 2) ? context.getString(R.string.crd) : (num != null && num.intValue() == 3) ? context.getString(R.string.ctv, context.getString(R.string.cty)) : (num != null && num.intValue() == 4) ? context.getString(R.string.ctv, context.getString(R.string.ctx)) : (num != null && num.intValue() == 5) ? context.getString(R.string.ctv, context.getString(R.string.ctw)) : "";
        kotlin.jvm.internal.o.d(string2);
        if (num != null && num.intValue() == 1) {
            string = context.getString(R.string.cr9);
        } else if (num != null && num.intValue() == 2) {
            string = context.getString(R.string.cr_);
        }
        String str = string;
        kotlin.jvm.internal.o.d(str);
        if (!j42.i.a(k12.b.f285577e.u1()) && ((num == null || num.intValue() != 3) && ((num == null || num.intValue() != 4) && (num == null || num.intValue() != 5)))) {
            FinderBottomCustomDialogHelper.INSTANCE.showConfirmTextDialog(context, (3206 & 2) != 0 ? null : null, (3206 & 4) != 0 ? -1 : 0, str, string2, context.getString(R.string.f47246cr2), context.getString(R.string.f47245cr1), (3206 & 128) != 0 ? 0 : null, new u5(aVar, context), (3206 & 512) != 0 ? Boolean.TRUE : Boolean.FALSE, (3206 & 1024) != 0 ? null : null, (3206 & 2048) != 0 ? null : null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderPostPreCheckHelper", "[checkHasBindPhone] isUserWxForeign false", null);
            return;
        }
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.g(string2);
        r1Var.a(true);
        r1Var.n(context.getString(R.string.f47246cr2));
        r1Var.j(context.getString(R.string.f47245cr1));
        r1Var.l(new t5(aVar, context));
        r1Var.o();
        com.tencent.mm.sdk.platformtools.m2.j("FinderPostPreCheckHelper", "[checkHasBindPhone] isUserWxForeign true", null);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        oh5.f0 f0Var;
        Activity activity;
        if (!(n1Var != null && n1Var.getType() == 3862)) {
            if (!(n1Var != null && n1Var.getType() == 7143)) {
                if (!(n1Var != null && n1Var.getType() == 3906)) {
                    return;
                }
            }
        }
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderPostPreCheckHelper", "errType=" + i16 + " errCode=" + i17, null);
        }
        if (i17 != -4300) {
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.f119273w4).getValue()).p()).intValue() != 2) {
                return;
            }
        }
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        if (weakReferenceK == null || (activity = (Activity) weakReferenceK.get()) == null) {
            f0Var = null;
        } else {
            if (((dz0.d2) ((pa) bv4.n0.c(pa.class))).ob()) {
                int type = n1Var.getType();
                v5 v5Var = f97131d;
                if (type == 3862) {
                    v5Var.d(activity, 3, null);
                } else if (type == 3906) {
                    v5Var.d(activity, 4, null);
                } else if (type == 7143) {
                    v5Var.d(activity, 5, null);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("FinderPostPreCheckHelper", "getTopActivity is in finder! ".concat(activity.getClass().getName()), null);
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderPostPreCheckHelper", "getTopActivity is null!", null);
        }
    }
}
