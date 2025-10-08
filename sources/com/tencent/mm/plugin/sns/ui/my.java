package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMusicObject;
import com.tencent.mm.opensdk.modelmsg.WXMusicVideoObject;
import com.tencent.mm.opensdk.modelmsg.WXMusicVipInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.ting.widget.MusicView;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.ui.MMActivity;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.i24;
import wq4.rh4;
import wq4.th4;

/* loaded from: classes4.dex */
public class my extends n1 {

    /* renamed from: g, reason: collision with root package name */
    public WXMediaMessage f159970g;

    /* renamed from: h, reason: collision with root package name */
    public View f159971h;

    /* renamed from: i, reason: collision with root package name */
    public th4 f159972i;

    /* renamed from: j, reason: collision with root package name */
    public MusicView f159973j;

    /* renamed from: k, reason: collision with root package name */
    public ImageView f159974k;

    /* renamed from: l, reason: collision with root package name */
    public tv0.r f159975l;

    /* renamed from: m, reason: collision with root package name */
    public String f159976m;

    /* renamed from: n, reason: collision with root package name */
    public String f159977n;

    /* renamed from: o, reason: collision with root package name */
    public String f159978o;

    /* renamed from: p, reason: collision with root package name */
    public int f159979p;

    /* renamed from: q, reason: collision with root package name */
    public String f159980q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f159981r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f159982s;

    /* renamed from: t, reason: collision with root package name */
    public tv0.w f159983t;

    /* renamed from: u, reason: collision with root package name */
    public int f159984u;

    /* renamed from: v, reason: collision with root package name */
    public int f159985v;

    /* renamed from: w, reason: collision with root package name */
    public String f159986w;

    /* renamed from: x, reason: collision with root package name */
    public int f159987x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f159988y;

    public my(MMActivity mMActivity) {
        super(mMActivity);
        this.f159970g = null;
        this.f159978o = "";
        this.f159979p = 0;
        this.f159980q = "";
        this.f159981r = false;
        this.f159982s = false;
        this.f159983t = null;
        this.f159985v = 1;
        this.f159986w = "";
        this.f159987x = -1;
        this.f159988y = false;
    }

