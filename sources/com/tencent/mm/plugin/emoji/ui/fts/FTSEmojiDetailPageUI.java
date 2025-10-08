package com.tencent.mm.plugin.emoji.ui.fts;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.lifecycle.y;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.EmojiSyncTaskEvent;
import com.tencent.mm.feature.emoji.api.q5;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.m5;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import qt1.s;
import sb0.w2;
import tb0.z0;
import tw4.t4;

/* loaded from: classes10.dex */
public class FTSEmojiDetailPageUI extends MMActivity implements u0 {
    public static final /* synthetic */ int Q = 0;
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public String f92560J;
    public int K;
    public final IListener L = new AnonymousClass6(b0.f50648d);
    public final q5 M = new k(this);
    public final xu0.k N = new m(this);
    public final t4 P = new b(this);

    /* renamed from: e, reason: collision with root package name */
    public ProgressBar f92561e;

    /* renamed from: f, reason: collision with root package name */
    public MMAnimateView f92562f;

    /* renamed from: g, reason: collision with root package name */
    public Button f92563g;

    /* renamed from: h, reason: collision with root package name */
    public Button f92564h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f92565i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f92566m;

    /* renamed from: n, reason: collision with root package name */
    public View f92567n;

    /* renamed from: o, reason: collision with root package name */
    public m5 f92568o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f92569p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f92570q;

    /* renamed from: r, reason: collision with root package name */
    public EmojiInfo f92571r;

    /* renamed from: s, reason: collision with root package name */
    public EmojiInfo f92572s;

    /* renamed from: t, reason: collision with root package name */
    public String f92573t;

    /* renamed from: u, reason: collision with root package name */
    public int f92574u;

    /* renamed from: v, reason: collision with root package name */
    public int f92575v;

    /* renamed from: w, reason: collision with root package name */
    public String f92576w;

    /* renamed from: x, reason: collision with root package name */
    public int f92577x;

    /* renamed from: y, reason: collision with root package name */
    public String f92578y;

    /* renamed from: z, reason: collision with root package name */
    public String f92579z;

    /* renamed from: com.tencent.mm.plugin.emoji.ui.fts.FTSEmojiDetailPageUI$6, reason: invalid class name */
    public class AnonymousClass6 extends IListener<EmojiSyncTaskEvent> {
        public AnonymousClass6(y yVar) {
            super(yVar);
            this.__eventId = 1273581380;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            EmojiSyncTaskEvent emojiSyncTaskEvent = (EmojiSyncTaskEvent) iEvent;
            FTSEmojiDetailPageUI fTSEmojiDetailPageUI = FTSEmojiDetailPageUI.this;
            EmojiInfo emojiInfo = fTSEmojiDetailPageUI.f92571r;
            if (emojiInfo == null || !emojiSyncTaskEvent.f51450g.f213899b.equals(emojiInfo.getMd5())) {
                return false;
            }
            m2.j("MicroMsg.FTS.FTSEmojiDetailPageUI", "emojiDownloadListener callback %s", fTSEmojiDetailPageUI.f92571r.getMd5());
            x3.h(new i(this));
            return false;
        }
    }

