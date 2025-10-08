package com.tencent.mm.plugin.fav.offline.ui;

import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.o;
import com.tencent.mm.plugin.fav.ui.q5;
import com.tencent.mm.plugin.fav.ui.y5;
import com.tencent.mm.sdk.platformtools.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import j02.e;
import java.io.IOException;
import java.util.LinkedList;
import n02.a;
import o02.b;
import o02.g;
import o02.h;
import o02.i;
import tw4.e1;
import vz1.d2;
import vz1.g4;
import vz1.l2;

/* loaded from: classes9.dex */
public class FavOfflineWebViewUI extends MMActivity {

    /* renamed from: e */
    public MMWebView f94717e;

    /* renamed from: f */
    public String f94718f;

    /* renamed from: g */
    public d2 f94719g;

    /* renamed from: h */
    public a f94720h;

    /* renamed from: i */
    public o02.a f94721i;

    /* renamed from: m */
    public boolean f94722m = true;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.abs;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        setBackGroundColorResource(R.color.aaw);
        setBackBtn(new b(this), R.raw.actionbar_icon_dark_close);
        addIconOptionMenu(0, R.raw.actionbar_icon_dark_more, new g(this));
        MMWebView mMWebView = (MMWebView) getContentView().findViewById(R.id.phz);
        mMWebView.getClass();
        this.f94717e = mMWebView;
        this.f94717e.getSettings().E(true);
        this.f94717e.getSettings().h(true);
        this.f94717e.addJavascriptInterface(this.f94721i, "java_obj");
        this.f94717e.setWebViewClient(new h(this));
        try {
            this.f94717e.loadDataWithBaseURL(i1.b(getContext(), new r6(w6.i(w6.i(this.f94720h.field_path, false), false))).toString(), w6.N(this.f94720h.field_path), "text/html", ProtocolPackage.ServerEncoding, null);
        } catch (IOException unused) {
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 != 1) {
            return;
        }
        String stringExtra = intent.getStringExtra("Select_Conv_User");
        if (x8.K0(stringExtra)) {
            return;
        }
        if (new l2().c(this.f94719g)) {
            m2.j("MicroMsg.offline.FavOfflineWebViewUI", "[onActivityResult], FavSendFilter filter true", null);
            e1.S(getApplicationContext(), getString(R.string.cck));
            return;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(this.f94719g);
        r3 r3VarP = e1.P(getContext(), "", getString(R.string.cax), true, false, null);
        y5 y5Var = new y5();
        y5Var.f95940b = stringExtra;
        y5Var.f95941c = intent.getStringExtra("custom_send_text");
        y5Var.f95943e = linkedList;
        q5.h(getContext(), y5Var, new i(this, r3VarP));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f94718f = getIntent().getStringExtra("key_path");
        long longExtra = getIntent().getLongExtra("key_detail_info_id", 0L);
        if (longExtra == 0) {
            m2.e("MicroMsg.offline.FavOfflineWebViewUI", "favLocalId is 0l!!!", null);
            finish();
            return;
        }
        a aVarG0 = ((e) n0.c(e.class)).da().G0(this.f94718f);
        this.f94720h = aVarG0;
        if (aVarG0 == null) {
            m2.e("MicroMsg.offline.FavOfflineWebViewUI", "favOffline is null!!!", null);
            finish();
            return;
        }
        d2 d2VarV = ((o) ((g4) n0.c(g4.class))).Ta().v(longExtra);
        this.f94719g = d2VarV;
        if (d2VarV == null) {
            m2.e("MicroMsg.offline.FavOfflineWebViewUI", "curInfo is null!!!", null);
            finish();
            return;
        }
        m2.j("MicroMsg.offline.FavOfflineWebViewUI", "mUrl : %s", this.f94718f);
        if (x8.K0(this.f94718f)) {
            m2.e("MicroMsg.offline.FavOfflineWebViewUI", "mUrl is null!!!", null);
            finish();
        } else {
            this.f94721i = new o02.a(this, this.f94720h);
            initView();
        }
    }
}
