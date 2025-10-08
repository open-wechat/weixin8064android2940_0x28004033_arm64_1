package com.tencent.mm.plugin.shake.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.ui.base.preference.MMPreference;
import nt0.n8;
import vr.v1;
import wq4.ff3;

/* loaded from: classes9.dex */
public class TVInfoUI extends MMPreference implements yy0.r0, com.tencent.mm.modelbase.u0 {

    /* renamed from: r */
    public static final /* synthetic */ int f152471r = 0;

    /* renamed from: e */
    public com.tencent.mm.ui.base.preference.r f152472e;

    /* renamed from: f */
    public ImageView f152473f;

    /* renamed from: h */
    public TextView f152475h;

    /* renamed from: i */
    public TextView f152476i;

    /* renamed from: m */
    public lq3.i f152477m;

    /* renamed from: n */
    public long f152478n;

    /* renamed from: p */
    public lq3.h f152480p;

    /* renamed from: g */
    public String f152474g = "";

    /* renamed from: o */
    public boolean f152479o = false;

    /* renamed from: q */
    public boolean f152481q = false;

    public static void M6(TVInfoUI tVInfoUI, String str) {
        tVInfoUI.getClass();
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("show_bottom", false);
        intent.putExtra("geta8key_scene", 10);
        ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.z(intent, tVInfoUI);
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        if (str == null) {
            m2.e("MicroMsg.TVInfoUI", "onUpdateEnable pic, url  is null ", null);
            return;
        }
        try {
            x3.h(new n1(this, str, bitmap));
        } catch (Exception e16) {
            m2.e("MicroMsg.TVInfoUI", "onGetPictureFinish : [%s]", e16.getLocalizedMessage());
            m2.n("MicroMsg.TVInfoUI", e16, "", new Object[0]);
        }
    }

    public final void N6(lq3.i iVar) {
        if (iVar == null) {
            m2.e("MicroMsg.TVInfoUI", "refreshViewByProduct(), pd == null", null);
            finish();
            return;
        }
        this.f152475h.setText(iVar.field_title);
        if (x8.K0(iVar.field_topic)) {
            this.f152476i.setVisibility(8);
        } else {
            this.f152476i.setText(iVar.field_topic);
        }
        this.f152473f = (ImageView) findViewById(R.id.oqz);
        if (!x8.K0(iVar.field_playurl)) {
            ImageView imageView = (ImageView) findViewById(R.id.oqy);
            imageView.setVisibility(0);
            imageView.setOnClickListener(new g1(this, iVar));
            this.f152473f.setOnClickListener(new h1(this, iVar));
        }
        addIconOptionMenu(0, R.raw.icons_outlined_more, new i1(this));
        if (!x8.K0(iVar.field_id) && !this.f152479o && !getIntent().getBooleanExtra("key_TV_come_from_shake", false)) {
            n8.e().g(new jq3.g(iVar.field_id, getIntent().getIntExtra("key_TV_getProductInfoScene", 0)));
            this.f152479o = true;
        }
        this.f152473f.setVisibility(0);
        setBackBtn(new j1(this));
        x3.h(new k1(this, iVar));
    }

    public final void O6() {
        i8 i8VarCh;
        this.f152478n = getIntent().getLongExtra("key_TVInfoUI_chatting_msgId", 0L);
        String stringExtra = getIntent().getStringExtra("key_TVInfoUI_chatting_talker");
        if (this.f152478n <= 0 || !rg0.j1.a() || (i8VarCh = sn0.g0.ch(stringExtra, this.f152478n)) == null || i8VarCh.getMsgId() <= 0) {
            return;
        }
        i8VarCh.m1(this.f152480p.l());
        ((k8) n8.b().v()).vb(this.f152478n, i8VarCh, true);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getHeaderResourceId() {
        return R.layout.d2g;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d2f;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.cv;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        byte[] byteArrayExtra;
        setMMTitle(R.string.ib0);
        this.f152472e = getPreferenceScreen();
        this.f152475h = (TextView) findViewById(R.id.or0);
        this.f152476i = (TextView) findViewById(R.id.or1);
        String stringExtra = getIntent().getStringExtra("key_TV_xml");
        if (x8.K0(stringExtra) && (byteArrayExtra = getIntent().getByteArrayExtra("key_TV_xml_bytes")) != null) {
            stringExtra = new String(byteArrayExtra);
        }
        lq3.i iVarB = lq3.j.b(stringExtra);
        this.f152477m = iVarB;
        if (iVarB != null) {
            N6(iVarB);
        } else {
            m2.e("MicroMsg.TVInfoUI", "initView(), tv == null", null);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).getClass();
        yy0.w0.a(this);
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).getClass();
        yy0.w0.e(this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        n8.e().s(com.tencent.mm.plugin.appbrand.jsapi.share.c0.CTRL_INDEX, this);
        super.onPause();
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x00e5 A[Catch: Exception -> 0x0174, TryCatch #0 {Exception -> 0x0174, blocks: (B:64:0x0010, B:66:0x0020, B:69:0x002c, B:71:0x0038, B:74:0x0040, B:77:0x004a, B:79:0x0054, B:81:0x005a, B:84:0x0061, B:87:0x0095, B:89:0x00a7, B:91:0x00b2, B:93:0x00b8, B:95:0x00cb, B:96:0x00e5, B:99:0x00fd, B:102:0x0120, B:104:0x013e, B:106:0x0158), top: B:113:0x0010 }] */
    @Override // com.tencent.mm.ui.base.preference.MMPreference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r r8, com.tencent.mm.ui.base.preference.Preference r9) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.shake.ui.TVInfoUI.onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r, com.tencent.mm.ui.base.preference.Preference):boolean");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        n8.e().a(com.tencent.mm.plugin.appbrand.jsapi.share.c0.CTRL_INDEX, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        String str2;
        String str3;
        com.tencent.mm.protobuf.f fVar;
        if (n1Var == null) {
            m2.s("MicroMsg.TVInfoUI", "scene == null", null);
            return;
        }
        if (n1Var.getType() == 552) {
            if (i16 != 0 || i17 != 0) {
                m2.e("MicroMsg.TVInfoUI", "onSceneEnd() errType = [%s], errCode = [%s]", Integer.valueOf(i16), Integer.valueOf(i17));
                co.a.makeText(this, R.string.ib1, 0).show();
                return;
            }
            if (this.f152477m == null) {
                m2.s("MicroMsg.TVInfoUI", "onSceneEnd tv == null", null);
                return;
            }
            com.tencent.mm.modelbase.o oVar = ((jq3.g) n1Var).f282250e;
            ff3 ff3Var = (oVar == null || (fVar = oVar.f66621b.f66604a) == null) ? null : (ff3) fVar;
            if (ff3Var == null) {
                m2.s("MicroMsg.TVInfoUI", "onSceneEnd tvInfo == null", null);
                return;
            }
            String str4 = ff3Var.f399020e;
            if (str4 != null) {
                lq3.i iVarB = lq3.j.b(str4);
                lq3.i iVar = this.f152477m;
                if (iVar == null || (str2 = iVar.field_xml) == null || iVarB == null || (str3 = iVarB.field_xml) == null || str2.equals(str3)) {
                    return;
                }
                this.f152477m = iVarB;
                N6(iVarB);
            }
        }
    }
}