    public final void K6(boolean z16) {
        if (z16) {
            setMMTitle(this.f92571r.getName());
        }
        int i16 = this.f92574u;
        if (i16 == 2) {
            vu0.a.b().g(this.A, this.f92566m);
            this.f92565i.setText(this.B);
            if (this.I == 1) {
                this.f92573t = this.f92572s.X0();
            } else {
                this.f92573t = this.f92571r.X0();
            }
        } else if (i16 == 3) {
            vu0.a.b().g(this.G, this.f92566m);
            this.f92565i.setText(this.F);
            if (this.I == 1) {
                this.f92573t = this.f92572s.X0();
            } else {
                this.f92573t = this.f92571r.X0();
            }
        } else if (i16 == 4) {
            this.f92566m.setVisibility(8);
            if (x8.K0(this.D)) {
                this.f92565i.setText(R.string.ida);
            } else {
                this.f92565i.setText(this.D);
            }
        }
        if (w6.k(this.f92573t)) {
            this.f92561e.setVisibility(8);
            this.f92562f.setVisibility(0);
            ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            EmojiInfo emojiInfoX1 = r4.f().c().X1(this.f92571r.getMd5());
            if (emojiInfoX1 == null || (emojiInfoX1.field_reserved4 & 1) != 1) {
                m2.j("MicroMsg.FTS.FTSEmojiDetailPageUI", "file exist: no decrypt", null);
                if (emojiInfoX1 == null || this.I != 1) {
                    this.f92562f.setImageFilePath(this.f92573t);
                } else {
                    this.f92562f.u(((cu1.h) ((gz.g) ((s) n0.c(s.class))).aa()).z(emojiInfoX1), "");
                }
            } else {
                m2.j("MicroMsg.FTS.FTSEmojiDetailPageUI", "file exist: decrypt", null);
                this.f92562f.u(((cu1.h) ((gz.g) ((s) n0.c(s.class))).aa()).z(emojiInfoX1), "");
            }
            ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            EmojiInfo emojiInfoX12 = r4.f().c().X1(this.f92571r.getMd5());
            if (emojiInfoX12 == null) {
                emojiInfoX12 = this.f92571r;
            }
            if (emojiInfoX12.field_catalog == 81) {
                this.f92563g.setEnabled(false);
                this.f92563g.setText(R.string.f45980i8);
            } else {
                this.f92563g.setText(R.string.byd);
                if (w6.k(this.f92573t)) {
                    this.f92563g.setEnabled(true);
                } else {
                    this.f92563g.setEnabled(false);
                }
            }
            this.f92564h.setEnabled(true);
        } else if (z16) {
            if (this.f92574u == 4) {
                r6 r6Var = new r6(getCacheDir(), rj.k.g(this.f92571r.field_encrypturl.getBytes()));
                if (r6Var.m()) {
                    this.f92571r.field_md5 = w6.q(r6Var.t());
                    String strP = EmojiLogic.p(ru1.m.g(), "", this.f92571r.field_md5);
                    if (!w6.k(strP)) {
                        w6.c(r6Var.o(), strP);
                    }
                    this.f92573t = strP;
                    K6(false);
                } else {
                    wu0.f fVar = new wu0.f();
                    fVar.f417281b = true;
                    fVar.f417285f = r6Var.o();
                    fVar.f417304y = new Object[]{r6Var.o()};
                    ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).ga().j(this.f92571r.field_encrypturl, null, fVar.a(), this.N);
                }
            } else {
                this.f92562f.setVisibility(8);
                this.f92561e.setVisibility(0);
                this.f92563g.setText(R.string.byd);
                this.f92564h.setText(R.string.i29);
                this.f92563g.setEnabled(false);
                this.f92564h.setEnabled(false);
                if (this.I == 1) {
                    ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).Ca(this.f92572s);
                } else {
                    ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).Ca(this.f92571r);
                }
            }
        }
        if (this.f92569p) {
            this.f92563g.setVisibility(8);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bc6;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f92563g = (Button) findViewById(R.id.d_n);
        this.f92564h = (Button) findViewById(R.id.ddu);
        this.f92562f = (MMAnimateView) findViewById(R.id.dbj);
        this.f92561e = (ProgressBar) findViewById(R.id.imb);
        this.f92565i = (TextView) findViewById(R.id.ddy);
        this.f92566m = (ImageView) findViewById(R.id.ddx);
        this.f92567n = findViewById(R.id.atj);
        setBackBtn(new d(this));
        this.f92563g.setOnClickListener(new e(this));
        this.f92564h.setOnClickListener(new f(this));
        this.f92567n.setOnClickListener(new g(this));
        addIconOptionMenu(0, R.raw.icons_outlined_more, new h(this));
        this.f92574u = getIntent().getIntExtra("extra_type", 0);
        this.f92575v = getIntent().getIntExtra("extra_scence", 0);
        this.I = getIntent().getIntExtra("extra_gen_sticker", 0);
        EmojiInfo emojiInfo = new EmojiInfo();
        this.f92571r = emojiInfo;
        emojiInfo.field_designerID = getIntent().getStringExtra(d4.COL_ID);
        this.f92571r.field_name = getIntent().getStringExtra("extra_emoji_name");
        this.f92571r.field_aeskey = getIntent().getStringExtra("extra_aeskey");
        this.f92571r.field_encrypturl = getIntent().getStringExtra("extra_encrypt_url");
        this.f92571r.field_thumbUrl = getIntent().getStringExtra("extra_thumb_url");
        this.f92571r.field_md5 = getIntent().getStringExtra("extra_md5");
        this.f92571r.field_groupId = getIntent().getStringExtra("extra_product_id");
        if (x8.K0(this.f92571r.field_aeskey)) {
            EmojiInfo emojiInfo2 = this.f92571r;
            emojiInfo2.field_cdnUrl = emojiInfo2.field_encrypturl;
        }
        this.f92579z = this.f92571r.field_groupId;
        this.B = getIntent().getStringExtra("extra_product_name");
        this.A = getIntent().getStringExtra("productUrl");
        this.C = getIntent().getStringExtra("extra_article_url");
        this.D = getIntent().getStringExtra("extra_article_name");
        this.E = this.f92571r.field_designerID;
        this.F = getIntent().getStringExtra(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        this.G = getIntent().getStringExtra("headurl");
        this.H = getIntent().getStringExtra("biz_user_name");
        this.f92560J = getIntent().getStringExtra("weapp_user_name");
        getIntent().getIntExtra("weapp_version", 0);
        this.K = getIntent().getIntExtra("source_type", 0);
        this.f92576w = getIntent().getStringExtra("searchID");
        this.f92578y = getIntent().getStringExtra("docID");
        this.f92577x = getIntent().getIntExtra("search_type", 0);
        this.f92569p = getIntent().getBooleanExtra("disableAddSticker", false);
        this.f92570q = getIntent().getBooleanExtra("needSavePhotosAlbum", false);
        String stringExtra = getIntent().getStringExtra("activityId");
        if (!x8.K0(stringExtra)) {
            this.f92571r.field_activityid = stringExtra;
        }
        this.L.alive();
        if (this.I == 1) {
            EmojiInfo emojiInfo3 = new EmojiInfo();
            this.f92572s = emojiInfo3;
            emojiInfo3.convertFrom(this.f92571r.convertTo(), false);
            EmojiInfo emojiInfo4 = this.f92572s;
            emojiInfo4.field_designerID = "";
            emojiInfo4.field_groupId = "";
        }
        ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).Ia(this.M);
        z0 z0Var = (z0) n0.c(z0.class);
        int i16 = this.f92575v;
        String str = this.f92576w;
        String str2 = this.f92578y;
        int i17 = this.f92577x;
        ((w2) z0Var).getClass();
        ql3.f fVar = ql3.f.INSTANCE;
        fVar.c(13809, Integer.valueOf(i16), str, str2, 0, Integer.valueOf(i17));
        K6(true);
        m2.j("MicroMsg.FTS.FTSEmojiDetailPageUI", "localPath=%s", this.f92573t);
        z0 z0Var2 = (z0) n0.c(z0.class);
        int i18 = this.f92575v;
        String str3 = this.f92576w;
        String str4 = this.f92578y;
        int i19 = this.f92577x;
        ((w2) z0Var2).getClass();
        fVar.c(13809, Integer.valueOf(i18), str3, str4, 0, Integer.valueOf(i19));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.L.dead();
        ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).Ia(null);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        K6(false);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
    }
}
