package dz0;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.autogen.mmdata.rpt.ImageQueryTecLogStruct;
import com.tencent.mm.view.activity.ImageQueryMainUI;
import java.util.ArrayList;
import java.util.Collections;
import wq4.pw2;

@cv4.b
/* loaded from: classes4.dex */
public final class ua extends bv4.w implements vj.a8 {
    public void Ba() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryPlugin", "stopPreIdentify", null);
        yo.n nVar = yo.o.f438025c;
        if (nVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageDataManager", "stopIdentify", null);
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new yo.m(nVar, null), 3, null);
        }
    }

    public void Ca(boolean z16) {
        long j16 = nt0.w1.j();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryEntranceConfig", "switch image query change : open = " + z16, null);
        long j17 = z16 ? j16 | 1 : j16 & (-2);
        int i16 = z16 ? 1 : 2;
        pw2 pw2Var = new pw2();
        pw2Var.f407714d = 75;
        pw2Var.f407715e = i16;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EXT_STATUS2_LONG_SYNC, Long.valueOf(j17));
    }

    public void aa(String roomId) {
        kotlin.jvm.internal.o.g(roomId, "roomId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryPlugin", "checkPluginEnv", null);
        yo.o.f438024b = roomId;
        v55.j0 j0Var = v55.j0.f378925a;
        if (!j0Var.a() || !j0Var.b()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryDataModel", "checkInitDB >> entrance is close", null);
        } else if (yo.o.f438025c == null) {
            yo.o.f438025c = new yo.n();
            com.tencent.mm.storage.v7.f183842a.a();
        }
        yo.r0.f438043a.d();
    }

    public void da(String chatRoomId) {
        boolean z16;
        kotlin.jvm.internal.o.g(chatRoomId, "chatRoomId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryPlugin", "deleteImageStorageByChatRoomId>>  roomId: ".concat(chatRoomId), null);
        v55.j0 j0Var = v55.j0.f378925a;
        if (j0Var.a() && j0Var.b()) {
            if (yo.o.f438025c == null) {
                yo.o.f438025c = new yo.n();
                com.tencent.mm.storage.v7.f183842a.a();
            }
            z16 = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryDataModel", "checkInitDB >> entrance is close", null);
            z16 = false;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryStorage", "deleteMsgRoom >> roomId: ".concat(chatRoomId), null);
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), kotlinx.coroutines.p1.f293216c, null, new com.tencent.mm.storage.s7(chatRoomId, null), 2, null);
        }
    }

    public void fa(int i16) {
        boolean z16 = (nt0.w1.j() & 1) != 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryEntranceConfig", "getC2CImageQuerySettingState: " + z16, null);
        fs4.k.f233236r = z16 ^ true ? 1 : 2;
        fs4.k.f233219a.b(i16);
    }

    public void ga(int i16) {
        v55.j0 j0Var = v55.j0.f378925a;
        boolean z16 = (nt0.w1.j() & 1) != 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryEntranceConfig", "getC2CImageQuerySettingState: " + z16, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryPlugin", "doImageQueryTecReport >> action: " + i16 + ", switch: " + z16, null);
        fs4.l.f233259t = z16 ? 1L : 2L;
        if (i16 == 9) {
            boolean z17 = v55.c1.f378898a.i(v55.y.RepairerConfig_Global_ShowImageQuery_Int, 0) == 1;
            boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_image_query_entrance, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryEntranceConfig", "getImageQueryEntranceConfig >> result: " + zNa + ", repairConfig: " + z17, null);
            fs4.l.f233260u = zNa || z17 ? 1L : 2L;
            fs4.l.f233261v = j0Var.b() ? 1L : 2L;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryTecReporter", "report: >> action: " + i16 + ", " + fs4.l.f233262w, null);
        ImageQueryTecLogStruct imageQueryTecLogStruct = new ImageQueryTecLogStruct();
        imageQueryTecLogStruct.f55638d = (long) i16;
        imageQueryTecLogStruct.G = imageQueryTecLogStruct.b("SessionId", fs4.l.f233262w, true);
        imageQueryTecLogStruct.B = fs4.l.f233260u;
        imageQueryTecLogStruct.C = fs4.l.f233261v;
        imageQueryTecLogStruct.f55639e = fs4.l.f233259t;
        imageQueryTecLogStruct.k();
    }

    public boolean ma() {
        v55.j0 j0Var = v55.j0.f378925a;
        return j0Var.a() && j0Var.b();
    }

    public boolean sa() {
        boolean z16 = (nt0.w1.j() & 1) != 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryEntranceConfig", "getC2CImageQuerySettingState: " + z16, null);
        return z16;
    }

    public void ya(Context context, vj.t7 platformOp) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(platformOp, "platformOp");
        yo.p.f438033b = platformOp;
        yo.o.f438024b = yx4.b.f440277b;
        Intent intent = new Intent(context, (Class<?>) ImageQueryMainUI.class);
        intent.putExtra("KEY_SUG_QUERY_TEXT", yx4.b.f440278c);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/ImageQueryPlugin", "startImageQueryMainActivity", "(Landroid/content/Context;Lcom/tencent/mm/api/IImageQueryComposeOp;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/ImageQueryPlugin", "startImageQueryMainActivity", "(Landroid/content/Context;Lcom/tencent/mm/api/IImageQueryComposeOp;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
