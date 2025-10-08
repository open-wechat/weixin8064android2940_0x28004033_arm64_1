package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import b45.u5;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.q5;
import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.n3;
import com.tencent.mm.ui.widget.TouchMediaPreviewLayout;
import com.tencent.mm.vfs.w6;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import y45.e3;
import y45.f3;
import y45.h3;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes3.dex */
public class FavoriteVideoPlayUI extends MMActivity {
    public static final /* synthetic */ int I = 0;
    public String D;
    public long E;
    public String F;
    public String G;

    /* renamed from: e, reason: collision with root package name */
    public Bundle f95071e;

    /* renamed from: f, reason: collision with root package name */
    public String f95072f;

    /* renamed from: g, reason: collision with root package name */
    public String f95073g;

    /* renamed from: h, reason: collision with root package name */
    public int f95074h;

    /* renamed from: i, reason: collision with root package name */
    public String f95075i;

    /* renamed from: n, reason: collision with root package name */
    public RelativeLayout f95077n;

    /* renamed from: o, reason: collision with root package name */
    public ImageView f95078o;

    /* renamed from: p, reason: collision with root package name */
    public FavVideoView f95079p;

    /* renamed from: q, reason: collision with root package name */
    public LinearLayout f95080q;

    /* renamed from: x, reason: collision with root package name */
    public n3 f95087x;

    /* renamed from: y, reason: collision with root package name */
    public int f95088y;

    /* renamed from: m, reason: collision with root package name */
    public boolean f95076m = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f95081r = false;

    /* renamed from: s, reason: collision with root package name */
    public int f95082s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f95083t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f95084u = 0;

    /* renamed from: v, reason: collision with root package name */
    public int f95085v = 0;

    /* renamed from: w, reason: collision with root package name */
    public boolean f95086w = true;

    /* renamed from: z, reason: collision with root package name */
    public boolean f95089z = true;
    public boolean A = false;
    public String B = "";
    public boolean C = true;
    public boolean H = false;

