package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SetLocalQQMobileEvent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.MMActivity;
import dl.au;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class SeeAccessVerifyInfoUI extends MMActivity implements com.tencent.mm.modelbase.u0 {
    public ImageView A;
    public TextView B;
    public TextView C;
    public TextView D;
    public GridView E;
    public com.tencent.mm.ui.widget.dialog.r3 F;
    public boolean G = false;
    public boolean H = false;
    public boolean I = false;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.storage.e2 f60970e;

    /* renamed from: f, reason: collision with root package name */
    public p8 f60971f;

    /* renamed from: g, reason: collision with root package name */
    public String f60972g;

    /* renamed from: h, reason: collision with root package name */
    public String f60973h;

    /* renamed from: i, reason: collision with root package name */
    public String f60974i;

    /* renamed from: m, reason: collision with root package name */
    public String f60975m;

    /* renamed from: n, reason: collision with root package name */
    public String f60976n;

    /* renamed from: o, reason: collision with root package name */
    public String f60977o;

    /* renamed from: p, reason: collision with root package name */
    public String f60978p;

    /* renamed from: q, reason: collision with root package name */
    public String f60979q;

    /* renamed from: r, reason: collision with root package name */
    public String f60980r;

    /* renamed from: s, reason: collision with root package name */
    public long f60981s;

    /* renamed from: t, reason: collision with root package name */
    public String f60982t;

    /* renamed from: u, reason: collision with root package name */
    public long f60983u;

    /* renamed from: v, reason: collision with root package name */
    public String f60984v;

    /* renamed from: w, reason: collision with root package name */
    public String f60985w;

    /* renamed from: x, reason: collision with root package name */
    public String f60986x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f60987y;

    /* renamed from: z, reason: collision with root package name */
    public TextView f60988z;

    public static void K6(SeeAccessVerifyInfoUI seeAccessVerifyInfoUI, String str, String str2, String str3, boolean z16) {
        com.tencent.mm.storage.v9 v9VarG0;
        seeAccessVerifyInfoUI.getClass();
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2) && (v9VarG0 = ((com.tencent.mm.storage.x9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ra()).G0(str)) != null && !com.tencent.mm.sdk.platformtools.x8.K0(v9VarG0.field_encryptUsername)) {
            str2 = v9VarG0.field_conRemark;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", str);
        intent.putExtra("Contact_RemarkName", str2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeAccessVerifyInfoUI", "mTicket:%s", seeAccessVerifyInfoUI.f60986x);
        intent.putExtra("key_add_contact_verify_ticket", seeAccessVerifyInfoUI.f60986x);
        com.tencent.mm.storage.e2 e2Var = seeAccessVerifyInfoUI.f60970e;
        if (e2Var != null) {
            intent.putExtra("Contact_RoomNickname", e2Var.I0(str));
        }
        intent.putExtra("Contact_Nick", str3);
        intent.putExtra("Contact_RoomMember", true);
        intent.putExtra("room_name", seeAccessVerifyInfoUI.f60984v);
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 16);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (d3VarN != null && ((int) d3VarN.f61774x2) > 0 && d3VarN.u2()) {
            SetLocalQQMobileEvent setLocalQQMobileEvent = new SetLocalQQMobileEvent();
            au auVar = setLocalQQMobileEvent.f52108g;
            auVar.f212339a = intent;
            auVar.f212340b = str;
            setLocalQQMobileEvent.e();
        }
        if (d3VarN != null && d3VarN.o2()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, d3VarN.h1() + ",14");
        }
        if (z16) {
            intent.putExtra("Contact_Scene", 96);
        } else {
            intent.putExtra("Contact_Scene", 14);
        }
        intent.putExtra("Is_RoomOwner", true);
        intent.putExtra("Contact_ChatRoomId", seeAccessVerifyInfoUI.f60984v);
        oq4.l.j(seeAccessVerifyInfoUI, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }

    public q8 L6(View view) {
        q8 q8Var = new q8(this);
        q8Var.f61487a = (ImageView) view.findViewById(R.id.m7e);
        q8Var.f61488b = (TextView) view.findViewById(R.id.m7b);
        q8Var.f61489c = (TextView) view.findViewById(R.id.m7d);
        return q8Var;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cj9;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        com.tencent.mm.storage.i8 i8VarCh;
        this.f60987y = (TextView) findViewById(R.id.hfa);
        this.f60988z = (TextView) findViewById(R.id.hf_);
        this.B = (TextView) findViewById(R.id.m7b);
        this.C = (TextView) findViewById(R.id.m7d);
        this.A = (ImageView) findViewById(R.id.m7e);
        this.D = (TextView) findViewById(R.id.f39089c3);
        GridView gridView = (GridView) findViewById(R.id.afo);
        this.E = gridView;
        gridView.setAdapter((ListAdapter) this.f60971f);
        ImageView imageView = this.A;
        if (imageView != null) {
            imageView.setOnClickListener(new h8(this));
        }
        this.E.setOnTouchListener(new i8(this));
        this.E.postDelayed(new j8(this), 100L);
        if (this.A != null) {
            rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
            ImageView imageView2 = this.A;
            String str = this.f60978p;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str == null) {
                str = "";
            }
            ((com.tencent.mm.feature.avatar.w) zVar).aa(imageView2, str);
        }
        TextView textView = this.B;
        if (textView != null) {
            String str2 = this.f60978p;
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str2, true);
            String strI0 = null;
            SpannableString spannableStringJ = null;
            if (d3VarN == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SeeAccessVerifyInfoUI", "ct == null", null);
            } else {
                if (com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.F0())) {
                    com.tencent.mm.storage.e2 e2Var = this.f60970e;
                    if (e2Var != null) {
                        strI0 = e2Var.I0(str2);
                    }
                } else {
                    strI0 = d3VarN.F0();
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(strI0)) {
                    strI0 = d3VarN.F0();
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(strI0)) {
                    strI0 = d3VarN.k2();
                }
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                if (strI0 == null) {
                    strI0 = "";
                }
                float textSize = textView.getTextSize();
                ((w90.e) xVar).getClass();
                spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(this, strI0, textSize);
            }
            textView.setText(spannableStringJ);
        }
        if (this.C != null) {
            if (com.tencent.mm.storage.d3.h4(this.f60984v) && com.tencent.mm.storage.d3.d4(this.f60978p)) {
                gl.p8 p8Var = new gl.p8();
                p8Var.field_appid = this.f60979q;
                p8Var.field_wordingId = this.f60980r;
                p8Var.field_language = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
                ((wx0.l) ((n60.k) ((o60.b0) bv4.n0.c(o60.b0.class))).da()).x0(p8Var, new String[]{"appid", "wordingId", FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE});
                if (TextUtils.isEmpty(p8Var.field_wording)) {
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f60980r) && !com.tencent.mm.sdk.platformtools.x8.K0(this.f60979q)) {
                        this.I = true;
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(this.f60980r);
                        com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
                        o60.b0 b0Var = (o60.b0) bv4.n0.c(o60.b0.class);
                        String str3 = this.f60979q;
                        String str4 = p8Var.field_language;
                        ((n60.k) b0Var).getClass();
                        s1Var.g(new ox0.z(str3, str4, linkedList, 0));
                    }
                    this.C.setVisibility(4);
                } else {
                    this.C.setVisibility(0);
                    this.C.setText("\uff20" + p8Var.field_wording);
                }
            } else {
                this.C.setVisibility(8);
            }
        }
        TextView textView2 = this.f60987y;
        if (textView2 != null) {
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            String str5 = this.f60977o;
            boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str5 == null) {
                str5 = "";
            }
            ((w90.e) xVar2).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this, str5));
        }
        if (this.f60988z != null && !com.tencent.mm.sdk.platformtools.x8.K0(this.f60985w)) {
            TextView textView3 = this.f60988z;
            x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
            StringBuilder sb6 = new StringBuilder("\"");
            String str6 = this.f60985w;
            sb6.append(str6 != null ? str6 : "");
            sb6.append("\"");
            String string = sb6.toString();
            ((w90.e) xVar3).getClass();
            textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this, string));
        }
        TextView textView4 = this.D;
        if (textView4 != null) {
            textView4.setOnClickListener(new m8(this));
        }
        if (this.D == null || (i8VarCh = sn0.g0.ch(this.f60982t, this.f60981s)) == null || !i8VarCh.K2()) {
            return;
        }
        this.D.setBackgroundResource(R.drawable.f37866jr);
        this.D.setTextColor(getResources().getColor(R.color.f36047t5));
        this.D.setText(getString(R.string.f48107fw3));
        this.D.setEnabled(false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com.tencent.mm.storage.i8 i8VarCh;
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeAccessVerifyInfoUI", "[onCreate]", null);
        setMMTitle(getString(R.string.f45769bx));
        this.f60981s = getIntent().getLongExtra("msgLocalId", 0L);
        this.f60982t = getIntent().getStringExtra("msgTalker");
        this.f60983u = getIntent().getLongExtra("msgSvrId", 0L);
        this.f60977o = getIntent().getStringExtra("invitertitle");
        this.f60978p = getIntent().getStringExtra("inviterusername");
        this.f60979q = getIntent().getStringExtra("inviterappid");
        this.f60980r = getIntent().getStringExtra("inviterdescid");
        this.f60984v = getIntent().getStringExtra("chatroom");
        this.f60985w = getIntent().getStringExtra("invitationreason");
        this.f60986x = getIntent().getStringExtra("ticket");
        this.f60973h = getIntent().getStringExtra(gl.d4.COL_USERNAME);
        this.f60972g = getIntent().getStringExtra("nickname");
        this.f60974i = getIntent().getStringExtra("descid");
        this.f60975m = getIntent().getStringExtra("appid");
        this.f60976n = getIntent().getStringExtra("headimgurl");
        com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
        String str = this.f60984v;
        if (str == null) {
            str = "";
        }
        this.f60970e = f2VarA.g1(str);
        this.f60971f = new p8(this, this);
        String[] strArrSplit = this.f60973h.split(",");
        if (strArrSplit != null && strArrSplit.length > 0) {
            String str2 = strArrSplit[0];
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeAccessVerifyInfoUI", "[%s] has been in chatroom![%s]", str2, this.f60984v);
            if (this.f60970e.J0() != null && this.f60970e.J0().contains(str2) && (i8VarCh = sn0.g0.ch(this.f60982t, this.f60981s)) != null && !i8VarCh.K2()) {
                i8VarCh.t1(i8VarCh.F | 128);
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(this.f60981s, i8VarCh, true);
            }
        }
        initView();
        setBackBtn(new g8(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.n().f345592b.s(453, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeAccessVerifyInfoUI", "[onResume]", null);
        rg0.j1.n().f345592b.a(453, this);
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if ((n1Var instanceof o60.u) && i16 == 0 && i17 == 0) {
            if (this.I && com.tencent.mm.sdk.platformtools.x8.J0(this.C.getText())) {
                this.I = false;
                gl.p8 p8Var = new gl.p8();
                p8Var.field_appid = this.f60979q;
                p8Var.field_wordingId = this.f60980r;
                p8Var.field_language = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
                ((wx0.l) ((n60.k) ((o60.b0) bv4.n0.c(o60.b0.class))).da()).x0(p8Var, new String[]{"appid", "wordingId", FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE});
                if (TextUtils.isEmpty(p8Var.field_wording)) {
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f60980r) && !com.tencent.mm.sdk.platformtools.x8.K0(this.f60979q)) {
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(this.f60980r);
                        com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
                        o60.b0 b0Var = (o60.b0) bv4.n0.c(o60.b0.class);
                        String str2 = this.f60979q;
                        String str3 = p8Var.field_language;
                        ((n60.k) b0Var).getClass();
                        s1Var.g(new ox0.z(str2, str3, linkedList, 0));
                    }
                    this.C.setVisibility(4);
                } else {
                    this.C.setVisibility(0);
                    this.C.setText("\uff20" + p8Var.field_wording);
                }
            }
            if (this.H) {
                this.f60971f.notifyDataSetChanged();
            }
        }
    }
}
