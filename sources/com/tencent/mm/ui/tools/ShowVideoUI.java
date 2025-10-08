package com.tencent.mm.ui.tools;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerViewContainer;
import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBarWithAnimation;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.chatting.gallery.ActivityPullDownCloseLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes3.dex */
public class ShowVideoUI extends MMActivity {
    public static final int N = ViewConfiguration.getDoubleTapTimeout();
    public ThumbPlayerViewContainer A;
    public RelativeLayout B;
    public RedesignVideoPlayerSeekBarWithAnimation C;
    public ImageView D;
    public View E;

    /* renamed from: e */
    public Bundle f196971e;

    /* renamed from: f */
    public String f196972f;

    /* renamed from: g */
    public String f196973g;

    /* renamed from: h */
    public int f196974h;

    /* renamed from: m */
    public RelativeLayout f196976m;
    private s35.k mStatusBarHeightCallback;

    /* renamed from: n */
    public ImageView f196977n;

    /* renamed from: o */
    public FavVideoView f196978o;

    /* renamed from: p */
    public String f196979p;

    /* renamed from: x */
    public n3 f196987x;

    /* renamed from: y */
    public com.tencent.mm.storage.i8 f196988y;

    /* renamed from: i */
    public boolean f196975i = true;

    /* renamed from: q */
    public boolean f196980q = false;

    /* renamed from: r */
    public boolean f196981r = false;

    /* renamed from: s */
    public boolean f196982s = false;

    /* renamed from: t */
    public int f196983t = 0;

    /* renamed from: u */
    public int f196984u = 0;

    /* renamed from: v */
    public int f196985v = 0;

    /* renamed from: w */
    public int f196986w = 0;

    /* renamed from: z */
    public ActivityPullDownCloseLayout f196989z = null;
    public final com.tencent.mm.sdk.platformtools.q3 F = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
    public boolean G = true;
    public final Runnable H = new ha(this);
    public boolean I = false;

    /* renamed from: J */
    public final Runnable f196970J = new sa(this);
    public RelativeLayout K = null;
    public int L = 0;
    public boolean M = false;

