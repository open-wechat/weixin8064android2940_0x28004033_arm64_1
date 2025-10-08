package com.tencent.mm.plugin.fav.ui.detail;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.FavChatVoiceView;
import com.tencent.mm.plugin.fav.ui.p6;
import com.tencent.mm.sdk.platformtools.SensorController;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u7;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.LinkedList;
import vz1.a3;
import vz1.g4;
import wq4.zk0;

/* loaded from: classes13.dex */
public class FavoriteVoiceDetailUI extends BaseFavDetailReportUI implements ht4.o0 {

    /* renamed from: n, reason: collision with root package name */
    public vz1.d2 f95091n;

    /* renamed from: o, reason: collision with root package name */
    public long f95092o;

    /* renamed from: p, reason: collision with root package name */
    public a3 f95093p;

    /* renamed from: q, reason: collision with root package name */
    public FavChatVoiceView f95094q;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ace;
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavSearchReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchAlgorithmException {
        super.onCreate(bundle);
        setMMTitle(getString(R.string.c_m));
        this.f95092o = getIntent().getLongExtra("key_detail_info_id", -1L);
        String stringExtra = getIntent().getStringExtra("key_detail_data_id");
        vz1.d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(this.f95092o);
        this.f95091n = d2VarV;
        if (d2VarV == null) {
            m2.s("MicroMsg.FavoriteDetailUI", "get fav item info error", null);
            finish();
        } else {
            if (!x8.K0(stringExtra)) {
                Iterator it = this.f95091n.field_favProto.f410838f.iterator();
                while (it.hasNext()) {
                    if (!((zk0) it.next()).T.equals(stringExtra)) {
                        it.remove();
                    }
                }
            }
            N6(this.f95091n);
            this.f95093p = new a3();
            FavChatVoiceView favChatVoiceView = (FavChatVoiceView) findViewById(R.id.dto);
            this.f95094q = favChatVoiceView;
            favChatVoiceView.setVoiceHelper(this.f95093p);
            t1.a(this, this.f95091n);
            zk0 zk0VarG = vz1.o1.G(this.f95091n);
            String strX = vz1.o1.x(zk0VarG);
            int iY = vz1.o1.Y(zk0VarG.K);
            if (!w6.k(strX)) {
                vz1.o1.t0(this.f95091n, true);
            }
            String string = ((String) p6.b(this, (int) vz1.o1.V(zk0VarG.f416120y))).toString();
            FavChatVoiceView favChatVoiceView2 = this.f95094q;
            favChatVoiceView2.getClass();
            boolean z16 = x8.f182599a;
            if (strX == null) {
                strX = "";
            }
            favChatVoiceView2.f94763h = strX;
            favChatVoiceView2.f94764i = iY;
            favChatVoiceView2.setText(string);
            setBackBtn(new g2(this));
            addIconOptionMenu(0, R.string.jzq, R.raw.icons_outlined_more, new l2(this));
        }
        ((ht4.q0) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta()).add(this);
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        FavChatVoiceView favChatVoiceView = this.f95094q;
        if (favChatVoiceView != null) {
            favChatVoiceView.d();
        }
        a3 a3Var = this.f95093p;
        if (a3Var != null) {
            a3Var.c();
            SensorController sensorController = a3.f387284p;
            if (sensorController != null) {
                sensorController.a();
            }
            u7 u7Var = a3Var.f387290i;
            if (u7Var != null) {
                u7Var.b();
            }
            a3.f387284p = null;
            ((LinkedList) a3Var.f387293o).clear();
        }
        ((ht4.q0) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta()).remove(this);
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) throws NoSuchAlgorithmException {
        vz1.d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(this.f95092o);
        this.f95091n = d2VarV;
        if (d2VarV == null) {
            m2.s("MicroMsg.FavoriteDetailUI", "on notify changed, get fav item info error", null);
            finish();
            return;
        }
        if (d2VarV.field_itemStatus == 10 && u0Var != null && u0Var.f264844c != null && d2VarV.field_favProto.f410838f.size() > 0) {
            zk0 zk0VarG = vz1.o1.G(this.f95091n);
            String strX = vz1.o1.x(zk0VarG);
            int iY = vz1.o1.Y(zk0VarG.K);
            m2.j("MicroMsg.FavoriteDetailUI", "on notify changed, favVoiceView.updateInfo", null);
            String string = ((String) p6.b(this, (int) vz1.o1.V(zk0VarG.f416120y))).toString();
            FavChatVoiceView favChatVoiceView = this.f95094q;
            favChatVoiceView.getClass();
            boolean z16 = x8.f182599a;
            if (strX == null) {
                strX = "";
            }
            favChatVoiceView.f94763h = strX;
            favChatVoiceView.f94764i = iY;
            favChatVoiceView.setText(string);
        }
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f95093p.c();
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
