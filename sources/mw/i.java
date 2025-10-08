package mw;

import android.content.Context;
import android.content.Intent;
import bs.v;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.handoff.model.HandOffFile;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import rg0.j1;
import tw4.u7;
import vt.i0;
import wt.e0;
import zh1.h0;

/* loaded from: classes6.dex */
public class i extends h0 {
    @Override // zh1.h0, zh1.a0
    public void M(BallInfo ballInfo) {
    }

    @Override // zh1.a0
    public void k0(BallInfo ballInfo) {
        Set set = vx4.b.f387145x;
        if (ballInfo == null || ballInfo.G == null) {
            return;
        }
        m2.j("MicroMsg.FilesFloatBall.FilesPageFloatBallHelper", "handleBallInfoClicked, openFile ballInfo:%s", ballInfo);
        Context context = a3.f181960a;
        long j16 = vx4.b.f387147z + 30000;
        long jCurrentTimeMillis = System.currentTimeMillis();
        vx4.b.f387147z = jCurrentTimeMillis;
        if (j16 < jCurrentTimeMillis) {
            j1.i();
            vx4.b.f387146y = j1.u().l();
        }
        if (!vx4.b.f387146y) {
            u7.k(context, null);
            return;
        }
        boolean z16 = ballInfo.G.getBoolean("ifAppAttachDownloadUI");
        String string = ballInfo.G.getString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
        if (!w6.k(string)) {
            m2.j("MicroMsg.FilesFloatBall.FilesPageFloatBallHelper", "handleBallInfoClicked() %s not exist", string);
            r1 r1Var = new r1(context);
            r1Var.t("");
            r1Var.g(context.getString(R.string.cfe));
            r1Var.a(true);
            r1Var.l(null);
            r1Var.o();
            ((i0) ((e0) n0.c(e0.class))).da().P(ballInfo);
            return;
        }
        if (!z16) {
            String string2 = ballInfo.G.getString("fileExt");
            String string3 = ballInfo.G.getString("appId");
            String string4 = ballInfo.G.getString("processName");
            boolean z17 = ballInfo.G.getBoolean("showMenu");
            ((mx2.i) n0.c(mx2.i.class)).B9(HandOffFile.fromBallInfo(ballInfo));
            if (x8.K0(string4)) {
                ((as.a) ((v) n0.c(v.class))).ga(string, string2, 9);
                return;
            } else {
                ((h4) n0.c(h4.class)).M6(context, string, string2, string3, z17, string4);
                return;
            }
        }
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.ui.chatting.AppAttachNewDownloadUI");
        ji1.m.b(intent, ballInfo.G, vx4.b.f387145x);
        intent.getExtras().putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 9);
        intent.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/chatting/floatball/FilesPageFloatBallHelper", "handleBallInfoClicked", "(Lcom/tencent/mm/plugin/ball/model/BallInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/chatting/floatball/FilesPageFloatBallHelper", "handleBallInfoClicked", "(Lcom/tencent/mm/plugin/ball/model/BallInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // zh1.a0
    public void w0(BallInfo ballInfo) {
    }
}
