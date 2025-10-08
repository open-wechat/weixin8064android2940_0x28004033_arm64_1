package pp2;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.Map;

/* loaded from: classes2.dex */
public interface m9 {
    static boolean a(m9 m9Var, Context context, String str, String str2, String str3, boolean z16, boolean z17, boolean z18, l9 l9Var, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: jumpLiteAppDirect");
        }
        String str4 = (i16 & 2) != 0 ? "" : str;
        String str5 = (i16 & 4) != 0 ? "" : str2;
        String str6 = (i16 & 8) == 0 ? str3 : "";
        boolean z19 = (i16 & 16) != 0 ? false : z16;
        boolean z26 = (i16 & 32) != 0 ? false : z17;
        boolean z27 = (i16 & 64) != 0 ? false : z18;
        l9 l9Var2 = (i16 & 128) != 0 ? null : l9Var;
        ((b32.a1) m9Var).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        Bundle bundle = new Bundle();
        bundle.putString("appId", str4);
        bundle.putString("query", str6);
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, str5);
        bundle.putBoolean("isHalfScreen", z19);
        bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, z27);
        bundle.putInt("nextAnimIn", R.anim.i);
        bundle.putInt("currentAnimOut", R.anim.ed);
        boolean z28 = (!(str4 == null || str4.length() == 0) && ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).yc(str4)) || z26;
        com.tencent.mm.sdk.platformtools.m2.j("FinderRouterApi", "[jumpLiteApp] appId:" + str4 + " path:" + str5 + " query:" + str6, null);
        if (z28) {
            if (l9Var2 != null) {
                com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
                sVar.f135536d = new b32.n0(l9Var2, sVar);
                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Zd(context, bundle, true, false, sVar, null);
            } else {
                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(context, bundle, true, false, null);
            }
        }
        return z28;
    }

    /* JADX WARN: Removed duplicated region for block: B:446:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:585:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x061d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void b(pp2.m9 r56, lf0.g r57, android.content.Context r58, pp2.m4 r59, java.lang.String r60, boolean r61, pp2.m4 r62, di5.l r63, int r64, java.lang.Object r65) {
        /*
            Method dump skipped, instructions count: 2280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pp2.m9.b(pp2.m9, lf0.g, android.content.Context, pp2.m4, java.lang.String, boolean, pp2.m4, di5.l, int, java.lang.Object):void");
    }

    static /* synthetic */ void c(m9 m9Var, Context context, Intent intent, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterFinderShareFeedUI");
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        ((b32.a1) m9Var).w(context, intent, z16);
    }

    static /* synthetic */ void d(m9 m9Var, Context context, String str, m4 m4Var, di5.l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterFinderUI");
        }
        if ((i16 & 4) != 0) {
            m4Var = null;
        }
        if ((i16 & 8) != 0) {
            lVar = null;
        }
        ((b32.a1) m9Var).B(context, str, m4Var, lVar);
    }

    static void e(m9 m9Var, Context context, FinderJumpInfo info, l9 l9Var, Map map, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startLiteApp");
        }
        if ((i16 & 4) != 0) {
            l9Var = null;
        }
        if ((i16 & 8) != 0) {
            map = null;
        }
        if ((i16 & 16) != 0) {
            z16 = false;
        }
        ((b32.a1) m9Var).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
        h0Var.f292782d = sVar;
        if (l9Var != null) {
            sVar.f135536d = new b32.z0(l9Var, h0Var);
        }
        if (map != null) {
            sVar.d(map);
        }
        y42.t2 t2Var = y42.t2.f429717a;
        y42.l0 l0Var = new y42.l0(info);
        if (z16) {
            l0Var.f429624n = 1;
        }
        y42.t2.I(t2Var, context, l0Var, null, (com.tencent.mm.plugin.lite.s) h0Var.f292782d, null, 16, null);
    }

    static /* synthetic */ void f(m9 m9Var, Context context, String str, m4 m4Var, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterFinderTopicUI");
        }
        if ((i16 & 4) != 0) {
            m4Var = null;
        }
        ((b32.a1) m9Var).A(context, str, m4Var);
    }
}