    public static void o(my myVar, String str) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        myVar.getClass();
        SnsMethodCalculate.markStartTimeMs("updateThumbData", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        byte[] bArrO = com.tencent.mm.vfs.w6.O(str, 0, -1);
        if (bArrO != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingMusicWidget", "updateThumbData replace msg.thumbData, size: %s", Integer.valueOf(bArrO.length));
            myVar.f159970g.thumbData = bArrO;
        }
        SnsMethodCalculate.markEndTimeMs("updateThumbData", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public View b() throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        View viewInflate = com.tencent.mm.ui.ad.b(this.f159994d).inflate(R.layout.csk, (ViewGroup) null);
        this.f159971h = viewInflate;
        MusicView musicView = (MusicView) viewInflate.findViewById(R.id.qap);
        this.f159973j = musicView;
        this.f159974k = musicView.getMusicCover();
        q();
        SnsMethodCalculate.markStartTimeMs("updateMusicCover", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        byte[] bArr = this.f159970g.thumbData;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f159976m)) {
            ((s74.m0) ((qa0.t) bv4.n0.c(qa0.t.class))).Ia(this.f159976m, this.f159974k, new jy(this));
            ((s74.m0) ((qa0.t) bv4.n0.c(qa0.t.class))).fa(this.f159976m, new ky(this));
        } else if (this.f159970g.thumbData != null) {
            this.f159972i.f410761h = new com.tencent.mm.protobuf.g(this.f159970g.thumbData);
            q();
        }
        SnsMethodCalculate.markEndTimeMs("updateMusicCover", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        View view = this.f159971h;
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        return view;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean c(int i16, int i17, nn5.i iVar, String str, List list, i24 i24Var, LinkedList linkedList, int i18, boolean z16, List list2, PInt pInt, String str2, int i19, int i26) throws NoSuchAlgorithmException {
        String str3;
        String str4;
        my myVar;
        SnsMethodCalculate.markStartTimeMs("commit", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        if (this.f159970g.thumbData != null) {
            p(i16, iVar, str, list, i24Var, linkedList, i18, z16, list2, pInt, i19, i26);
            com.tencent.mm.plugin.sns.model.l4.Vc().d();
            str4 = "com.tencent.mm.plugin.sns.ui.TingMusicWidget";
            myVar = this;
            str3 = "commit";
        } else {
            str3 = "commit";
            str4 = "com.tencent.mm.plugin.sns.ui.TingMusicWidget";
            ((s74.m0) ((qa0.t) bv4.n0.c(qa0.t.class))).fa(this.f159976m, new ly(this, i16, iVar, str, list, i24Var, linkedList, i18, z16, list2, pInt, i19, i26));
            myVar = this;
        }
        myVar.f159994d.finish();
        SnsMethodCalculate.markEndTimeMs(str3, str4);
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        super.e();
        this.f159988y = true;
        SnsMethodCalculate.markEndTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean f() {
        SnsMethodCalculate.markStartTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        SnsMethodCalculate.markEndTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public void g(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        SnsMethodCalculate.markEndTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public void i(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        super.i(bundle);
        MMActivity mMActivity = this.f159994d;
        this.f159970g = new SendMessageToWX.Req(mMActivity.getIntent().getBundleExtra("Ksnsupload_timeline")).message;
        SnsMethodCalculate.markStartTimeMs("initMusicViewData", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        if (this.f159972i == null) {
            ((ta0.w) ((qa0.q) bv4.n0.c(qa0.q.class))).getClass();
            this.f159972i = new th4();
        }
        th4 th4Var = this.f159972i;
        WXMediaMessage wXMediaMessage = this.f159970g;
        th4Var.f410757d = wXMediaMessage.title;
        th4Var.f410758e = wXMediaMessage.description;
        th4Var.f410761h = null;
        th4Var.f410760g = "";
        th4Var.f410759f = "";
        th4Var.f410763m = false;
        SnsMethodCalculate.markEndTimeMs("initMusicViewData", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        String stringExtra = mMActivity.getIntent().getStringExtra("Ksnsupload_music_share_object_xml");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            Map mapC = com.tencent.mm.sdk.platformtools.da.c("<msg>" + stringExtra + "</msg>", "msg", null);
            if (mapC != null) {
                tv0.r rVar = new tv0.r();
                this.f159975l = rVar;
                rVar.f367134a = pp2.gb.b(".msg", mapC);
            }
        }
        if (this.f159975l == null) {
            this.f159975l = new tv0.r();
        }
        if (this.f159970g.getType() == 76) {
            this.f159976m = mMActivity.getIntent().getStringExtra("music_mv_cover_url");
            WXMusicVideoObject wXMusicVideoObject = (WXMusicVideoObject) this.f159970g.mediaObject;
            if (wXMusicVideoObject != null) {
                this.f159977n = wXMusicVideoObject.songLyric;
                this.f159975l.f367134a.set(4, wXMusicVideoObject.singerName);
                this.f159975l.f367134a.set(5, wXMusicVideoObject.albumName);
                this.f159975l.f367134a.set(7, wXMusicVideoObject.musicGenre);
                this.f159975l.f367134a.set(8, Long.valueOf(wXMusicVideoObject.issueDate));
                this.f159975l.f367134a.set(9, wXMusicVideoObject.identification);
                this.f159975l.f367134a.set(10, Integer.valueOf(wXMusicVideoObject.duration));
                this.f159975l.f367134a.set(6, this.f159970g.messageExt);
                this.f159975l.f367134a.set(12, wXMusicVideoObject.musicOperationUrl);
                rh4 rh4Var = this.f159975l.f367134a;
                WXMusicVipInfo wXMusicVipInfo = wXMusicVideoObject.musicVipInfo;
                rh4Var.set(11, wXMusicVipInfo != null ? iv0.m.e(wXMusicVipInfo.musicId) : "");
            }
        } else if (this.f159970g.getType() == 3) {
            WXMediaMessage wXMediaMessage2 = this.f159970g;
            WXMusicObject wXMusicObject = (WXMusicObject) wXMediaMessage2.mediaObject;
            if (wXMusicObject != null) {
                this.f159977n = wXMusicObject.songLyric;
                this.f159976m = wXMusicObject.songAlbumUrl;
                this.f159975l.f367134a.set(6, wXMediaMessage2.messageExt);
            }
        }
        rh4 rh4Var2 = this.f159975l.f367134a;
        if (rh4Var2 != null) {
            this.f159972i.f410766p = x74.l.g(rh4Var2.getInteger(18));
        }
        this.f159983t = tv0.w.f(mMActivity.getIntent());
        String stringExtra2 = mMActivity.getIntent().getStringExtra("Ksnsupload_appid");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f159978o = stringExtra2;
        String stringExtra3 = mMActivity.getIntent().getStringExtra("Ksnsupload_appname");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.f159980q = stringExtra3;
        this.f159981r = mMActivity.getIntent().getBooleanExtra("KThrid_app", false);
        this.f159979p = mMActivity.getIntent().getIntExtra("Ksnsupload_isHidden", 0);
        this.f159982s = mMActivity.getIntent().getBooleanExtra("KSnsAction", false);
        this.f159984u = mMActivity.getIntent().getIntExtra("Ksnsupload_source", 0);
        if (mMActivity.getIntent().getBooleanExtra("SendAppMessageWrapper_TokenValid", true)) {
            this.f159985v = 1;
        } else {
            this.f159985v = 0;
        }
        String stringExtra4 = mMActivity.getIntent().getStringExtra("SendAppMessageWrapper_PkgName");
        this.f159986w = stringExtra4 != null ? stringExtra4 : "";
        int intExtra = mMActivity.getIntent().getIntExtra("Ksnsupload_type", -1);
        this.f159987x = intExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingMusicWidget", "TingMusicWidget.onCreate snsUploadType: %s, appId: %s, albumCoverUrl: %s", Integer.valueOf(intExtra), this.f159978o, this.f159976m);
        SnsMethodCalculate.markEndTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        SnsMethodCalculate.markEndTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0227  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean p(int r24, nn5.i r25, java.lang.String r26, java.util.List r27, wq4.i24 r28, java.util.LinkedList r29, int r30, boolean r31, java.util.List r32, com.tencent.mm.pointers.PInt r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 833
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.my.p(int, nn5.i, java.lang.String, java.util.List, wq4.i24, java.util.LinkedList, int, boolean, java.util.List, com.tencent.mm.pointers.PInt, int, int):boolean");
    }

    public final void q() {
        SnsMethodCalculate.markStartTimeMs("updateMusicView", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        this.f159973j.c(this.f159972i);
        SnsMethodCalculate.markEndTimeMs("updateMusicView", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
    }
}