    public final void K6() {
        Rect rect = new Rect();
        this.A.getCurrentView().getGlobalVisibleRect(rect);
        Rect rect2 = new Rect();
        this.C.getGlobalVisibleRect(rect2);
        boolean zIntersect = rect.intersect(rect2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteVideoPlayUI", "checkSeekBarStyle, video rect = " + rect + " seek bar rect = " + rect2 + " is intersect = " + zIntersect, null);
        if (zIntersect) {
            RedesignVideoPlayerSeekBarWithAnimation redesignVideoPlayerSeekBarWithAnimation = this.C;
            redesignVideoPlayerSeekBarWithAnimation.F(redesignVideoPlayerSeekBarWithAnimation.getLightStyle());
            View view = this.E;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/tools/ShowVideoUI", "checkSeekBarStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/tools/ShowVideoUI", "checkSeekBarStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            return;
        }
        RedesignVideoPlayerSeekBarWithAnimation redesignVideoPlayerSeekBarWithAnimation2 = this.C;
        redesignVideoPlayerSeekBarWithAnimation2.F(redesignVideoPlayerSeekBarWithAnimation2.getDarkStyle());
        View view2 = this.E;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/tools/ShowVideoUI", "checkSeekBarStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/tools/ShowVideoUI", "checkSeekBarStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void L6(Window window, boolean z16, boolean z17) {
        int i16;
        int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
        if (z16) {
            int i17 = systemUiVisibility | 1024 | 256;
            i16 = (z17 ? i17 | 4 : i17 & (-5)) | 4096;
        } else {
            int i18 = systemUiVisibility & (-1025) & (-257);
            i16 = (z17 ? i18 | 4 : i18 & (-5)) & (-4097);
        }
        window.getDecorView().setSystemUiVisibility(i16);
    }

    public final void M6(ImageView imageView) {
        if (!this.f196981r) {
            this.f196978o.setVideoData(this.f196973g);
        }
        if (imageView != null) {
            if (com.tencent.mm.vfs.w6.k(this.f196972f)) {
                imageView.setImageBitmap(com.tencent.mm.sdk.platformtools.j.a(this.f196972f, 1.0f));
            } else {
                imageView.setImageResource(R.drawable.c02);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteVideoPlayUI", "VideoPlay: fullPath is not null,but not exist  thumbPathExist:%s", Boolean.valueOf(com.tencent.mm.vfs.w6.k(this.f196972f)));
    }

    public final void N6() {
        if (this.f196981r) {
            if (!this.A.e()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteVideoPlayUI", "longClickListener onClick isPrepared:false", null);
                return;
            }
        } else if (!this.f196978o.f95897w) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteVideoPlayUI", "longClickListener onClick isPrepared:false", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        final com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) getContext(), !this.f196981r ? 1 : 0, false);
        i1Var.f198461i = new ka(this, arrayList);
        if (this.f196981r) {
            ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
            final com.tencent.mm.pluginsdk.forward.m mVar = new com.tencent.mm.pluginsdk.forward.m();
            i1Var.f198464n = new tw4.o4() { // from class: com.tencent.mm.ui.tools.ShowVideoUI$$h
                @Override // tw4.o4
                public final void onCreateMMMenu(tw4.g4 g4Var) {
                    int i16 = ShowVideoUI.N;
                    ((com.tencent.mm.pluginsdk.forward.m) mVar).aa(this.f197000d.getContext(), g4Var, i1Var);
                }
            };
            i1Var.f198477u = new tw4.t4() { // from class: com.tencent.mm.ui.tools.ShowVideoUI$$i
                @Override // tw4.t4
                public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
                    int i17 = ShowVideoUI.N;
                    final ShowVideoUI showVideoUI = this.f197003d;
                    showVideoUI.getClass();
                    di5.l lVar = new di5.l() { // from class: com.tencent.mm.ui.tools.ShowVideoUI$$c
                        @Override // di5.l
                        public final Object invoke(Object obj) {
                            final String str = (String) obj;
                            final ShowVideoUI showVideoUI2 = showVideoUI;
                            final aw0.t2 t2VarG = aw0.b3.g(showVideoUI2.f196979p);
                            if (t2VarG == null) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavoriteVideoPlayUI", "[recent share]video is null", null);
                            } else {
                                com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(t2VarG.h(), t2VarG.f9977n);
                                String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8VarCh, v55.w.f378991s, t2VarG.d(), false);
                                String strCb2 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8VarCh, v55.w.f378990r, t2VarG.d(), false);
                                if ((com.tencent.mm.sdk.platformtools.x8.K0(strCb) || !com.tencent.mm.vfs.w6.k(strCb)) && (com.tencent.mm.sdk.platformtools.x8.K0(strCb2) || !com.tencent.mm.vfs.w6.k(strCb2))) {
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavoriteVideoPlayUI", "[recent share] doRestransmitMsg fail, compressVideoPath and originVideoPath is null, msgLocalId = " + i8VarCh.getMsgId(), null);
                                } else {
                                    ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
                                    rz4.a aVar = new rz4.a();
                                    final String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(i8VarCh, t2VarG.d(), false);
                                    aVar.o(strLb);
                                    aVar.r(t2VarG.f9976m);
                                    if (com.tencent.mm.vfs.w6.k(strCb2)) {
                                        aVar.s(strCb2);
                                    } else {
                                        aVar.s(strCb);
                                    }
                                    b45.b0 b0Var = (b45.b0) bv4.n0.c(b45.b0.class);
                                    AppCompatActivity context = showVideoUI2.getContext();
                                    ds2.t tVarA = ds2.t.a(new com.tencent.mm.ui.widget.dialog.g() { // from class: com.tencent.mm.ui.tools.ShowVideoUI$$d
                                        @Override // com.tencent.mm.ui.widget.dialog.g
                                        public final void a(boolean z16, String str2, int i18) {
                                            String str3 = str;
                                            String str4 = strLb;
                                            int i19 = ShowVideoUI.N;
                                            ShowVideoUI showVideoUI3 = showVideoUI2;
                                            showVideoUI3.getClass();
                                            if (z16) {
                                                p53.z0 z0VarA = p53.s1.a();
                                                AppCompatActivity context2 = showVideoUI3.getContext();
                                                aw0.t2 t2Var = t2VarG;
                                                ((b45.u5) z0VarA).Na(context2, str3, t2Var.d(), str4, 1, t2Var.f9976m, true, false, "", null);
                                                if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                                                    ((b45.u5) p53.s1.a()).Fa(str3, str2, nt0.b2.A(str3), 0);
                                                }
                                                com.tencent.mm.ui.widget.snackbar.j.b(showVideoUI3.getContext().getString(R.string.fw6), null, showVideoUI3.getContext(), null, null);
                                            }
                                        }
                                    });
                                    tVarA.f215829e.f215830a = 9;
                                    b0Var.aa(context, aVar, str, tVarA);
                                    ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ca(showVideoUI2, showVideoUI2.f196988y, showVideoUI2.L, 2, 4, 1);
                                }
                            }
                            return null;
                        }
                    };
                    ((com.tencent.mm.pluginsdk.forward.m) mVar).Fa((tw4.h4) menuItem, lVar);
                }
            };
            i1Var.f198463m = new la(this, arrayList);
            i1Var.f198475t = new pa(this);
        }
        i1Var.f198469q = new qa(this);
        i1Var.A = new ra(this);
        i1Var.f198455e = new ta(this, arrayList);
        i1Var.u();
        if (this.f196981r) {
            ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).hb();
        }
    }

    public final void O6() {
        this.C.setIsPlay(true);
        K6();
        this.C.setVideoTotalTime(this.f196974h);
        this.C.a(this.A.getCurrentPosition() / 1000);
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.F;
        Runnable runnable = this.H;
        q3Var.removeCallbacks(runnable);
        q3Var.post(runnable);
    }

    public final void P6(boolean z16) {
        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Na(this, this.f196988y, 2, z16 ? 2 : 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add("pic_video_close");
        arrayList.add("pic_video_three_dot");
        arrayList.add("video_speed");
        arrayList.add("video_play_btn");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (z16) {
                ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).ya(this, this.f196988y, 2, str);
            } else {
                ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ba(this, this.f196988y, 2, str);
            }
        }
    }

    public void Q6() {
        int i16;
        if (this.f196981r) {
            finish();
            overridePendingTransition(R.anim.e0, R.anim.e1);
            return;
        }
        int width = this.f196976m.getWidth();
        int height = this.f196976m.getHeight();
        int i17 = this.f196985v;
        if (i17 != 0 && (i16 = this.f196986w) != 0) {
            height = (int) ((width / i17) * i16);
        }
        n3 n3Var = this.f196987x;
        n3Var.f197277f = width;
        n3Var.f197278g = height;
        n3Var.e(this.f196984u, this.f196983t, i17, this.f196986w);
        this.f196987x.d(this.f196978o, this.f196977n, false, new za(this), null);
    }

    public void R6(String str, Context context) {
        ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).ga(getContext(), str, new va(this, str, context));
        if (this.f196981r) {
            ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).cb(3);
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f196981r && motionEvent.getAction() == 2 && motionEvent.getPointerCount() == 2) {
            K6();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        if (this.f196981r) {
            return 4;
        }
        return super.getForceOrientation();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dnf;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        boolean z16 = true;
        if (i16 == 1 && -1 == i17) {
            String stringExtra = intent == null ? null : intent.getStringExtra("Select_Conv_User");
            String stringExtra2 = intent == null ? null : intent.getStringExtra("custom_send_text");
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                return;
            }
            ArrayList arrayListP1 = com.tencent.mm.sdk.platformtools.x8.P1(stringExtra.split(","));
            aw0.t2 t2VarG = !com.tencent.mm.sdk.platformtools.x8.K0(this.f196979p) ? aw0.b3.g(this.f196979p) : null;
            Iterator it = arrayListP1.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                ((b45.u5) p53.s1.a()).Na(getContext(), str, t2VarG == null ? this.f196973g : this.f196979p, this.f196972f, 1, this.f196974h, (this.f196981r || t2VarG != null) ? z16 : false, false, "", null);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
                    ((b45.u5) p53.s1.a()).Fa(str, stringExtra2, nt0.b2.A(str), 0);
                }
                z16 = true;
            }
            com.tencent.mm.ui.widget.snackbar.j.b(getString(R.string.c9u), null, this, null, null);
            return;
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f196988y != null && this.f196981r) {
            ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Pa(this, this.f196988y, 2, 3, 4, new HashMap());
        }
        Q6();
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x01a1  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r21) {
        /*
            Method dump skipped, instructions count: 1416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.ShowVideoUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        setResult(0, getIntent().putExtra("key_activity_browse_time", getActivityBrowseTimeMs()));
        if (this.f196981r) {
            this.A.stop();
        } else {
            this.f196978o.e();
        }
        getWindow().clearFlags(128);
        P6(false);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        getWindow().setFlags(2048, 2048);
        if (this.f196981r) {
            if (this.A.isPlaying()) {
                this.M = true;
            }
            this.A.pause();
        } else {
            if (this.f196978o.d()) {
                this.M = true;
            }
            FavVideoView favVideoView = this.f196978o;
            String str = favVideoView.f95881d;
            com.tencent.mm.sdk.platformtools.m2.j(str, "VideoPlay:   onPause()", null);
            favVideoView.k();
            if (((VideoPlayerTextureView) favVideoView.f95884g).isPlaying()) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "VideoPlay: pausePlay()", null);
                ((VideoPlayerTextureView) favVideoView.f95884g).pause();
            }
            favVideoView.I.d();
            favVideoView.setVideoStateIv(true);
            favVideoView.f95880J.d();
        }
        super.onPause();
        ji1.h0.b();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        getWindow().clearFlags(2048);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteVideoPlayUI", "VideoPlay:  onResume,hadOnStart is %B", Boolean.valueOf(this.f196975i));
        this.f196975i = false;
        super.onResume();
        if (this.M) {
            if (this.f196981r) {
                ThumbPlayerViewContainer thumbPlayerViewContainer = this.A;
                if (thumbPlayerViewContainer != null && thumbPlayerViewContainer.e()) {
                    this.A.start();
                    O6();
                }
            } else {
                this.f196978o.h();
            }
        }
        ji1.h0.a(true, true, true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        if (!this.f196981r) {
            Bundle bundle = this.f196971e;
            if (!this.f196980q) {
                this.f196980q = true;
                this.f196983t = getIntent().getIntExtra("img_gallery_top", 0);
                this.f196984u = getIntent().getIntExtra("img_gallery_left", 0);
                this.f196985v = getIntent().getIntExtra("img_gallery_width", 0);
                int intExtra = getIntent().getIntExtra("img_gallery_height", 0);
                this.f196986w = intExtra;
                this.f196987x.e(this.f196984u, this.f196983t, this.f196985v, intExtra);
                if (bundle == null) {
                    this.f196978o.getViewTreeObserver().addOnPreDrawListener(new xa(this));
                }
            }
        }
        super.onStart();
    }
}
