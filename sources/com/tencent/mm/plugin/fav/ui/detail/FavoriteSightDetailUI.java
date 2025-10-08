package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.fa;
import com.tencent.mm.plugin.fav.ui.q5;
import com.tencent.mm.plugin.fav.ui.y5;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMLoadScrollView;
import com.tencent.mm.ui.widget.MMPinProgressBtn;
import com.tencent.mm.vfs.w6;
import java.util.LinkedList;
import vz1.g3;
import vz1.g4;
import vz1.w2;
import vz1.x2;
import vz1.y2;
import wq4.al0;
import wq4.cl0;
import wq4.jl0;
import wq4.kl0;
import wq4.zk0;

/* loaded from: classes13.dex */
public class FavoriteSightDetailUI extends BaseFavDetailReportUI implements g3, ht4.o0 {

    /* renamed from: n, reason: collision with root package name */
    public View f95052n;

    /* renamed from: o, reason: collision with root package name */
    public ImageView f95053o;

    /* renamed from: p, reason: collision with root package name */
    public MMPinProgressBtn f95054p;

    /* renamed from: q, reason: collision with root package name */
    public VideoPlayerTextureView f95055q;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f95056r;

    /* renamed from: s, reason: collision with root package name */
    public vz1.d2 f95057s;

    /* renamed from: t, reason: collision with root package name */
    public zk0 f95058t;

    /* renamed from: u, reason: collision with root package name */
    public long f95059u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f95060v = true;

    /* renamed from: w, reason: collision with root package name */
    public boolean f95061w = false;

    /* renamed from: x, reason: collision with root package name */
    public boolean f95062x = false;

    /* renamed from: y, reason: collision with root package name */
    public boolean f95063y = false;

    /* renamed from: z, reason: collision with root package name */
    public final vz1.l2 f95064z = new vz1.l2();
    public final Runnable A = new i1(this);
    public boolean B = false;