    public final void K6(ImageView imageView) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        i8 i8VarCh;
        rn0.q qVarU;
        if (this.C) {
            this.f95079p.j(this.f95073g, this.A, this.B);
            if (imageView != null) {
                if (w6.k(this.f95072f)) {
                    imageView.setImageBitmap(com.tencent.mm.sdk.platformtools.j.a(this.f95072f, 1.0f));
                } else {
                    imageView.setImageResource(R.drawable.f37980c02);
                }
            }
        } else {
            String stringExtra = getIntent().getStringExtra("record_xml");
            if (x8.K0(stringExtra) && (i8VarCh = sn0.g0.ch(this.G, this.E)) != null && (qVarU = rn0.q.u(i8VarCh.X1())) != null) {
                stringExtra = qVarU.f347428g0;
            }
            mh3.v vVar = (mh3.v) bv4.n0.c(mh3.v.class);
            String str = this.G;
            long j16 = this.E;
            String str2 = this.D;
            ((oh3.x1) vVar).getClass();
            oh3.g2.O(oh3.g2.n(stringExtra, str2), str, j16, true);
            this.f95079p.j(this.f95073g, true, this.D);
            this.f95079p.setThumbView(this.f95072f);
        }
        m2.j("MicroMsg.FavoriteVideoPlayUI", "VideoPlay: fullPath is not null,but not exist videoView.setVideoData(null) isDataExist:%s thumbPathExist:%s", Boolean.valueOf(this.C), Boolean.valueOf(w6.k(this.f95072f)));
    }

    public void L6() {
        int i16;
        this.f95080q.setVisibility(8);
        int width = this.f95077n.getWidth();
        int height = this.f95077n.getHeight();
        int i17 = this.f95084u;
        if (i17 != 0 && (i16 = this.f95085v) != 0) {
            height = (int) ((width / i17) * i16);
        }
        n3 n3Var = this.f95087x;
        n3Var.f197277f = width;
        n3Var.f197278g = height;
        n3Var.e(this.f95083t, this.f95082s, i17, this.f95085v);
        this.f95087x.d(this.f95079p, this.f95078o, false, new v1(this), null);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ac7;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 1 || -1 != i17) {
            super.onActivityResult(i16, i17, intent);
            return;
        }
        String stringExtra = intent == null ? null : intent.getStringExtra("Select_Conv_User");
        String stringExtra2 = intent == null ? null : intent.getStringExtra("custom_send_text");
        d2 d2Var = new d2(this, tw4.e1.P(getContext(), "", getString(R.string.cax), true, false, null));
        if (x8.K0(stringExtra)) {
            return;
        }
        Iterator it = x8.P1(stringExtra.split(",")).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            q5.j(getContext(), str, this.f95073g, this.f95072f, this.f95074h, this.f95075i, d2Var, this.F);
            if (!x8.K0(stringExtra2)) {
                ((u5) p53.s1.a()).Fa(str, stringExtra2, nt0.b2.A(str), 0);
            }
        }
        com.tencent.mm.ui.widget.snackbar.j.b(getString(R.string.c9u), null, this, null, null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        L6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapB;
        super.onCreate(bundle);
        hideTitleView();
        if (eo.h.c(19)) {
            getWindow().setFlags(201327616, 201327616);
        } else {
            getWindow().setFlags(1024, 1024);
        }
        this.f95071e = bundle;
        getWindow().addFlags(128);
        this.f95086w = getIntent().getBooleanExtra("key_detail_data_valid", true);
        this.f95073g = getIntent().getStringExtra("key_detail_fav_path");
        this.f95072f = getIntent().getStringExtra("key_detail_fav_thumb_path");
        this.f95074h = getIntent().getIntExtra("key_detail_fav_video_duration", 0);
        this.f95075i = getIntent().getStringExtra("key_detail_statExtStr");
        this.f95088y = getIntent().getIntExtra("key_detail_fav_video_scene_from", 0);
        this.f95089z = getIntent().getBooleanExtra("show_share", true);
        this.A = getIntent().getBooleanExtra("key_detail_fav_video_show_download_status", false);
        this.B = getIntent().getStringExtra("key_detail_data_id");
        this.C = getIntent().getBooleanExtra("key_detail_is_data_exist", true);
        this.D = getIntent().getStringExtra("record_data_id");
        this.E = getIntent().getLongExtra("message_id", -1L);
        this.F = getIntent().getStringExtra("key_detail_msg_uuid");
        this.G = getIntent().getStringExtra("message_talker");
        if (!w6.k(this.f95072f) && (bitmapB = com.tencent.mm.plugin.fav.ui.o1.b(this.f95073g)) != null) {
            try {
                m2.j("MicroMsg.FavoriteVideoPlayUI", "VideoPlay: create thumbpath bitmap, saveBitmapToImage ", null);
                com.tencent.mm.sdk.platformtools.x.z0(bitmapB, 60, Bitmap.CompressFormat.JPEG, this.f95072f, true);
            } catch (Exception e16) {
                m2.n("MicroMsg.FavoriteVideoPlayUI", e16, "", new Object[0]);
            }
        }
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(this.f95086w);
        objArr[1] = x8.K0(this.f95072f) ? "" : this.f95072f;
        objArr[2] = x8.K0(this.f95073g) ? "" : this.f95073g;
        m2.j("MicroMsg.FavoriteVideoPlayUI", "VideoPlay: init data, isVideoValid: %B. thumbPath: %s, fullPath: %s", objArr);
        this.f95077n = (RelativeLayout) findViewById(R.id.p0w);
        this.f95079p = (FavVideoView) findViewById(R.id.p0x);
        ImageView imageView = (ImageView) findViewById(R.id.p0l);
        this.f95078o = (ImageView) findViewById(R.id.ght);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.du_);
        this.f95080q = linearLayout;
        if (!this.f95086w && linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        AppCompatActivity context = getContext();
        View contentView = getContentView();
        View touchView = this.f95079p.getRoot();
        w1 w1Var = new w1(this);
        h3 h3Var = new h3() { // from class: com.tencent.mm.plugin.fav.ui.detail.FavoriteVideoPlayUI$$a
            @Override // y45.h3
            public final Rect a() {
                int i16 = FavoriteVideoPlayUI.I;
                FavoriteVideoPlayUI favoriteVideoPlayUI = this.f95090a;
                favoriteVideoPlayUI.getClass();
                Rect rect = new Rect();
                favoriteVideoPlayUI.f95079p.getVideoView().getGlobalVisibleRect(rect);
                return rect;
            }
        };
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(contentView, "contentView");
        kotlin.jvm.internal.o.g(touchView, "touchView");
        TouchMediaPreviewLayout touchMediaPreviewLayout = new TouchMediaPreviewLayout(context);
        touchMediaPreviewLayout.c(contentView, true);
        touchMediaPreviewLayout.setDoubleTapListener(new e3(touchMediaPreviewLayout, touchView, h3Var, null));
        touchMediaPreviewLayout.setScaleListener(new f3(touchView, h3Var, touchMediaPreviewLayout, null));
        touchMediaPreviewLayout.setLongPressListener(w1Var);
        if (x8.K0(this.f95073g) || !w6.k(this.f95073g)) {
            K6(imageView);
        } else {
            this.f95079p.setVideoData(this.f95073g);
            m2.j("MicroMsg.FavoriteVideoPlayUI", "VideoPlay:  videoView.setVideoData(fullPath)", null);
        }
        this.f95087x = new n3(null);
        this.f95079p.setCallback(new x1(this));
        this.f95079p.setOnClickListener(new y1(this));
        this.f95079p.setVideoScaleType(com.tencent.mm.pluginsdk.ui.k1.CONTAIN);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        setResult(0, getIntent().putExtra("key_activity_browse_time", getActivityBrowseTimeMs()));
        this.f95079p.e();
        getWindow().clearFlags(128);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        getWindow().setFlags(2048, 2048);
        if (this.f95079p.d()) {
            this.H = true;
        }
        FavVideoView favVideoView = this.f95079p;
        String str = favVideoView.f95881d;
        m2.j(str, "VideoPlay:   onPause()", null);
        favVideoView.k();
        if (((VideoPlayerTextureView) favVideoView.f95884g).isPlaying()) {
            m2.j(str, "VideoPlay: pausePlay()", null);
            ((VideoPlayerTextureView) favVideoView.f95884g).pause();
        }
        favVideoView.I.d();
        favVideoView.setVideoStateIv(true);
        favVideoView.f95880J.d();
        super.onPause();
        ji1.h0.b();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        getWindow().clearFlags(2048);
        m2.j("MicroMsg.FavoriteVideoPlayUI", "VideoPlay:  onResume,hadOnStart is %B", Boolean.valueOf(this.f95076m));
        this.f95076m = false;
        super.onResume();
        if (this.H) {
            this.f95079p.h();
        }
        ji1.h0.a(true, true, true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        Bundle bundle = this.f95071e;
        if (!this.f95081r) {
            this.f95081r = true;
            this.f95082s = getIntent().getIntExtra("img_gallery_top", 0);
            this.f95083t = getIntent().getIntExtra("img_gallery_left", 0);
            this.f95084u = getIntent().getIntExtra("img_gallery_width", 0);
            int intExtra = getIntent().getIntExtra("img_gallery_height", 0);
            this.f95085v = intExtra;
            this.f95087x.e(this.f95083t, this.f95082s, this.f95084u, intExtra);
            if (bundle == null) {
                this.f95079p.getViewTreeObserver().addOnPreDrawListener(new f2(this));
            }
        }
        super.onStart();
    }
}
