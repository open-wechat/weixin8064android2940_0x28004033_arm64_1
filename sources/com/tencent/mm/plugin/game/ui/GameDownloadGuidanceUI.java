package com.tencent.mm.plugin.game.ui;

import android.app.Dialog;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ic;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes9.dex */
public class GameDownloadGuidanceUI extends GameCenterBaseUI implements com.tencent.mm.modelbase.u0 {

    /* renamed from: s */
    public Dialog f132323s;

    /* renamed from: t */
    public LinearLayout f132324t;

    /* renamed from: u */
    public TextView f132325u;

    /* renamed from: v */
    public TextView f132326v;

    /* renamed from: w */
    public TextView f132327w;

    /* renamed from: x */
    public boolean f132328x;

    /* renamed from: y */
    public String f132329y = "";

    /* renamed from: z */
    public vv2.e2 f132330z;

    public void Q6(com.tencent.mm.plugin.game.model.v1 v1Var, int i16) {
        if (isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GameDownloadGuidanceUI", "GameDownloadGuidanceUI hasFinished", null);
            return;
        }
        if (v1Var != null) {
            vv2.e2 e2Var = v1Var.f132060a;
            if ((e2Var != null ? e2Var.f386361d : null) != null) {
                if ((e2Var != null ? e2Var.f386362e : null) != null) {
                    this.f132329y = (e2Var != null ? e2Var.f386362e : null).f386635d;
                } else {
                    this.f132329y = "";
                }
                if (x8.K0(this.f132329y)) {
                    if (this.f132328x) {
                        removeOptionMenu(0);
                        this.f132328x = false;
                    }
                } else if (!this.f132328x) {
                    addIconOptionMenu(0, R.raw.actionbar_setting_icon, new z2(this));
                    this.f132328x = true;
                }
                this.f132324t.setVisibility(0);
                vv2.a0 a0Var = e2Var != null ? e2Var.f386361d : null;
                if (x8.K0(a0Var.f386260d)) {
                    this.f132325u.setVisibility(8);
                } else {
                    this.f132325u.setText(a0Var.f386260d);
                    this.f132325u.setVisibility(0);
                }
                if (x8.K0(a0Var.f386261e)) {
                    this.f132326v.setVisibility(8);
                } else {
                    this.f132326v.setText(a0Var.f386261e);
                    this.f132326v.setVisibility(0);
                }
                if (x8.K0(a0Var.f386262f)) {
                    this.f132327w.setVisibility(8);
                } else {
                    this.f132327w.setText(a0Var.f386262f);
                    this.f132327w.setVisibility(0);
                }
                if (i16 == 2) {
                    aw2.f.l().postToWorker(new y2(this));
                    return;
                }
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameDownloadGuidanceUI", "Null data", null);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bg9;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setBackBtn(new u2(this));
        setMMTitle(R.string.fq7);
        this.f132324t = (LinearLayout) findViewById(R.id.cg7);
        this.f132325u = (TextView) findViewById(R.id.j8i);
        this.f132326v = (TextView) findViewById(R.id.mgc);
        this.f132327w = (TextView) findViewById(R.id.mg4);
    }

    @Override // com.tencent.mm.plugin.game.ui.GameCenterBaseUI, com.tencent.mm.plugin.game.ui.GameCenterActivity, com.tencent.mm.plugin.game.ui.GameBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        rg0.j1.d().a(2586, this);
        initView();
        aw2.f.l().postToWorker(new x2(this));
    }

    @Override // com.tencent.mm.plugin.game.ui.GameBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameDownloadGuidanceUI", "onDestroy", null);
        super.onDestroy();
        aw2.d dVar = aw2.b.f10079a;
        synchronized (dVar) {
            Map map = dVar.f10086a;
            if (map != null) {
                ((LinkedHashMap) map).clear();
            }
            dVar.f10087b = false;
        }
        rg0.j1.d().s(2586, this);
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
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameDownloadGuidanceUI", "errType: %d errCode: %d, scene: %d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(n1Var.hashCode()));
        if (i16 == 0 && i17 == 0) {
            if (n1Var.getType() != 2586) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            aw2.f.l().postToWorker(new b3(this, ((com.tencent.mm.plugin.game.model.e3) n1Var).f131868d.f66621b.f66604a, jCurrentTimeMillis));
            return;
        }
        ((f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).getClass();
        if (!ic.a(this, i16, i17, str, 4)) {
            co.a.makeText(this, getString(R.string.fna, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
        }
        Dialog dialog = this.f132323s;
        if (dialog != null) {
            dialog.cancel();
        }
    }
}