    public static void O6(FavoriteSightDetailUI favoriteSightDetailUI, boolean z16, Context context) {
        kl0 kl0Var;
        zk0 zk0VarG = vz1.o1.G(favoriteSightDetailUI.f95057s);
        if (zk0VarG == null) {
            m2.e("MicroMsg.FavoriteSightDetailUI", "goPlayView, but dataitem is null , exit", null);
            return;
        }
        cl0 cl0Var = zk0VarG.F1;
        vz1.e2 e2Var = favoriteSightDetailUI.f95016h;
        if (cl0Var != null && (!x8.K0(cl0Var.f396531d) || !x8.K0(zk0VarG.F1.f396534g))) {
            m2.j("MicroMsg.FavoriteSightDetailUI", "it is ad sight.use sight play", null);
            Intent intent = new Intent();
            intent.putExtra("key_detail_fav_scene", e2Var.f387307a);
            intent.putExtra("key_detail_fav_sub_scene", e2Var.f387324r);
            intent.putExtra("key_detail_info_id", favoriteSightDetailUI.f95057s.field_localId);
            intent.putExtra("key_detail_data_id", zk0VarG.T);
            intent.putExtra("key_detail_can_delete", false);
            vz1.o1.C0(context, ".ui.detail.FavoriteFileDetailUI", intent, null);
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("key_detail_info_id", favoriteSightDetailUI.f95057s.field_localId);
        intent2.putExtra("key_detail_fav_scene", e2Var.f387307a);
        intent2.putExtra("key_detail_fav_sub_scene", e2Var.f387324r);
        intent2.putExtra("key_detail_fav_path", vz1.o1.x(zk0VarG));
        intent2.putExtra("key_detail_fav_thumb_path", vz1.o1.U(zk0VarG));
        intent2.putExtra("key_detail_fav_video_duration", zk0VarG.f416120y);
        intent2.putExtra("key_detail_statExtStr", zk0VarG.I1);
        intent2.putExtra("key_detail_data_valid", z16);
        intent2.putExtra("key_detail_msg_uuid", zk0VarG.f416086h2);
        if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ia("clicfg_media_gallery_ui_fav", "0").equals("1")) {
            vz1.o1.C0(context, ".ui.detail.FavoriteVideoPlayUI", intent2, null);
            return;
        }
        al0 al0Var = zk0VarG.A1;
        jl0 jl0Var = al0Var.f394876w;
        if (jl0Var == null) {
            jl0Var = al0Var.f394877x;
        }
        if (jl0Var != null && (kl0Var = jl0Var.f402513q) != null) {
            intent2.putExtra("img_gallery_width", kl0Var.f403221f).putExtra("img_gallery_height", jl0Var.f402513q.f403222g).putExtra("img_gallery_left", jl0Var.f402513q.f403219d).putExtra("img_gallery_top", jl0Var.f402513q.f403220e);
        }
        try {
            d05.j0.a(intent2, f25.a.class);
            vz1.o1.C0(context, "com.tencent.mm.ui.media.MediaGalleryContainerUI", intent2, null);
        } catch (ClassNotFoundException unused) {
        }
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI
    public MMLoadScrollView M6() {
        return (MMLoadScrollView) findViewById(R.id.mcm);
    }

    public final void P6() {
        String strX = vz1.o1.x(this.f95058t);
        if (w6.k(strX)) {
            this.f95055q.stop();
            this.f95055q.setMute(true);
            this.f95055q.setVideoPath(strX);
        }
    }

    public final void Q6(boolean z16) {
        if (!this.f95057s.P0()) {
            vz1.d2 d2Var = this.f95057s;
            if (d2Var.field_itemStatus == 8) {
                if (x8.K0(this.f95058t.f416107s)) {
                    this.f95053o.setImageResource(R.raw.shortvideo_play_btn);
                } else {
                    this.f95053o.setImageResource(R.raw.shortvideo_play_btn);
                    if (z16) {
                        tw4.e1.S(getContext(), getString(R.string.brf));
                    }
                }
            } else if (d2Var.S0()) {
                this.f95053o.setImageResource(R.raw.shortvideo_play_btn);
                if (z16) {
                    tw4.e1.S(getContext(), getString(R.string.c_9));
                }
            } else {
                if (this.f95057s.Q0() || this.f95057s.V0()) {
                    this.f95053o.setVisibility(8);
                    this.f95054p.setVisibility(0);
                    vz1.s1 s1VarB8 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().B8(this.f95058t.T);
                    if (s1VarB8 != null) {
                        this.f95054p.setProgress((int) s1VarB8.E0());
                    } else {
                        this.f95054p.setProgress(0);
                    }
                    this.f95056r.setVisibility(0);
                    return;
                }
                m2.s("MicroMsg.FavoriteSightDetailUI", "other status, not done, downloading, uploading, downloadfail, uploadfail", null);
                this.f95053o.setImageResource(R.raw.shortvideo_play_btn);
            }
        } else if (vz1.o1.d0(this.f95058t)) {
            this.f95053o.setVisibility(8);
            this.f95054p.setVisibility(8);
            P6();
            return;
        } else if (x8.K0(this.f95058t.f416107s)) {
            this.f95053o.setImageResource(R.raw.shortvideo_play_btn);
        } else {
            m2.s("MicroMsg.FavoriteSightDetailUI", "? info is done, source file not exist, cdn data url is not null", null);
            this.f95053o.setImageResource(R.raw.shortvideo_play_btn);
        }
        this.f95053o.setVisibility(0);
        this.f95054p.setVisibility(8);
        this.f95056r.setVisibility(0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.acc;
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavSearchReportUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 1 || -1 != i17) {
            super.onActivityResult(i16, i17, intent);
            return;
        }
        String stringExtra = intent == null ? null : intent.getStringExtra("Select_Conv_User");
        String stringExtra2 = intent == null ? null : intent.getStringExtra("custom_send_text");
        k1 k1Var = new k1(this, tw4.e1.P(getContext(), "", getString(R.string.cax), true, false, null));
        AppCompatActivity context = getContext();
        vz1.d2 d2Var = this.f95057s;
        LinkedList linkedList = new LinkedList();
        linkedList.add(d2Var);
        y5 y5Var = new y5();
        y5Var.f95940b = stringExtra;
        y5Var.f95941c = stringExtra2;
        y5Var.f95943e = linkedList;
        q5.h(context, y5Var, k1Var);
        boolean zE4 = d3.E4(stringExtra);
        y2.c(zE4 ? w2.Chatroom : w2.Chat, this.f95057s, x2.Samll, zE4 ? nt0.s1.o(stringExtra) : 0);
        com.tencent.mm.ui.widget.snackbar.j.b(getString(R.string.c9u), null, this, null, null);
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavSearchReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        qo4.l1.f(this);
        super.onCreate(bundle);
        this.f95059u = getIntent().getLongExtra("key_detail_info_id", -1L);
        vz1.d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(this.f95059u);
        this.f95057s = d2VarV;
        if (d2VarV == null) {
            m2.s("MicroMsg.FavoriteSightDetailUI", "id[%d] info is null, return", Long.valueOf(this.f95059u));
            finish();
            return;
        }
        N6(d2VarV);
        y2.a(this.f95057s);
        t1.a(this, this.f95057s);
        this.f95058t = vz1.o1.G(this.f95057s);
        this.f95053o = (ImageView) findViewById(R.id.nhn);
        this.f95054p = (MMPinProgressBtn) findViewById(R.id.f43699p01);
        this.f95052n = findViewById(R.id.f40423by4);
        this.f95055q = (VideoPlayerTextureView) findViewById(R.id.p0x);
        this.f95056r = (ImageView) findViewById(R.id.p0l);
        this.f95052n.setOnClickListener(new y0(this));
        this.f95055q.setVideoCallback(new b1(this));
        setMMTitle(getString(R.string.c_m));
        setBackBtn(new c1(this));
        addIconOptionMenu(0, R.string.jzq, R.raw.icons_outlined_more, new h1(this));
        if (w6.k(vz1.o1.U(this.f95058t))) {
            Bitmap bitmapI = fa.i(this.f95058t, this.f95057s);
            if (bitmapI != null) {
                int width = bitmapI.getWidth();
                int height = bitmapI.getHeight();
                if (!this.B) {
                    this.B = true;
                    int i16 = oj.h(getContext()).x;
                    float dimensionPixelOffset = (getResources().getDimensionPixelOffset(R.dimen.f36582er) * 2) + 0.5f;
                    ViewGroup.LayoutParams layoutParams = this.f95052n.getLayoutParams();
                    if (layoutParams == null) {
                        m2.e("MicroMsg.FavoriteSightDetailUI", "setViewResize, but params is null", null);
                    } else {
                        int i17 = i16 - ((int) dimensionPixelOffset);
                        layoutParams.width = i17;
                        layoutParams.height = (i17 * height) / width;
                        this.f95052n.setLayoutParams(layoutParams);
                    }
                }
                this.f95056r.setImageBitmap(bitmapI);
                this.f95056r.setVisibility(0);
            }
        } else if (!x8.K0(this.f95058t.f416085h)) {
            vz1.o1.r0(this.f95057s, this.f95058t, true);
        }
        Q6(false);
        ((ht4.q0) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta()).add(this);
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().C1(this);
        qo4.l1.c(this);
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        VideoPlayerTextureView videoPlayerTextureView = this.f95055q;
        if (videoPlayerTextureView != null) {
            videoPlayerTextureView.setVideoCallback(null);
            this.f95055q.stop();
            this.f95055q.getClass();
        }
        ((ht4.q0) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta()).remove(this);
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().y0(this);
        super.onDestroy();
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        m2.j("MicroMsg.FavoriteSightDetailUI", "on favitem change, notifyId:%s, curId:%d", str, Long.valueOf(this.f95057s.field_localId));
        vz1.d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(this.f95057s.field_localId);
        if (d2VarV == null) {
            m2.s("MicroMsg.FavoriteSightDetailUI", "error, on notify change, cannot find info", null);
            finish();
            return;
        }
        this.f95057s = d2VarV;
        this.f95058t = vz1.o1.G(d2VarV);
        vz1.s1 s1VarB8 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().B8(this.f95058t.T);
        boolean z16 = false;
        if (s1VarB8 != null && !this.f95063y) {
            if (s1VarB8.field_status == 4 && ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().B8(this.f95058t.T).field_extFlag != 0) {
                vz1.o1.p0(this.f95057s, this.f95058t, true);
                this.f95063y = true;
            }
            m2.j("MicroMsg.FavoriteSightDetailUI", "FavoriteFileDetail download, check retry, return %B", Boolean.valueOf(this.f95063y));
            z16 = this.f95063y;
        }
        if (z16) {
            return;
        }
        Runnable runnable = this.A;
        x3.l(runnable);
        x3.i(runnable, 500L);
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        VideoPlayerTextureView videoPlayerTextureView = this.f95055q;
        if (videoPlayerTextureView != null) {
            videoPlayerTextureView.stop();
        }
        super.onPause();
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        VideoPlayerTextureView videoPlayerTextureView = this.f95055q;
        if (videoPlayerTextureView != null) {
            if (!this.f95060v) {
                P6();
            } else if (!videoPlayerTextureView.isPlaying()) {
                this.f95055q.start();
            }
            this.f95060v = false;
        }
    }

    @Override // vz1.g3
    public void r5(vz1.s1 s1Var) {
        String str;
        if (s1Var == null || (str = s1Var.field_dataId) == null) {
            m2.s("MicroMsg.FavoriteSightDetailUI", "on cdn status changed, item is null", null);
            return;
        }
        m2.j("MicroMsg.FavoriteSightDetailUI", "on cdn status changed, dataID is %s, field id is %s,offset is %d, total is %d,cdn status is %d, cdn type is %d (send or recieve)", this.f95058t.T, str, Integer.valueOf(s1Var.field_offset), Integer.valueOf(s1Var.field_totalLen), Integer.valueOf(s1Var.field_status), Integer.valueOf(s1Var.field_type));
        if (s1Var.field_offset > s1Var.field_totalLen) {
            m2.e("MicroMsg.FavoriteSightDetailUI", "on cdn status changed, cdn offset length > cdn total length, do cdnLengthError()", null);
            if (1 == s1Var.field_type) {
                s1Var.field_status = 2;
            } else {
                s1Var.field_status = 4;
            }
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().U1(s1Var, new String[0]);
            if (s1Var.field_type == 0) {
                vz1.o1.J0(s1Var);
            }
            if (s1Var.field_type == 1) {
                vz1.o1.G0(s1Var);
            }
        }
        if (s1Var.field_dataId.equals(this.f95058t.T)) {
            this.f95054p.post(new j1(this, (int) s1Var.E0()));
        }
    }
}
