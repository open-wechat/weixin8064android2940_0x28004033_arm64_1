package vj;

import android.content.Context;
import android.os.Bundle;
import gf5.jx;
import gf5.kb0;
import gf5.vc0;

/* loaded from: classes9.dex */
public interface h9 {
    static /* synthetic */ void a(h9 h9Var, Context context, jx jxVar, vc0 vc0Var, boolean z16, di5.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: consumeChatRoomItem");
        }
        if ((i16 & 4) != 0) {
            vc0Var = vc0.TingScene_UnDefined;
        }
        vc0 vc0Var2 = vc0Var;
        if ((i16 & 8) != 0) {
            z16 = false;
        }
        boolean z17 = z16;
        if ((i16 & 16) != 0) {
            aVar = null;
        }
        ((f74.u7) h9Var).p(context, jxVar, vc0Var2, z17, aVar);
    }

    static void b(h9 h9Var, Context context, vc0 vc0Var, x74.e eVar, int i16, Integer num, String str, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: gotoMyAlbum");
        }
        vc0 enterScene = (i17 & 2) != 0 ? vc0.TingScene_UnDefined : vc0Var;
        x74.e eVar2 = (i17 & 4) != 0 ? null : eVar;
        int i18 = (i17 & 8) != 0 ? 0 : i16;
        Integer num2 = (i17 & 16) != 0 ? null : num;
        String str2 = (i17 & 32) != 0 ? null : str;
        f74.u7 u7Var = (f74.u7) h9Var;
        u7Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(enterScene, "enterScene");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRouter", "gotoMyAlbum enterScene: " + enterScene + ", albumPageType: " + i18, null);
        if (eVar2 == null) {
            eVar2 = new x74.e(null, 0, enterScene.f245476d, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null);
        }
        x74.l.r(eVar2, true, context, null, 8, null);
        u7Var.L(enterScene);
        f74.u7.f227023s.b(eVar2);
        kotlinx.coroutines.l.d(u7Var, null, null, new f74.i7(u7Var, i18, num2, str2, context, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void c(vj.h9 r41, android.content.Context r42, gf5.jx r43, java.util.List r44, vj.la r45, gf5.vc0 r46, x74.e r47, di5.a r48, byte[] r49, java.lang.String r50, gf5.nb0 r51, boolean r52, int r53, java.lang.Object r54) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vj.h9.c(vj.h9, android.content.Context, gf5.jx, java.util.List, vj.la, gf5.vc0, x74.e, di5.a, byte[], java.lang.String, gf5.nb0, boolean, int, java.lang.Object):void");
    }

    static /* synthetic */ void d(h9 h9Var, Context context, boolean z16, kb0 kb0Var, x74.e eVar, jx jxVar, Bundle bundle, vc0 vc0Var, di5.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToTingPlayerActivity");
        }
        ((f74.u7) h9Var).A(context, (i16 & 2) != 0 ? false : z16, (i16 & 4) != 0 ? null : kb0Var, (i16 & 8) != 0 ? null : eVar, (i16 & 16) != 0 ? null : jxVar, (i16 & 32) != 0 ? null : bundle, (i16 & 64) != 0 ? vc0.TingScene_UnDefined : vc0Var, (i16 & 128) == 0 ? aVar : null);
    }

    static /* synthetic */ void e(h9 h9Var, Context context, jx jxVar, vc0 vc0Var, x74.e eVar, di5.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: consumeCategoryItem");
        }
        if ((i16 & 4) != 0) {
            vc0Var = vc0.TingScene_UnDefined;
        }
        ((f74.u7) h9Var).o(context, jxVar, vc0Var, (i16 & 8) != 0 ? null : eVar, (i16 & 16) != 0 ? null : aVar);
    }

    static /* synthetic */ void f(h9 h9Var, Context context, Bundle bundle, vc0 vc0Var, x74.e eVar, di5.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToTingFlutterActivity");
        }
        Bundle bundle2 = (i16 & 2) != 0 ? null : bundle;
        if ((i16 & 4) != 0) {
            vc0Var = vc0.TingScene_UnDefined;
        }
        ((f74.u7) h9Var).y(context, bundle2, vc0Var, (i16 & 8) != 0 ? null : eVar, (i16 & 16) != 0 ? null : aVar);
    }
}
