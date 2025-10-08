package com.tencent.mm.plugin.game.ui;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.ui.ic;
import com.tencent.tmassistantsdk.openSDK.ITMQQDownloaderOpenSDK;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes9.dex */
public class GameCenterUI5 extends GameCenterBaseUI implements com.tencent.mm.modelbase.u0 {
    public Dialog A;
    public boolean B = true;

    /* renamed from: s */
    public GameNewTopBannerView f132290s;

    /* renamed from: t */
    public GameIndexSearchView f132291t;

    /* renamed from: u */
    public GameIndexWxagView f132292u;

    /* renamed from: v */
    public GameMessageBubbleView f132293v;

    /* renamed from: w */
    public GameBlockView f132294w;

    /* renamed from: x */
    public GameRecomBlockView f132295x;

    /* renamed from: y */
    public GameNewClassifyView f132296y;

    /* renamed from: z */
    public GameIndexListView f132297z;

    /* JADX WARN: Removed duplicated region for block: B:370:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0603  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x07d6  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x07fb  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x08aa  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x08af  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x0a8f  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x0c00  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void Q6(com.tencent.mm.plugin.game.ui.GameCenterUI5 r35, com.tencent.mm.plugin.game.model.x1 r36, int r37) {
        /*
            Method dump skipped, instructions count: 3084
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.ui.GameCenterUI5.Q6(com.tencent.mm.plugin.game.ui.GameCenterUI5, com.tencent.mm.plugin.game.model.x1, int):void");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.beb;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setBackBtn(new j0(this));
        setMMTitle(R.string.fq7);
        GameIndexListView gameIndexListView = (GameIndexListView) findViewById(R.id.gl8);
        this.f132297z = gameIndexListView;
        gameIndexListView.setVisibility(8);
        View viewInflate = getLayoutInflater().inflate(R.layout.bgf, (ViewGroup) this.f132297z, false);
        this.f132297z.addHeaderView(viewInflate);
        this.f132290s = (GameNewTopBannerView) viewInflate.findViewById(R.id.gpe);
        this.f132291t = (GameIndexSearchView) viewInflate.findViewById(R.id.glr);
        this.f132292u = (GameIndexWxagView) viewInflate.findViewById(R.id.gls);
        this.f132293v = (GameMessageBubbleView) viewInflate.findViewById(R.id.gnl);
        this.f132294w = (GameBlockView) viewInflate.findViewById(R.id.giu);
        this.f132295x = (GameRecomBlockView) viewInflate.findViewById(R.id.gob);
        this.f132296y = (GameNewClassifyView) viewInflate.findViewById(R.id.gnx);
    }

    @Override // com.tencent.mm.plugin.game.ui.GameCenterBaseUI, com.tencent.mm.plugin.game.ui.GameCenterActivity, com.tencent.mm.plugin.game.ui.GameBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameCenterUI5", "account not ready", null);
            finish();
            return;
        }
        GameIndexListView.setSourceScene(this.f132271m);
        rg0.j1.d().a(2994, this);
        initView();
        aw2.f.l().postToWorker(new o0(this));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameCenterUI5", "fromScene = %d", Integer.valueOf(this.f132271m));
    }

    @Override // com.tencent.mm.plugin.game.ui.GameBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameCenterUI5", "onDestroy", null);
        super.onDestroy();
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameCenterUI5", "account not ready", null);
            return;
        }
        aw2.d dVar = aw2.b.f10079a;
        synchronized (dVar) {
            Map map = dVar.f10086a;
            if (map != null) {
                ((LinkedHashMap) map).clear();
            }
            dVar.f10087b = false;
        }
        rg0.j1.d().s(2994, this);
        com.tencent.mm.plugin.game.model.a aVarAa = ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).aa();
        aVarAa.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameAppCacheService", "clear cached apppinfos", null);
        LinkedList linkedList = aVarAa.f131761b;
        if (linkedList != null) {
            linkedList.clear();
        }
        LinkedList linkedList2 = aVarAa.f131760a;
        if (linkedList2 != null) {
            linkedList2.clear();
        }
        com.tencent.mm.plugin.game.model.y3.a();
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(com.tencent.mm.plugin.game.model.y3.f132106b == null);
        objArr[1] = Boolean.valueOf(com.tencent.mm.plugin.game.model.y3.f132105a == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QQDownloaderSDKWrapper", "destroyQQDownloader, sdk is null : [%b], instance is null : [%b]", objArr);
        ITMQQDownloaderOpenSDK iTMQQDownloaderOpenSDK = com.tencent.mm.plugin.game.model.y3.f132106b;
        if (iTMQQDownloaderOpenSDK != null) {
            iTMQQDownloaderOpenSDK.destroyQQDownloaderOpenSDK();
        }
        com.tencent.mm.plugin.game.model.y3.f132106b = null;
        com.tencent.mm.plugin.game.model.y3.f132105a = null;
    }

    @Override // com.tencent.mm.plugin.game.ui.GameCenterBaseUI, com.tencent.mm.plugin.game.ui.GameBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        GameDownloadView gameDownloadView;
        com.tencent.mm.plugin.game.model.c0 c0Var;
        super.onResume();
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameCenterUI5", "account not ready", null);
            return;
        }
        if (!this.B) {
            ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).aa().a(this);
            GameMessageBubbleView gameMessageBubbleView = this.f132293v;
            gameMessageBubbleView.f132489e.setOnClickListener(null);
            gameMessageBubbleView.setVisibility(8);
            if (this.f132270i) {
                this.f132293v.a();
            }
            a0 a0Var = this.f132294w.f132255h;
            if (a0Var != null && (c0Var = (gameDownloadView = a0Var.f132579e).f132335g) != null) {
                c0Var.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
                gameDownloadView.f132335g.b();
                com.tencent.mm.sdk.platformtools.x3.h(new e3(gameDownloadView));
            }
            GameIndexListView gameIndexListView = this.f132297z;
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) gameIndexListView.getLayoutManager();
            int iW = linearLayoutManager.w();
            gameIndexListView.f132426c2.notifyItemRangeChanged(iW, (linearLayoutManager.y() - iW) + 1);
        }
        this.B = false;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameCenterUI5", "errType: %d errCode: %d, scene: %d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(n1Var.hashCode()));
        if (i16 == 0 && i17 == 0) {
            if (n1Var.getType() != 2994) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            aw2.f.l().postToWorker(new l0(this, ((com.tencent.mm.plugin.game.model.d3) n1Var).f131835e.f66621b.f66604a, jCurrentTimeMillis));
            return;
        }
        ((f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).getClass();
        if (!ic.a(this, i16, i17, str, 4)) {
            co.a.makeText(this, getString(R.string.fna, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
        }
        Dialog dialog = this.A;
        if (dialog != null) {
            dialog.cancel();
        }
    }
}
