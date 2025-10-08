package com.tencent.mm.plugin.brandservice.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import bu0.m;
import bu0.x2;
import bu0.z;
import bv4.n0;
import ck1.a1;
import ck1.f1;
import ck1.w0;
import ck1.x0;
import ck1.y0;
import ck1.z0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.y9;
import java.util.HashMap;
import nt0.b2;
import nt0.x1;
import o53.a;
import oq4.l;
import p53.u0;
import qo4.o1;
import r53.i3;
import ur.d;
import vj.g;
import vj.n;
import vj.o;
import vr.v1;
import wq4.im;
import xp4.i1;
import xp4.j1;
import xp4.s3;
import xp4.t3;

/* loaded from: classes7.dex */
public class EnterpriseBizContactPlainListUI extends MMActivity {

    /* renamed from: e */
    public f1 f88586e;

    /* renamed from: f */
    public ListView f88587f;

    /* renamed from: g */
    public int f88588g;

    /* renamed from: h */
    public String f88589h;

    /* renamed from: i */
    public long f88590i;

    /* renamed from: m */
    public AdapterView.OnItemClickListener f88591m;

    public static void K6(EnterpriseBizContactPlainListUI enterpriseBizContactPlainListUI, int i16) throws Resources.NotFoundException {
        String str;
        g gVarD;
        im imVar = (im) enterpriseBizContactPlainListUI.f88586e.getItem(i16);
        String str2 = null;
        if (imVar == null || (str = imVar.f401714d) == null) {
            m2.e("MicroMsg.BrandService.EnterpriseBizContactPlainListUI", "item is null.", null);
            return;
        }
        int i17 = enterpriseBizContactPlainListUI.f88588g;
        if (i17 == 1) {
            u0 u0Var = (u0) n0.c(u0.class);
            String str3 = imVar.f401714d;
            ((a) u0Var).getClass();
            ((j1) ((o1) n0.c(o1.class))).aa(enterpriseBizContactPlainListUI.mController, null, imVar.f401714d, enterpriseBizContactPlainListUI.getString(R.string.i28), x1.f(str3), null, enterpriseBizContactPlainListUI.getString(R.string.ya), new z0(enterpriseBizContactPlainListUI, imVar));
            return;
        }
        if (i17 == 2) {
            Intent intent = new Intent();
            intent.putExtra("Contact_User", imVar.f401714d);
            ((d) ((v1) n0.c(v1.class))).f375172d.i(intent, enterpriseBizContactPlainListUI);
            return;
        }
        if (i17 == 3) {
            HashMap map = (HashMap) enterpriseBizContactPlainListUI.getIntent().getSerializableExtra("enterprise_extra_params");
            String str4 = (String) map.get("img_url");
            String str5 = (String) map.get("desc");
            String str6 = (String) map.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            String str7 = imVar.f401714d;
            t3 t3Var = s3.f426108a;
            y9 controller = enterpriseBizContactPlainListUI.getController();
            String string = enterpriseBizContactPlainListUI.getResources().getString(R.string.ya);
            a1 a1Var = new a1(enterpriseBizContactPlainListUI, str7);
            ((ww.z0) t3Var).getClass();
            i1.j(controller, str6, str4, str5, null, false, string, a1Var);
            return;
        }
        if (i17 == 4) {
            o oVarB = z.b(str);
            if (oVarB != null) {
                oVarB.J0();
                n nVar = oVarB.f383250x0;
                if (nVar != null && (gVarD = nVar.d()) != null) {
                    str2 = gVarD.f383063d;
                }
            }
            if (x8.K0(str2)) {
                return;
            }
            m mVarX0 = x2.Ia().x0(oVarB.G0());
            int i18 = mVarX0 != null ? mVarX0.field_qyUin : 0;
            int i19 = mVarX0 != null ? mVarX0.field_userUin : 0;
            m mVarX02 = x2.Ia().x0(oVarB.field_username);
            g0.INSTANCE.c(13419, Integer.valueOf(i18), Integer.valueOf(mVarX02 != null ? mVarX02.field_qyUin : 0), Integer.valueOf(i19), 1);
            Intent intent2 = new Intent();
            intent2.putExtra("rawUrl", str2);
            intent2.putExtra("useJs", true);
            intent2.putExtra("srcUsername", imVar.f401714d);
            intent2.putExtra("enterprise_biz_name", enterpriseBizContactPlainListUI.f88589h);
            intent2.putExtra("biz_chat_chat_id", enterpriseBizContactPlainListUI.f88590i);
            l.n(enterpriseBizContactPlainListUI.getContext(), "webview", ".ui.tools.WebViewUI", intent2, 1);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a93;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f88587f = (ListView) findViewById(R.id.dh2);
        if (this.f88586e == null) {
            this.f88586e = new f1(this, this);
            this.f88591m = new w0(this);
        }
        m2.j("MicroMsg.BrandService.EnterpriseBizContactPlainListUI", "count = %s", Integer.valueOf(this.f88586e.getCount()));
        d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(this.f88589h, true);
        if (this.f88588g == 2) {
            setMMTitle(R.string.c1_);
        } else if (d3VarN != null) {
            setMMTitle(d3VarN.k2());
        }
        if (d3VarN == null || !d3VarN.u2() || this.f88586e.getCount() <= 0) {
            this.f88587f.setVisibility(8);
            TextView textView = (TextView) findViewById(R.id.dh3);
            textView.setText(R.string.c1g);
            textView.setVisibility(0);
        } else {
            this.f88587f.setVisibility(0);
            this.f88587f.setAdapter((ListAdapter) this.f88586e);
            this.f88587f.setOnItemClickListener(this.f88591m);
        }
        setBackBtn(new x0(this));
        setToTop(new y0(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (this.f88588g == 4) {
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f88588g = getIntent().getIntExtra("enterprise_scene", 2);
        this.f88589h = getIntent().getStringExtra("enterprise_biz_name");
        this.f88590i = getIntent().getLongExtra("biz_chat_chat_id", -1L);
        m2.j("MicroMsg.BrandService.EnterpriseBizContactPlainListUI", "bizName = %s", this.f88589h);
        initView();
        x2.Ka().add(this.f88586e);
        ((u1) ((i3) rg0.j1.s(i3.class))).fa().a(this.f88586e);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        x2.Ka().remove(this.f88586e);
        ((u1) ((i3) rg0.j1.s(i3.class))).fa().e(this.f88586e);
        this.f88586e.c();
        f1 f1Var = this.f88586e;
        rw4.g gVar = f1Var.f24467p;
        if (gVar != null) {
            gVar.a();
            f1Var.f24467p = null;
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (b2.H(this.f88589h)) {
            return;
        }
        m2.e("MicroMsg.BrandService.EnterpriseBizContactPlainListUI", "%s !isContact", this.f88589h);
        finish();
    }
}
