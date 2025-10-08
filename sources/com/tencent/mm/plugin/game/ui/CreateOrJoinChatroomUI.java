package com.tencent.mm.plugin.game.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.modelbiz.CreateChatroom;
import com.tencent.mm.opensdk.modelbiz.JoinChatroom;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMBaseActivity;

@tw4.a(7)
/* loaded from: classes9.dex */
public class CreateOrJoinChatroomUI extends MMBaseActivity {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f132216r = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f132217f;

    /* renamed from: g, reason: collision with root package name */
    public String f132218g;

    /* renamed from: h, reason: collision with root package name */
    public String f132219h;

    /* renamed from: i, reason: collision with root package name */
    public String f132220i;

    /* renamed from: m, reason: collision with root package name */
    public String f132221m;

    /* renamed from: n, reason: collision with root package name */
    public String f132222n;

    /* renamed from: o, reason: collision with root package name */
    public String f132223o;

    /* renamed from: p, reason: collision with root package name */
    public String f132224p;

    /* renamed from: q, reason: collision with root package name */
    public ProgressDialog f132225q = null;

    public static void F6(CreateOrJoinChatroomUI createOrJoinChatroomUI, String str) {
        createOrJoinChatroomUI.getClass();
        Intent intent = new Intent();
        String strCa = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ca(createOrJoinChatroomUI, createOrJoinChatroomUI.f132219h);
        intent.putExtra("action", createOrJoinChatroomUI.f132217f);
        intent.putExtra("app_name", strCa);
        intent.putExtra("rawUrl", str);
        oq4.l.n(createOrJoinChatroomUI, "webview", ".ui.tools.game.GameChattingRoomWebViewUI", intent, 5);
    }

    public final void G6() {
        ProgressDialog progressDialog = this.f132225q;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.f132225q.cancel();
    }

    public final void H6(int i16) {
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = this.f132219h;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str);
        Bundle bundle = new Bundle();
        if (this.f132217f.equals("action_create")) {
            CreateChatroom.Resp resp = new CreateChatroom.Resp();
            if (mVarG != null) {
                resp.openId = mVarG.field_openId;
            }
            resp.transaction = this.f132220i;
            resp.extMsg = this.f132224p;
            resp.errCode = i16;
            resp.toBundle(bundle);
        } else if (this.f132217f.equals("action_join")) {
            JoinChatroom.Resp resp2 = new JoinChatroom.Resp();
            if (mVarG != null) {
                resp2.openId = mVarG.field_openId;
            }
            resp2.transaction = this.f132220i;
            resp2.extMsg = this.f132224p;
            resp2.errCode = i16;
            resp2.toBundle(bundle);
        }
        MMessageActV2.Args args = new MMessageActV2.Args();
        args.targetPkgName = this.f132218g;
        args.bundle = bundle;
        args.flags = 268435456;
        com.tencent.mm.pluginsdk.model.app.k1.g(bundle);
        com.tencent.mm.pluginsdk.model.app.k1.h(bundle);
        MMessageActV2.send(com.tencent.mm.sdk.platformtools.a3.f181960a, args);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 5) {
            if (i17 == 4) {
                H6(0);
            } else if (i17 == 5) {
                if (intent != null) {
                    ((com.tencent.mm.app.plugin.j) qo4.x1.a()).b(this, intent.getStringExtra("rawUrl"), true, null, null);
                }
            } else if (i17 == 0) {
                H6(-2);
            }
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreateOrJoinChatroomUI", "onCreate", null);
        com.tencent.mm.plugin.game.commlib.util.i.a(this);
        Intent intent = getIntent();
        this.f132217f = intent.getStringExtra("action");
        this.f132218g = intent.getStringExtra("package_name");
        this.f132219h = intent.getStringExtra("key_app_id");
        this.f132220i = intent.getStringExtra("key_transaction");
        this.f132221m = intent.getStringExtra(oa.b.GROUP_ID);
        this.f132222n = intent.getStringExtra("chatroom_name");
        this.f132223o = intent.getStringExtra("chatroom_nickname");
        this.f132224p = intent.getStringExtra("ext_msg");
        if (x8.K0(this.f132217f) || x8.K0(this.f132219h) || x8.K0(this.f132221m)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CreateOrJoinChatroomUI", "Invalid args", null);
            finish();
            return;
        }
        this.f132225q = tw4.e1.P(this, "", getBaseContext().getString(R.string.fpq), true, true, null);
        if (!this.f132217f.equals("action_create")) {
            if (this.f132217f.equals("action_join")) {
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66574a = new vv2.j1();
                lVar.f66575b = new vv2.k1();
                lVar.f66576c = "/cgi-bin/mmgame-bin/gamejoinchatroom";
                lVar.f66577d = 1206;
                com.tencent.mm.modelbase.o oVarA = lVar.a();
                vv2.j1 j1Var = (vv2.j1) oVarA.f66620a.f66594a;
                j1Var.f386521d = this.f132219h;
                j1Var.f386522e = this.f132221m;
                String str = this.f132223o;
                j1Var.f386523f = new com.tencent.mm.protobuf.g(str == null ? new byte[0] : str.getBytes());
                com.tencent.mm.modelbase.c3.d(oVarA, new q(this), false);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreateOrJoinChatroomUI", "createChatroom, appid = %s, groupId = %s, ChatRoomName = %s", this.f132219h, this.f132221m, this.f132222n);
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66574a = new vv2.s0();
        lVar2.f66575b = new vv2.t0();
        lVar2.f66576c = "/cgi-bin/mmgame-bin/gamecreatechatroom";
        lVar2.f66577d = 1205;
        com.tencent.mm.modelbase.o oVarA2 = lVar2.a();
        vv2.s0 s0Var = (vv2.s0) oVarA2.f66620a.f66594a;
        s0Var.f386751d = this.f132219h;
        s0Var.f386752e = this.f132221m;
        String str2 = this.f132222n;
        s0Var.f386753f = new com.tencent.mm.protobuf.g(str2 == null ? new byte[0] : str2.getBytes());
        String str3 = this.f132223o;
        s0Var.f386754g = new com.tencent.mm.protobuf.g(str3 == null ? new byte[0] : str3.getBytes());
        com.tencent.mm.modelbase.c3.d(oVarA2, new p(this), false);
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        G6();
        com.tencent.mm.plugin.game.commlib.util.i.f(this);
        super.onDestroy();
    }
}
