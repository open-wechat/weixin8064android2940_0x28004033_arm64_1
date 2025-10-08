package com.tencent.mm.plugin.subapp.ui.gallery;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.PointF;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.y;
import aw0.u2;
import b32.a1;
import b45.d0;
import b45.u5;
import bv4.n0;
import com.davemorrissey.labs.subscaleview.decoder.ImageDecodeResult;
import com.eclipsesource.mmv8.snapshot.Utils;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CancelDealQBarStrEvent;
import com.tencent.mm.autogen.events.CloseImagePreviewEvent;
import com.tencent.mm.autogen.events.DealQBarStrEvent;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.NotifyDealQBarStrResultEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.autogen.events.ReleaseDealQBarStrEvent;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.autogen.mmdata.rpt.ChatImageWebSearchActionStruct;
import com.tencent.mm.autogen.mmdata.rpt.FTSSeachSimilarImgActionReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderCommentResourceLoadingStruct;
import com.tencent.mm.autogen.mmdata.rpt.GalleryTranslateReportStruct;
import com.tencent.mm.media.model.AppBrandMediaSource;
import com.tencent.mm.network.h2;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.plugin.scanner.MultiCodeMaskView;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.plugin.scanner.c0;
import com.tencent.mm.plugin.scanner.e0;
import com.tencent.mm.plugin.scanner.j1;
import com.tencent.mm.plugin.sns.model.h8;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.x7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI;
import com.tencent.mm.plugin.websearch.api.circlesearch.CircleSearchInfo;
import com.tencent.mm.pluginsdk.model.x1;
import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBar;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.pluginsdk.ui.tools.i6;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.MMNativeJpeg;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.ba;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMPageControlView;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.base.WxImageView;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.tools.MMGestureGallery;
import com.tencent.mm.ui.tools.PressAlphaImageView;
import com.tencent.mm.ui.tools.i3;
import com.tencent.mm.ui.tools.i4;
import com.tencent.mm.ui.tools.j4;
import com.tencent.mm.ui.tools.m4;
import com.tencent.mm.ui.tools.n3;
import com.tencent.mm.ui.widget.bottomsheet.ViewTitleWithAnimation;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.dialog.y0;
import com.tencent.mm.ui.widget.loading.MMProgressLoading;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import cw3.q0;
import dl.d4;
import dl.dq;
import dl.jx;
import dl.kl;
import dl.q1;
import dl.s3;
import ds2.r;
import ds2.t;
import es2.p;
import j70.o;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import lq1.v;
import mh4.e3;
import n70.a0;
import n70.b0;
import nt0.a7;
import nt0.b2;
import nt0.b7;
import nt0.d7;
import nt0.k2;
import nt0.n8;
import nt0.z6;
import oh5.n;
import oq4.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p53.s1;
import p53.z0;
import pp2.d5;
import pp2.f5;
import pw3.u0;
import q10.q;
import qo4.w1;
import qt1.s;
import rd5.t0;
import rj.k;
import rj1.f0;
import sj1.u;
import tb0.o0;
import tb0.p0;
import tw4.c1;
import tw4.e1;
import tw4.g4;
import tw4.h4;
import tw4.o4;
import tw4.t4;
import tw4.u7;
import tw4.v5;
import v80.d2;
import v80.q2;
import vj.w6;
import vk4.h0;
import vr.v1;
import w71.m;
import w80.e2;
import w80.g2;
import w80.i2;
import w80.n2;
import w80.p2;
import wq4.tk3;
import wq4.yb4;
import yt.w2;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes13.dex */
public class GestureGalleryUI extends MMActivity implements b7, a7, io3.g, i, h {

    /* renamed from: y2 */
    public static final /* synthetic */ int f162279y2 = 0;
    public volatile String B;
    public int C;
    public GestureDetector D1;

    /* renamed from: J */
    public Bundle f162280J;
    public n3 L;
    public View M;
    public ImageView S;
    public TextView U;
    public Set U1;
    public MMPageControlView V;
    public Set V1;
    public g2 W;
    public Map W1;
    public ArrayList X1;
    public j Y;
    public h0 Z;

    /* renamed from: a2 */
    public final IListener f162281a2;

    /* renamed from: b2 */
    public List f162282b2;

    /* renamed from: c2 */
    public List f162283c2;

    /* renamed from: d2 */
    public final List f162284d2;

    /* renamed from: e */
    public ImageAdapter f162285e;

    /* renamed from: e2 */
    public final List f162286e2;

    /* renamed from: f */
    public MMGestureGallery f162287f;

    /* renamed from: f2 */
    public int f162288f2;

    /* renamed from: g */
    public int f162289g;

    /* renamed from: g2 */
    public boolean f162290g2;

    /* renamed from: h */
    public String f162291h;

    /* renamed from: h2 */
    public int f162292h2;

    /* renamed from: i */
    public d7 f162293i;

    /* renamed from: i2 */
    public int f162294i2;

    /* renamed from: j2 */
    public String f162295j2;

    /* renamed from: k2 */
    public String f162296k2;

    /* renamed from: l2 */
    public boolean f162298l2;

    /* renamed from: m2 */
    public boolean f162300m2;

    /* renamed from: n2 */
    public float f162302n2;

    /* renamed from: o2 */
    public int f162304o2;

    /* renamed from: p1 */
    public RelativeLayout f162307p1;

    /* renamed from: p2 */
    public int f162308p2;

    /* renamed from: q1 */
    public RelativeLayout f162310q1;

    /* renamed from: q2 */
    public boolean f162311q2;

    /* renamed from: r1 */
    public RelativeLayout f162313r1;

    /* renamed from: r2 */
    public final AdapterView.OnItemSelectedListener f162314r2;

    /* renamed from: s1 */
    public RedesignVideoPlayerSeekBar f162316s1;

    /* renamed from: s2 */
    public int f162317s2;

    /* renamed from: t2 */
    public final IListener f162320t2;

    /* renamed from: u2 */
    public final IListener f162323u2;

    /* renamed from: v */
    public int f162324v;

    /* renamed from: v2 */
    public View f162326v2;

    /* renamed from: w */
    public long f162327w;

    /* renamed from: w2 */
    public PlayProgressTask f162329w2;

    /* renamed from: x */
    public i1 f162330x;

    /* renamed from: x2 */
    public ym3.d f162333x2;

    /* renamed from: y */
    public volatile boolean f162334y;

    /* renamed from: y0 */
    public ImageAdapter.ViewHolder f162335y0;

    /* renamed from: z1 */
    public MultiCodeMaskView f162338z1;

    /* renamed from: m */
    public boolean f162299m = false;

    /* renamed from: n */
    public int f162301n = 0;

    /* renamed from: o */
    public boolean f162303o = false;

    /* renamed from: p */
    public String f162305p = "";

    /* renamed from: q */
    public String f162309q = null;

    /* renamed from: r */
    public boolean f162312r = false;

    /* renamed from: s */
    public boolean f162315s = false;

    /* renamed from: t */
    public boolean f162318t = true;

    /* renamed from: u */
    public JSONArray f162321u = null;

    /* renamed from: z */
    public ArrayList f162337z = new ArrayList();
    public ImageQBarDataBean A = null;
    public final Set D = new HashSet();
    public final Set E = new HashSet();
    public final ConcurrentHashMap F = new ConcurrentHashMap();
    public final ConcurrentHashMap G = new ConcurrentHashMap();
    public final Set H = new HashSet();
    public boolean I = false;
    public boolean K = false;
    public int N = 0;
    public int P = 0;
    public int Q = 0;
    public int R = 0;
    public final q3 T = new q3();
    public final boolean X = j1.f149416c;

    /* renamed from: p0 */
    public String f162306p0 = "";

    /* renamed from: x0 */
    public boolean f162331x0 = false;

    /* renamed from: l1 */
    public boolean f162297l1 = false;

    /* renamed from: t1 */
    public long f162319t1 = 0;

    /* renamed from: u1 */
    public long f162322u1 = 0;

    /* renamed from: v1 */
    public PlayerState f162325v1 = PlayerState.Idle;

    /* renamed from: w1 */
    public boolean f162328w1 = false;

    /* renamed from: x1 */
    public boolean f162332x1 = false;

    /* renamed from: y1 */
    public boolean f162336y1 = false;
    public Long A1 = 0L;
    public Long B1 = 0L;
    public Long C1 = 0L;
    public int E1 = 1;
    public boolean F1 = true;
    public boolean G1 = true;
    public int H1 = 0;
    public long I1 = 0;
    public long J1 = 0;
    public long K1 = 0;
    public String L1 = null;
    public String M1 = null;
    public String N1 = null;
    public String O1 = null;
    public int P1 = 0;
    public boolean Q1 = false;
    public boolean R1 = false;
    public w1 S1 = null;
    public bu0.h0 T1 = null;
    public Runnable Y1 = new GestureGalleryUI$$a();
    public boolean Z1 = false;

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$1 */
    /* loaded from: classes3.dex */
    class AnonymousClass1 extends GestureDetector.SimpleOnGestureListener {
        public AnonymousClass1() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
        public boolean onContextClick(MotionEvent motionEvent) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(motionEvent);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
            boolean zOnContextClick = super.onContextClick(motionEvent);
            ie0.a.i(zOnContextClick, this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
            return zOnContextClick;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(motionEvent);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
            boolean zOnDoubleTap = super.onDoubleTap(motionEvent);
            ie0.a.i(zOnDoubleTap, this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
            return zOnDoubleTap;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(motionEvent);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$1", "android/view/GestureDetector$SimpleOnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
            super.onLongPress(motionEvent);
            ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$1", "android/view/GestureDetector$SimpleOnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V");
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) throws IOException {
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            MMGestureGallery mMGestureGallery = gestureGalleryUI.f162287f;
            if (mMGestureGallery == null || !(mMGestureGallery.getSelectedView() instanceof WxImageView)) {
                return false;
            }
            gestureGalleryUI.r7();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(motionEvent);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
            boolean zOnSingleTapUp = super.onSingleTapUp(motionEvent);
            ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
            return zOnSingleTapUp;
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$10 */
    class AnonymousClass10 implements i3 {

        /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$10$1 */
        class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                View viewC = GestureGalleryUI.this.f162285e.c();
                if (viewC instanceof MultiTouchImageView) {
                    ((MultiTouchImageView) viewC).i();
                }
            }
        }

        /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$10$2 */
        class AnonymousClass2 implements Runnable {
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                GestureGalleryUI.this.finish();
                GestureGalleryUI.this.overridePendingTransition(0, 0);
            }
        }

        public AnonymousClass10() {
        }

        @Override // com.tencent.mm.ui.tools.i3
        public void a() {
        }

        @Override // com.tencent.mm.ui.tools.i3
        public void onAnimationEnd() {
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            gestureGalleryUI.T.post(new Runnable() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.10.2
                public AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                    GestureGalleryUI.this.finish();
                    GestureGalleryUI.this.overridePendingTransition(0, 0);
                }
            });
            gestureGalleryUI.f162311q2 = false;
        }

        @Override // com.tencent.mm.ui.tools.i3
        public void onAnimationStart() {
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            gestureGalleryUI.f162311q2 = true;
            gestureGalleryUI.T.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.10.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    View viewC = GestureGalleryUI.this.f162285e.c();
                    if (viewC instanceof MultiTouchImageView) {
                        ((MultiTouchImageView) viewC).i();
                    }
                }
            }, 20L);
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$11 */
    class AnonymousClass11 implements i4 {
        public AnonymousClass11() {
        }

        @Override // com.tencent.mm.ui.tools.i4
        public void a(float f16, float f17) {
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            if (gestureGalleryUI.f162287f.getHeight() <= 0) {
                return;
            }
            float height = 1.0f - (f17 / gestureGalleryUI.f162287f.getHeight());
            float f18 = height <= 1.0f ? height : 1.0f;
            gestureGalleryUI.f162302n2 = f18;
            View viewC = gestureGalleryUI.f162285e.c();
            if (viewC != null) {
                viewC.setPivotX(gestureGalleryUI.f162287f.getWidth() / 2);
                viewC.setPivotY(gestureGalleryUI.f162287f.getHeight() / 2);
                viewC.setScaleX(f18);
                viewC.setScaleY(f18);
                viewC.setTranslationX(f16);
                viewC.setTranslationY(f17);
                gestureGalleryUI.S.setAlpha(f18);
            }
        }

        @Override // com.tencent.mm.ui.tools.i4
        public void b(float f16, float f17) {
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            gestureGalleryUI.f162304o2 = (int) f16;
            gestureGalleryUI.f162308p2 = (int) f17;
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$12 */
    class AnonymousClass12 implements o4 {
        public AnonymousClass12() {
        }

        @Override // tw4.o4
        public void onCreateMMMenu(g4 g4Var) throws JSONException {
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            gestureGalleryUI.f162330x.o(null);
            g4Var.clear();
            if (!gestureGalleryUI.f162331x0) {
                g4Var.a(1, R.string.hr_);
                if (gestureGalleryUI.l7(gestureGalleryUI.f162292h2)) {
                    g4Var.a(2, R.string.i8d);
                } else {
                    g4Var.a(2, R.string.i89);
                }
                g4Var.a(3, R.string.hjg);
            }
            if ((gestureGalleryUI.X || gestureGalleryUI.k7()) && !x8.K0(gestureGalleryUI.f162291h)) {
                g4Var.a(4, R.string.b2e);
                gestureGalleryUI.Y.c();
            }
            if (gestureGalleryUI.j7()) {
                g4Var.g(12, gestureGalleryUI.getString(R.string.b2c), R.raw.icons_outlined_ocr);
                GestureGalleryUI.M6(gestureGalleryUI, 2);
            }
            if (!gestureGalleryUI.f162312r && !((w6) rg0.j1.s(w6.class)).isTeenMode()) {
                if (((sb0.e) ((p0) n0.c(p0.class))).ma(gestureGalleryUI.f162300m2 ? 8 : 7, 2)) {
                    g4Var.add(0, 13, 0, ((sb0.e) ((p0) n0.c(p0.class))).ga(gestureGalleryUI.f162300m2 ? 8 : 7, 2));
                    gestureGalleryUI.W6(2);
                } else {
                    g4Var.add(0, 6, 0, gestureGalleryUI.getString(R.string.cg4));
                }
                gestureGalleryUI.a7(15);
            }
            if (gestureGalleryUI.v7()) {
                View viewC = ((ScanCodeSheetItemLogic) gestureGalleryUI.W).c(new View.OnClickListener() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.28
                    public AnonymousClass28() {
                    }

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) throws Resources.NotFoundException {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                        GestureGalleryUI.R6(GestureGalleryUI.this);
                        ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                }, gestureGalleryUI.f162337z, gestureGalleryUI.h7(), 8);
                gestureGalleryUI.f162330x.o(viewC);
                if (viewC instanceof ViewTitleWithAnimation) {
                    if (g4Var.size() > 1) {
                        ((ViewTitleWithAnimation) viewC).setTopPaddingVisibility(0);
                    } else {
                        ((ViewTitleWithAnimation) viewC).setTopPaddingVisibility(8);
                    }
                }
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$13 */
    class AnonymousClass13 implements t4 {
        public AnonymousClass13() {
        }

        @Override // tw4.t4
        public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException, Resources.NotFoundException {
            int itemId = menuItem.getItemId();
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            if (itemId == 12) {
                j jVar = gestureGalleryUI.Y;
                MMGestureGallery mMGestureGallery = gestureGalleryUI.f162287f;
                jVar.b(mMGestureGallery, mMGestureGallery.getSelectedView(), gestureGalleryUI.f162291h);
                GestureGalleryUI.M6(gestureGalleryUI, 1);
            }
            if (itemId == 13) {
                int i17 = GestureGalleryUI.f162279y2;
                gestureGalleryUI.X6(7, null);
                GestureGalleryUI.K6(gestureGalleryUI, 2);
                return;
            }
            switch (itemId) {
                case 1:
                    GestureGalleryUI.N6(gestureGalleryUI);
                    GestureGalleryUI.O6(gestureGalleryUI, 1);
                    break;
                case 2:
                    GestureGalleryUI.P6(gestureGalleryUI);
                    GestureGalleryUI.O6(gestureGalleryUI, 2);
                    break;
                case 3:
                    GestureGalleryUI.O6(gestureGalleryUI, 3);
                    GestureGalleryUI.Q6(gestureGalleryUI);
                    break;
                case 4:
                    if (i9.ContextTranslate.k(gestureGalleryUI.getContext(), null)) {
                        int i18 = GestureGalleryUI.f162279y2;
                        gestureGalleryUI.X6(6, null);
                        gestureGalleryUI.Y.d();
                        break;
                    }
                    break;
                case 5:
                    GestureGalleryUI.R6(gestureGalleryUI);
                    break;
                case 6:
                    int i19 = GestureGalleryUI.f162279y2;
                    gestureGalleryUI.X6(7, null);
                    GestureGalleryUI.L6(gestureGalleryUI, 15);
                    break;
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$14 */
    /* loaded from: classes3.dex */
    class AnonymousClass14 implements o4 {
        public AnonymousClass14() {
        }

        @Override // tw4.o4
        public void onCreateMMMenu(g4 g4Var) {
            g4Var.clear();
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            if (!gestureGalleryUI.f162331x0) {
                g4Var.h(1, gestureGalleryUI.getString(R.string.jdx), R.raw.icons_filled_share, gestureGalleryUI.getResources().getColor(R.color.m));
                l.g("favorite");
                g4Var.h(3, gestureGalleryUI.getString(R.string.hjg), R.raw.bottomsheet_icon_fav, 0);
            }
            if (gestureGalleryUI.f162312r || ((w6) rg0.j1.s(w6.class)).isTeenMode()) {
                return;
            }
            g4Var.h(6, gestureGalleryUI.getString(R.string.b44), R.raw.icons_filled_search_logo, gestureGalleryUI.getResources().getColor(R.color.ac));
            gestureGalleryUI.a7(15);
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$15 */
    class AnonymousClass15 implements o4 {
        public AnonymousClass15() {
        }

        @Override // tw4.o4
        public void onCreateMMMenu(g4 g4Var) {
            g4Var.clear();
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            if (!gestureGalleryUI.f162331x0) {
                g4Var.g(2, gestureGalleryUI.l7(gestureGalleryUI.f162292h2) ? gestureGalleryUI.getString(R.string.i8d) : gestureGalleryUI.getString(R.string.i89), R.raw.icons_outlined_download);
            }
            if ((gestureGalleryUI.X || gestureGalleryUI.k7()) && !x8.K0(gestureGalleryUI.f162291h)) {
                g4Var.g(4, gestureGalleryUI.getString(R.string.b2f), R.raw.icons_outlined_translate);
                gestureGalleryUI.Y.c();
            }
            if (gestureGalleryUI.j7()) {
                g4Var.g(12, gestureGalleryUI.getString(R.string.b2c), R.raw.icons_outlined_ocr);
                GestureGalleryUI.M6(gestureGalleryUI, 2);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$16 */
    class AnonymousClass16 implements o4 {
        public AnonymousClass16() {
        }

        @Override // tw4.o4
        public void onCreateMMMenu(g4 g4Var) {
            g4Var.clear();
            int i16 = GestureGalleryUI.f162279y2;
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            if (gestureGalleryUI.v7()) {
                ((ScanCodeSheetItemLogic) gestureGalleryUI.W).e(gestureGalleryUI.f162337z, gestureGalleryUI.h7(), gestureGalleryUI.f162330x, g4Var, 5);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$17 */
    class AnonymousClass17 implements t4 {
        public AnonymousClass17() {
        }

        @Override // tw4.t4
        public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
            int itemId = menuItem.getItemId();
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            if (itemId == 1) {
                GestureGalleryUI.N6(gestureGalleryUI);
                GestureGalleryUI.O6(gestureGalleryUI, 1);
                return;
            }
            if (itemId == 3) {
                GestureGalleryUI.O6(gestureGalleryUI, 3);
                GestureGalleryUI.Q6(gestureGalleryUI);
            } else {
                if (itemId != 6) {
                    return;
                }
                int i17 = GestureGalleryUI.f162279y2;
                gestureGalleryUI.X6(7, null);
                if (gestureGalleryUI.Z1) {
                    GestureGalleryUI.K6(gestureGalleryUI, 8);
                } else {
                    GestureGalleryUI.L6(gestureGalleryUI, 15);
                }
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$18 */
    class AnonymousClass18 implements t4 {
        public AnonymousClass18() {
        }

        @Override // tw4.t4
        public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
            int itemId = menuItem.getItemId();
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            if (itemId == 2) {
                GestureGalleryUI.P6(gestureGalleryUI);
                GestureGalleryUI.O6(gestureGalleryUI, 2);
                return;
            }
            if (itemId == 4) {
                if (i9.ContextTranslate.k(gestureGalleryUI.getContext(), null)) {
                    int i17 = GestureGalleryUI.f162279y2;
                    gestureGalleryUI.X6(6, null);
                    gestureGalleryUI.Y.d();
                    return;
                }
                return;
            }
            if (itemId != 12) {
                return;
            }
            j jVar = gestureGalleryUI.Y;
            MMGestureGallery mMGestureGallery = gestureGalleryUI.f162287f;
            jVar.b(mMGestureGallery, mMGestureGallery.getSelectedView(), gestureGalleryUI.f162291h);
            GestureGalleryUI.M6(gestureGalleryUI, 1);
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$19 */
    /* loaded from: classes3.dex */
    class AnonymousClass19 implements t4 {
        public AnonymousClass19() {
        }

        @Override // tw4.t4
        public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
            GestureGalleryUI.R6(GestureGalleryUI.this);
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$2 */
    class AnonymousClass2 implements e2 {
        public AnonymousClass2() {
        }

        @Override // w80.e2
        public void a() {
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            i1 i1Var = gestureGalleryUI.f162330x;
            if (i1Var != null && i1Var.i()) {
                gestureGalleryUI.x7();
            }
            gestureGalleryUI.A = null;
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$20 */
    class AnonymousClass20 implements y0 {

        /* renamed from: d */
        public final /* synthetic */ HashMap f162383d;

        public AnonymousClass20(HashMap map) {
            map = map;
        }

        @Override // com.tencent.mm.ui.widget.dialog.y0
        public void onDismiss() {
            int i16 = GestureGalleryUI.f162279y2;
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            gestureGalleryUI.X6(5, null);
            gestureGalleryUI.A = null;
            gestureGalleryUI.f162337z.clear();
            gestureGalleryUI.f162330x = null;
            ((ScanCodeSheetItemLogic) gestureGalleryUI.W).n();
            if (gestureGalleryUI.H1 == 1) {
                ((kq1.a) ((v) n0.c(v.class))).Qb("page_out", null, map, 1, false);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$21 */
    /* loaded from: classes3.dex */
    class AnonymousClass21 implements com.tencent.mm.ui.widget.dialog.g {

        /* renamed from: a */
        public final /* synthetic */ String f162385a;

        public AnonymousClass21(String str) {
            str = str;
        }

        @Override // com.tencent.mm.ui.widget.dialog.g
        public void a(boolean z16, String str, int i16) {
            if (z16) {
                lq4.b.f299301a.a(str, str, 0);
                z0 z0VarA = s1.a();
                GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                ((u5) z0VarA).ya(gestureGalleryUI.getContext(), str, gestureGalleryUI.f162291h, 0, "", "", null);
                com.tencent.mm.ui.widget.snackbar.j.b(gestureGalleryUI.getContext().getString(R.string.fw6), null, gestureGalleryUI.getContext(), null, null);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$22 */
    class AnonymousClass22 implements WatermarkCallback {
        public AnonymousClass22() {
        }

        @Override // com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.WatermarkCallback
        public void a(String str) {
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            x.H0(x.T(gestureGalleryUI.f162291h), str);
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            x1.g(doFavoriteEvent, 1, str);
            d4 d4Var = doFavoriteEvent.f51437g;
            d4Var.f212565i = gestureGalleryUI;
            d4Var.f212569m = 32;
            doFavoriteEvent.e();
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$23 */
    class AnonymousClass23 implements WatermarkCallback {

        /* renamed from: a */
        public final /* synthetic */ int f162388a;

        public AnonymousClass23(int i16) {
            i = i16;
        }

        @Override // com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.WatermarkCallback
        public void a(String str) {
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            x.H0(x.T(gestureGalleryUI.f162291h), str);
            gestureGalleryUI.Z6(str, i);
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$24 */
    /* loaded from: classes8.dex */
    class AnonymousClass24 implements aj4.a {

        /* renamed from: a */
        public final /* synthetic */ String f162390a;

        /* renamed from: b */
        public final /* synthetic */ DownloadVideoScene f162391b;

        /* renamed from: c */
        public final /* synthetic */ String f162392c;

        public AnonymousClass24(String str, DownloadVideoScene downloadVideoScene, String str2) {
            this.f162390a = str;
            this.f162391b = downloadVideoScene;
            this.f162392c = str2;
        }

        @Override // aj4.a
        public int a(h2 h2Var, CronetLogic.ResponseHeader responseHeader, int i16, String str) {
            return 0;
        }

        @Override // aj4.a
        public void b(h2 h2Var, String str, CronetLogic.CronetDownloadProgress cronetDownloadProgress) {
            final int i16 = (int) ((cronetDownloadProgress.currentWriteByte / cronetDownloadProgress.totalByte) * 100.0f);
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            if (gestureGalleryUI.V1 == null) {
                gestureGalleryUI.V1 = new CopyOnWriteArraySet();
            }
            if (!gestureGalleryUI.V1.contains(h2Var.f67886b)) {
                gestureGalleryUI.V1.add(h2Var.f67886b);
                m2.j("MicroMsg.GestureGalleryUI", "videoDownloadTaskIds = " + Arrays.toString(gestureGalleryUI.V1.toArray()), null);
                if (gestureGalleryUI.W1 == null) {
                    gestureGalleryUI.W1 = new ConcurrentHashMap();
                }
                gestureGalleryUI.W1.put(h2Var.f67886b, this.f162392c);
            }
            final String str2 = this.f162390a;
            gestureGalleryUI.runOnUiThread(new Runnable() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$24$$b
                @Override // java.lang.Runnable
                public final void run() {
                    GestureGalleryUI.AnonymousClass24 anonymousClass24 = this.f162366d;
                    anonymousClass24.getClass();
                    int i17 = GestureGalleryUI.f162279y2;
                    GestureGalleryUI gestureGalleryUI2 = GestureGalleryUI.this;
                    gestureGalleryUI2.s7(gestureGalleryUI2.d7(), i16, str2);
                }
            });
        }

        @Override // aj4.a
        public void c(final h2 h2Var, String str, CronetLogic.CronetTaskResult cronetTaskResult, String str2) {
            m2.j("MicroMsg.GestureGalleryUI", "downloadUrl onCronetTaskCompleted statusCode: %s", Integer.valueOf(cronetTaskResult.statusCode));
            if (cronetTaskResult.statusCode == 200) {
                GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                ((CopyOnWriteArraySet) gestureGalleryUI.U1).remove(this.f162390a);
                final String str3 = this.f162390a;
                final DownloadVideoScene downloadVideoScene = this.f162391b;
                final String str4 = this.f162392c;
                gestureGalleryUI.runOnUiThread(new Runnable() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$24$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        GestureGalleryUI.AnonymousClass24 anonymousClass24 = this.f162361d;
                        anonymousClass24.getClass();
                        int i16 = GestureGalleryUI.f162279y2;
                        GestureGalleryUI gestureGalleryUI2 = GestureGalleryUI.this;
                        GestureGalleryUI.ImageAdapter.ViewHolder viewHolderD7 = gestureGalleryUI2.d7();
                        List list = gestureGalleryUI2.f162284d2;
                        String str5 = str3;
                        if (viewHolderD7 != null) {
                            ArrayList arrayList = (ArrayList) list;
                            if (!((CopyOnWriteArraySet) gestureGalleryUI2.U1).contains(((AppBrandMediaSource) arrayList.get(gestureGalleryUI2.f162292h2)).f64924d)) {
                                if (viewHolderD7.f162458i.getVisibility() == 0) {
                                    gestureGalleryUI2.s7(viewHolderD7, 100, str5);
                                    viewHolderD7.f162458i.setVisibility(8);
                                }
                                viewHolderD7.f162455f.setVisibility(0);
                                gestureGalleryUI2.f162316s1.setVisibility(0);
                            }
                        }
                        Set set = gestureGalleryUI2.V1;
                        if (set != null) {
                            h2 h2Var2 = h2Var;
                            if (set.contains(h2Var2.f67886b)) {
                                if (gestureGalleryUI2.l7(gestureGalleryUI2.f162292h2)) {
                                    if (str5.equals(((AppBrandMediaSource) ((ArrayList) list).get(gestureGalleryUI2.f162292h2)).f64924d)) {
                                        gestureGalleryUI2.t7(downloadVideoScene, str4);
                                    }
                                }
                                gestureGalleryUI2.V1.remove(h2Var2.f67886b);
                                Map map = gestureGalleryUI2.W1;
                                if (map != null) {
                                    map.remove(h2Var2.f67886b);
                                }
                            }
                        }
                    }
                });
            }
        }

        @Override // aj4.a
        public void d(h2 h2Var) {
            h2Var.f67890f = 50000;
            h2Var.f67889e = 10000;
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$25 */
    /* loaded from: classes3.dex */
    class AnonymousClass25 implements a0 {
        public AnonymousClass25() {
        }

        @Override // n70.a0
        public void a(String str, String str2) {
            Object[] objArr = {mt4.c.c(str2)};
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            co.a.makeText(gestureGalleryUI, gestureGalleryUI.getString(R.string.k7b, objArr), 1).show();
            ((i70.e) ((o) n0.c(o.class))).getClass();
            mt4.c.f(str2, gestureGalleryUI);
        }

        @Override // n70.a0
        public void b(String str, String str2) {
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            co.a.makeText(gestureGalleryUI, gestureGalleryUI.getString(R.string.k7a), 1).show();
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$26 */
    class AnonymousClass26 implements WatermarkCallback {

        /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$26$1 */
        class AnonymousClass1 implements a0 {
            public AnonymousClass1() {
            }

            @Override // n70.a0
            public void a(String str, String str2) {
                AnonymousClass26 anonymousClass26 = AnonymousClass26.this;
                x.H0(x.T(GestureGalleryUI.this.f162291h), str2);
                GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                co.a.makeText(gestureGalleryUI, gestureGalleryUI.getString(R.string.g00, str2), 1).show();
            }

            @Override // n70.a0
            public void b(String str, String str2) {
                GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                co.a.makeText(gestureGalleryUI, gestureGalleryUI.getString(R.string.i87), 1).show();
            }
        }

        public AnonymousClass26() {
        }

        @Override // com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.WatermarkCallback
        public void a(String str) {
            b0 b0Var = (b0) n0.c(b0.class);
            ((m70.g) b0Var).aa(GestureGalleryUI.this, str, new a0() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.26.1
                public AnonymousClass1() {
                }

                @Override // n70.a0
                public void a(String str2, String str22) {
                    AnonymousClass26 anonymousClass26 = AnonymousClass26.this;
                    x.H0(x.T(GestureGalleryUI.this.f162291h), str22);
                    GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                    co.a.makeText(gestureGalleryUI, gestureGalleryUI.getString(R.string.g00, str22), 1).show();
                }

                @Override // n70.a0
                public void b(String str2, String str22) {
                    GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                    co.a.makeText(gestureGalleryUI, gestureGalleryUI.getString(R.string.i87), 1).show();
                }
            });
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$27 */
    class AnonymousClass27 implements com.tencent.mm.plugin.scanner.a0 {

        /* renamed from: a */
        public final /* synthetic */ Bundle f162397a;

        /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$27$1 */
        class AnonymousClass1 implements e0 {
            public AnonymousClass1() {
            }

            @Override // com.tencent.mm.plugin.scanner.e0
            public void a(ArrayList arrayList, ImageQBarDataBean imageQBarDataBean, boolean z16) {
                AnonymousClass27 anonymousClass27 = AnonymousClass27.this;
                GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                gestureGalleryUI.A = null;
                GestureGalleryUI.S6(gestureGalleryUI, imageQBarDataBean, bundle);
                c0.f149383a.b(GestureGalleryUI.this.A1.longValue(), z16 ? 1 : 2, arrayList, imageQBarDataBean, GestureGalleryUI.this.B1.longValue(), 1, GestureGalleryUI.this.e7());
            }

            @Override // com.tencent.mm.plugin.scanner.e0
            public void b(ArrayList arrayList) {
                AnonymousClass27 anonymousClass27 = AnonymousClass27.this;
                GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                gestureGalleryUI.A = null;
                c0.f149383a.b(gestureGalleryUI.A1.longValue(), 3, arrayList, null, GestureGalleryUI.this.B1.longValue(), 1, GestureGalleryUI.this.e7());
            }
        }

        public AnonymousClass27(Bundle bundle) {
            bundle = bundle;
        }

        @Override // com.tencent.mm.plugin.scanner.a0
        public void a(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            MultiCodeMaskView multiCodeMaskView = gestureGalleryUI.f162338z1;
            if (multiCodeMaskView != null) {
                multiCodeMaskView.c(gestureGalleryUI.e7(), arrayList3, arrayList, arrayList2, gestureGalleryUI.f162287f.getMeasuredHeight());
                gestureGalleryUI.f162338z1.setMMultiCodeMaskViewListener(new e0() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.27.1
                    public AnonymousClass1() {
                    }

                    @Override // com.tencent.mm.plugin.scanner.e0
                    public void a(ArrayList arrayList4, ImageQBarDataBean imageQBarDataBean, boolean z16) {
                        AnonymousClass27 anonymousClass27 = AnonymousClass27.this;
                        GestureGalleryUI gestureGalleryUI2 = GestureGalleryUI.this;
                        gestureGalleryUI2.A = null;
                        GestureGalleryUI.S6(gestureGalleryUI2, imageQBarDataBean, bundle);
                        c0.f149383a.b(GestureGalleryUI.this.A1.longValue(), z16 ? 1 : 2, arrayList4, imageQBarDataBean, GestureGalleryUI.this.B1.longValue(), 1, GestureGalleryUI.this.e7());
                    }

                    @Override // com.tencent.mm.plugin.scanner.e0
                    public void b(ArrayList arrayList4) {
                        AnonymousClass27 anonymousClass27 = AnonymousClass27.this;
                        GestureGalleryUI gestureGalleryUI2 = GestureGalleryUI.this;
                        gestureGalleryUI2.A = null;
                        c0.f149383a.b(gestureGalleryUI2.A1.longValue(), 3, arrayList4, null, GestureGalleryUI.this.B1.longValue(), 1, GestureGalleryUI.this.e7());
                    }
                });
                if (arrayList.size() > 1) {
                    c0.f149383a.b(gestureGalleryUI.A1.longValue(), 11, arrayList3, null, gestureGalleryUI.B1.longValue(), 1, gestureGalleryUI.e7());
                }
                GestureGalleryUI.T6(gestureGalleryUI, arrayList.size());
            }
        }

        @Override // com.tencent.mm.plugin.scanner.a0
        public void b(ImageQBarDataBean imageQBarDataBean, ArrayList arrayList) {
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            gestureGalleryUI.A = null;
            GestureGalleryUI.S6(gestureGalleryUI, imageQBarDataBean, bundle);
            GestureGalleryUI.T6(gestureGalleryUI, 0);
            c0.f149383a.b(gestureGalleryUI.A1.longValue(), 1, arrayList, imageQBarDataBean, gestureGalleryUI.B1.longValue(), 1, gestureGalleryUI.e7());
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$28 */
    /* loaded from: classes3.dex */
    class AnonymousClass28 implements View.OnClickListener {
        public AnonymousClass28() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            GestureGalleryUI.R6(GestureGalleryUI.this);
            ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$29 */
    /* loaded from: classes4.dex */
    class AnonymousClass29 implements com.tencent.mm.ui.widget.dialog.g {

        /* renamed from: a */
        public final /* synthetic */ String f162401a;

        public AnonymousClass29(String str) {
            str = str;
        }

        @Override // com.tencent.mm.ui.widget.dialog.g
        public void a(boolean z16, String str, int i16) throws Throwable {
            if (z16) {
                if (q0.g() != null) {
                    ((x7) q0.g()).getClass();
                    SnsMethodCalculate.markStartTimeMs("shareImg", "com.tencent.mm.plugin.sns.model.UploadManager");
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(l4.ma());
                    String str2 = str;
                    sb6.append(k.g(str2.getBytes()));
                    String string = sb6.toString();
                    com.tencent.mm.vfs.w6.c(str2, string);
                    h8 h8Var = new h8(1, null);
                    h8Var.s(str);
                    h8Var.N(6);
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(new u0(string, 2));
                    h8Var.V(linkedList);
                    h8Var.i();
                    SnsMethodCalculate.markEndTimeMs("shareImg", "com.tencent.mm.plugin.sns.model.UploadManager");
                    ((x7) q0.g()).d();
                }
                GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                e1.S(gestureGalleryUI, gestureGalleryUI.getResources().getString(R.string.yi));
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$3 */
    /* loaded from: classes3.dex */
    public class AnonymousClass3 extends IListener<CloseImagePreviewEvent> {
        public AnonymousClass3(y yVar) {
            super(yVar);
            this.__eventId = 105104325;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            GestureGalleryUI.this.finish();
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$30 */
    public class AnonymousClass30 implements AdapterView.OnItemSelectedListener {

        /* renamed from: d */
        public VideoView f162404d;

        public AnonymousClass30() {
        }

        /* JADX WARN: Removed duplicated region for block: B:83:0x016c  */
        @Override // android.widget.AdapterView.OnItemSelectedListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onItemSelected(android.widget.AdapterView r26, android.view.View r27, int r28, long r29) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 850
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.AnonymousClass30.onItemSelected(android.widget.AdapterView, android.view.View, int, long):void");
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$31 */
    public class AnonymousClass31 extends IListener<RecogQBarOfImageFileResultEvent> {
        public AnonymousClass31(y yVar) {
            super(yVar);
            this.__eventId = 812146647;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
            if (recogQBarOfImageFileResultEvent == null) {
                m2.e("MicroMsg.GestureGalleryUI", "RecogQBarOfImageFileResultEvent is null.", null);
            } else if (recogQBarOfImageFileResultEvent.f52010g.f212846a.equals(GestureGalleryUI.this.B)) {
                GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                int i16 = GestureGalleryUI.f162279y2;
                gestureGalleryUI.getClass();
                ArrayList arrayListA = i6.f181266a.a(recogQBarOfImageFileResultEvent);
                if (gestureGalleryUI.f162332x1 || gestureGalleryUI.f162312r) {
                    ArrayList arrayList = new ArrayList();
                    boolean zN = ((f0) ((u) rg0.j1.s(u.class))).n(gestureGalleryUI.f162296k2);
                    Bundle bundleExtra = gestureGalleryUI.getIntent().getBundleExtra("_stat_obj");
                    Iterator it = arrayListA.iterator();
                    while (it.hasNext()) {
                        ImageQBarDataBean imageQBarDataBean = (ImageQBarDataBean) it.next();
                        if (com.tencent.mm.plugin.scanner.y0.c(imageQBarDataBean.f149282e, imageQBarDataBean.f149281d, zN, gestureGalleryUI.f162315s)) {
                            arrayList.add(imageQBarDataBean);
                            gestureGalleryUI.q7(true, imageQBarDataBean.f149282e, imageQBarDataBean.f149281d, false, bundleExtra);
                        } else {
                            gestureGalleryUI.q7(false, imageQBarDataBean.f149282e, imageQBarDataBean.f149281d, false, bundleExtra);
                        }
                    }
                    arrayListA = arrayList;
                }
                gestureGalleryUI.f162337z = arrayListA;
                m2.j("MicroMsg.GestureGalleryUI", "recog result size: " + GestureGalleryUI.this.f162337z.size(), null);
                GestureGalleryUI.this.A1 = Long.valueOf(System.currentTimeMillis());
                GestureGalleryUI.this.B1 = Long.valueOf(System.currentTimeMillis() - GestureGalleryUI.this.C1.longValue());
                if (GestureGalleryUI.this.f162337z.size() != 0) {
                    GestureGalleryUI.this.B = null;
                    if (x8.L0(GestureGalleryUI.this.f162337z)) {
                        GestureGalleryUI.this.A = null;
                    } else {
                        i1 i1Var = GestureGalleryUI.this.f162330x;
                        if ((i1Var != null && i1Var.i()) || GestureGalleryUI.this.f162331x0) {
                            GestureGalleryUI.this.x7();
                        }
                        ImageQBarDataBean imageQBarDataBeanH7 = GestureGalleryUI.this.h7();
                        if (imageQBarDataBeanH7 != null) {
                            GestureGalleryUI gestureGalleryUI2 = GestureGalleryUI.this;
                            gestureGalleryUI2.A = imageQBarDataBeanH7;
                            ((ScanCodeSheetItemLogic) gestureGalleryUI2.W).i(imageQBarDataBeanH7.f149282e, GestureGalleryUI.U6(gestureGalleryUI2, imageQBarDataBeanH7.f149281d));
                        } else if (GestureGalleryUI.this.f162337z.size() == 1) {
                            GestureGalleryUI gestureGalleryUI3 = GestureGalleryUI.this;
                            gestureGalleryUI3.A = (ImageQBarDataBean) gestureGalleryUI3.f162337z.get(0);
                            GestureGalleryUI gestureGalleryUI4 = GestureGalleryUI.this;
                            g2 g2Var = gestureGalleryUI4.W;
                            ImageQBarDataBean imageQBarDataBean2 = gestureGalleryUI4.A;
                            ((ScanCodeSheetItemLogic) g2Var).i(imageQBarDataBean2.f149282e, GestureGalleryUI.U6(gestureGalleryUI4, imageQBarDataBean2.f149281d));
                        } else {
                            GestureGalleryUI.this.A = null;
                        }
                    }
                }
            } else {
                m2.e("MicroMsg.GestureGalleryUI", "not same filepath", null);
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$32 */
    /* loaded from: classes3.dex */
    public class AnonymousClass32 extends IListener<NotifyDealQBarStrResultEvent> {
        public AnonymousClass32(y yVar) {
            super(yVar);
            this.__eventId = 1280295539;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            ImageQBarDataBean imageQBarDataBean;
            NotifyDealQBarStrResultEvent notifyDealQBarStrResultEvent = (NotifyDealQBarStrResultEvent) iEvent;
            if (notifyDealQBarStrResultEvent == null) {
                m2.e("MicroMsg.GestureGalleryUI", "NotifyDealQBarStrResultEvent is null.", null);
                return false;
            }
            kl klVar = notifyDealQBarStrResultEvent.f51885g;
            m2.j("MicroMsg.GestureGalleryUI", "notify Event: %d", Integer.valueOf(klVar.f213423c));
            Activity activity = klVar.f213422b;
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            if (activity != gestureGalleryUI || (imageQBarDataBean = gestureGalleryUI.A) == null || !klVar.f213421a.equals(imageQBarDataBean.f149281d)) {
                m2.e("MicroMsg.GestureGalleryUI", "not the same", null);
                return false;
            }
            if (klVar.f213423c != 3) {
                return false;
            }
            gestureGalleryUI.finish();
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$33 */
    /* loaded from: classes.dex */
    class AnonymousClass33 implements View.OnClickListener {
        public AnonymousClass33() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws JSONException {
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$33", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            try {
                JSONObject jSONObjectOptJSONObject = gestureGalleryUI.f162321u.optJSONObject(gestureGalleryUI.f162289g);
                if (jSONObjectOptJSONObject.optInt("jumpType", 0) == 9) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("feedId", jSONObjectOptJSONObject.optString("feedId", ""));
                    jSONObject.put("extInfo", jSONObjectOptJSONObject.optJSONObject("extInfo"));
                    jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, jSONObjectOptJSONObject.optString(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, ""));
                    ((f5) n0.c(f5.class)).getClass();
                    a1.f11528a.x(a3.f181960a, jSONObject.toString(), null);
                } else if (jSONObjectOptJSONObject.optInt("jumpType", 0) == 2) {
                    String strOptString = jSONObjectOptJSONObject.optString("userName");
                    String strOptString2 = jSONObjectOptJSONObject.optString("weappUrl");
                    StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
                    jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
                    jxVar.f213336a = strOptString;
                    jxVar.f213337b = strOptString2;
                    startAppBrandUIFromOuterEvent.e();
                } else if (jSONObjectOptJSONObject.optInt("jumpType", 0) == 3) {
                    String strOptString3 = jSONObjectOptJSONObject.optString("jumpUrl");
                    Intent intent = new Intent();
                    intent.putExtra("rawUrl", strOptString3);
                    l.j(gestureGalleryUI, "webview", ".ui.tools.WebViewUI", intent, null);
                }
                GestureGalleryUI.O6(gestureGalleryUI, 5);
            } catch (Exception unused) {
            }
            ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$33", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$34 */
    /* loaded from: classes3.dex */
    class AnonymousClass34 implements View.OnClickListener {
        public AnonymousClass34() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$34", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            int i16 = GestureGalleryUI.f162279y2;
            GestureGalleryUI.this.x7();
            ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$34", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$35 */
    /* loaded from: classes.dex */
    class AnonymousClass35 implements View.OnClickListener {
        public AnonymousClass35() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$35", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            GestureGalleryUI.O6(gestureGalleryUI, 4);
            GestureGalleryUI.P6(gestureGalleryUI);
            ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$35", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$36 */
    /* loaded from: classes3.dex */
    class AnonymousClass36 implements View.OnClickListener {
        public AnonymousClass36() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws IOException {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$36", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            GestureGalleryUI.this.r7();
            ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$36", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$37 */
    class AnonymousClass37 implements View.OnClickListener {
        public AnonymousClass37() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$37", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            if (gestureGalleryUI.f162316s1.f181004z) {
                gestureGalleryUI.o7();
            } else {
                GestureGalleryUI.V6(gestureGalleryUI);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$37", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$38 */
    class AnonymousClass38 implements oq3.e {
        public AnonymousClass38() {
        }

        @Override // oq3.e
        public void a(int i16) {
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            ImageAdapter.ViewHolder viewHolder = gestureGalleryUI.f162335y0;
            if (viewHolder != null) {
                gestureGalleryUI.f162322u1 = i16 * 1000;
                viewHolder.f162454e.seekTo(i16 * 1000);
            }
        }

        @Override // oq3.e
        public void b() {
        }

        @Override // oq3.e
        public void d(int i16) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$39 */
    class AnonymousClass39 implements View.OnClickListener {
        public AnonymousClass39() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$39", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            Object tag = view.getTag();
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            if (tag != null) {
                gestureGalleryUI.f162335y0 = (ImageAdapter.ViewHolder) view.getTag();
            }
            GestureGalleryUI.V6(gestureGalleryUI);
            ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$39", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$4 */
    /* loaded from: classes3.dex */
    class AnonymousClass4 implements c1 {
        public AnonymousClass4() {
        }

        @Override // tw4.c1
        public void l(int i16) {
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            if (i16 == 0) {
                gestureGalleryUI.u7(gestureGalleryUI.f162291h);
                return;
            }
            if (i16 != 1) {
                return;
            }
            String str = gestureGalleryUI.f162291h;
            gestureGalleryUI.getClass();
            if (str == null || str.length() == 0) {
                return;
            }
            ((ds2.b0) n0.c(ds2.b0.class)).getClass();
            ey4.a aVar = new ey4.a();
            aVar.s(str);
            r rVar = new r();
            rVar.f215816a = true;
            rVar.f215819d.f215830a = 9;
            ((d0) ((ds2.b0) n0.c(ds2.b0.class))).da(gestureGalleryUI.getContext(), aVar, rVar);
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$40 */
    class AnonymousClass40 implements MediaPlayer.OnPreparedListener {
        public AnonymousClass40() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            m2.j("MicroMsg.GestureGalleryUI", "mediaPlayer onPrepared", null);
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            ImageAdapter.ViewHolder viewHolder = gestureGalleryUI.f162335y0;
            if (viewHolder != null) {
                viewHolder.f162450a.setVisibility(8);
                gestureGalleryUI.f162335y0.f162452c.setVisibility(8);
                gestureGalleryUI.f162335y0.f162454e.setVisibility(0);
            }
            if (mediaPlayer != null) {
                gestureGalleryUI.f162319t1 = mediaPlayer.getDuration() / 1000;
                if (gestureGalleryUI.f162319t1 < 0) {
                    gestureGalleryUI.f162319t1 = 0L;
                }
                gestureGalleryUI.f162316s1.setVideoTotalTime((int) gestureGalleryUI.f162319t1);
                if (!gestureGalleryUI.f162328w1) {
                    gestureGalleryUI.f162325v1 = PlayerState.Prepared;
                    return;
                }
                PlayerState playerState = gestureGalleryUI.f162325v1;
                if (playerState == PlayerState.Start || playerState == PlayerState.Resume) {
                    gestureGalleryUI.f162328w1 = false;
                }
                long j16 = gestureGalleryUI.f162322u1;
                if (j16 >= 0) {
                    gestureGalleryUI.f162335y0.f162454e.seekTo((int) j16);
                    gestureGalleryUI.f162316s1.a(((int) gestureGalleryUI.f162322u1) / 1000);
                }
                gestureGalleryUI.f162325v1 = PlayerState.Paused;
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$41 */
    class AnonymousClass41 implements MediaPlayer.OnErrorListener {
        public AnonymousClass41() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
            m2.j("MicroMsg.GestureGalleryUI", "mediaPlayer onError i:%d, i!:%d", Integer.valueOf(i16), Integer.valueOf(i17));
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            ImageAdapter.ViewHolder viewHolder = gestureGalleryUI.f162335y0;
            if (viewHolder != null) {
                viewHolder.f162450a.setVisibility(8);
                View view = gestureGalleryUI.f162335y0.f162456g;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$41", "onError", "(Landroid/media/MediaPlayer;II)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$41", "onError", "(Landroid/media/MediaPlayer;II)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                gestureGalleryUI.f162335y0.f162452c.setVisibility(0);
                gestureGalleryUI.f162335y0.f162454e.setVisibility(8);
                gestureGalleryUI.f162335y0.f162457h.setText(gestureGalleryUI.getString(R.string.k7w));
            }
            gestureGalleryUI.f162316s1.setIsPlay(false);
            gestureGalleryUI.f162325v1 = PlayerState.Error;
            gestureGalleryUI.y7();
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$42 */
    class AnonymousClass42 implements MediaPlayer.OnCompletionListener {
        public AnonymousClass42() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            m2.j("MicroMsg.GestureGalleryUI", "mediaPlayer onCompletion", null);
            if (mediaPlayer == null || mediaPlayer.isLooping()) {
                return;
            }
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            ImageAdapter.ViewHolder viewHolder = gestureGalleryUI.f162335y0;
            if (viewHolder != null) {
                viewHolder.f162455f.setVisibility(0);
                gestureGalleryUI.f162335y0.f162452c.setVisibility(0);
                gestureGalleryUI.f162335y0.f162454e.setVisibility(8);
            }
            gestureGalleryUI.f162316s1.setIsPlay(false);
            gestureGalleryUI.f162325v1 = PlayerState.Complete;
            gestureGalleryUI.y7();
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$43 */
    class AnonymousClass43 implements MediaPlayer.OnInfoListener {
        public AnonymousClass43() {
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i16, int i17) {
            m2.j("MicroMsg.GestureGalleryUI", "mediaPlayer onInfo what:%d, extra:%d", Integer.valueOf(i16), Integer.valueOf(i17));
            if (i16 != 3) {
                return false;
            }
            GestureGalleryUI.this.f162325v1 = PlayerState.Start;
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$44 */
    class AnonymousClass44 implements Runnable {
        public AnonymousClass44() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            gestureGalleryUI.f162316s1.a(gestureGalleryUI.f162335y0.f162454e.getCurrentPosition() / 1000);
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$45 */
    class AnonymousClass45 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ Dialog f162421d;

        public AnonymousClass45(GestureGalleryUI gestureGalleryUI, Dialog dialog) {
            dialog = dialog;
        }

        @Override // java.lang.Runnable
        public void run() {
            dialog.dismiss();
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$46 */
    /* loaded from: classes3.dex */
    class AnonymousClass46 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ String f162422d;

        /* renamed from: e */
        public final /* synthetic */ String f162423e;

        /* renamed from: f */
        public final /* synthetic */ Runnable f162424f;

        public AnonymousClass46(String str, String str2, Runnable runnable) {
            str = str;
            str = str2;
            runnable = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap bitmapZ;
            String str = str;
            boolean zK0 = x8.K0(str);
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            if (zK0) {
                int i16 = GestureGalleryUI.f162279y2;
                String strF7 = gestureGalleryUI.f7();
                gestureGalleryUI.getClass();
                if (x8.K0(strF7)) {
                    str = "";
                } else {
                    String strO = new r6(u2.m(), "temp" + System.currentTimeMillis() + ResourcesUtils.JPG).o();
                    if (!com.tencent.mm.vfs.w6.k(strO) && (bitmapZ = x.z(strF7, 1, -1)) != null) {
                        try {
                            m2.j("MicroMsg.GestureGalleryUI", "create thumbpath bitmap, saveBitmapToImage ", null);
                            x.z0(bitmapZ, 60, Bitmap.CompressFormat.JPEG, strO, true);
                        } catch (Exception e16) {
                            m2.n("MicroMsg.GestureGalleryUI", e16, "", new Object[0]);
                        }
                    }
                    m2.j("MicroMsg.GestureGalleryUI", "createThumbFilePath thumbPath:%s, exist:%b", strO, Boolean.valueOf(com.tencent.mm.vfs.w6.k(strO)));
                    str = strO;
                }
            }
            String str2 = str;
            z0 z0VarA = s1.a();
            AppCompatActivity context = gestureGalleryUI.getContext();
            String str3 = str;
            int i17 = GestureGalleryUI.f162279y2;
            ((u5) z0VarA).Na(context, str3, gestureGalleryUI.f7(), str2, 1, (int) gestureGalleryUI.f162319t1, false, false, "", "");
            x3.h(runnable);
        }

        public String toString() {
            return super.toString() + "send video";
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$47 */
    /* loaded from: classes6.dex */
    class AnonymousClass47 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ String f162426d;

        /* renamed from: e */
        public final /* synthetic */ boolean[] f162427e;

        /* renamed from: f */
        public final /* synthetic */ r3[] f162428f;

        /* renamed from: g */
        public final /* synthetic */ WatermarkCallback f162429g;

        /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$47$1 */
        class AnonymousClass1 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ String f162431d;

            public AnonymousClass1(String str) {
                str = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                WatermarkCallback watermarkCallback = watermarkCallback;
                if (watermarkCallback != null) {
                    watermarkCallback.a(str);
                }
            }
        }

        public AnonymousClass47(String str, boolean[] zArr, r3[] r3VarArr, WatermarkCallback watermarkCallback) {
            str = str;
            zArr = zArr;
            r3VarArr = r3VarArr;
            watermarkCallback = watermarkCallback;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            String str;
            w2 w2Var = (w2) n0.c(w2.class);
            AppCompatActivity context = GestureGalleryUI.this.getContext();
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            String path = gestureGalleryUI.f162291h;
            bu0.h0 mpInfo = gestureGalleryUI.T1;
            String imageUrl = str;
            av.g gVar = (av.g) w2Var;
            gVar.getClass();
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(path, "path");
            kotlin.jvm.internal.o.g(mpInfo, "mpInfo");
            kotlin.jvm.internal.o.g(imageUrl, "imageUrl");
            if (Utils.isNullOrEmpty(path)) {
                m2.j("MicroMsg.BizPicWaterMarkService", "writeWaterMark path null", null);
            } else {
                if ((gVar.f9416e.length() == 0) || !kotlin.jvm.internal.o.b(gVar.f9416e, mpInfo.f17845a)) {
                    Set setU = ((r4) ((n) gVar.f9420i).getValue()).u("key_biz_water_mark_path_cache");
                    gVar.f9419h = setU;
                    if (setU != null && setU.size() > 0) {
                        StringBuilder sb6 = new StringBuilder("writeWaterMark clean set size ");
                        Set set = gVar.f9419h;
                        sb6.append(set != null ? Integer.valueOf(set.size()) : null);
                        m2.j("MicroMsg.BizPicWaterMarkService", sb6.toString(), null);
                        Set<String> set2 = gVar.f9419h;
                        if (set2 != null) {
                            for (String str2 : set2) {
                                if (com.tencent.mm.vfs.w6.k(str2)) {
                                    m2.j("MicroMsg.BizPicWaterMarkService", "writeWaterMark clean set file success", null);
                                    com.tencent.mm.vfs.w6.h(str2);
                                }
                            }
                        }
                        Set set3 = gVar.f9419h;
                        if (set3 != null) {
                            set3.clear();
                        }
                    }
                }
                boolean zContainsKey = gVar.f9417f.containsKey(gVar.aa(imageUrl));
                HashMap map = gVar.f9418g;
                if (zContainsKey && (str = (String) map.get(gVar.aa(imageUrl))) != null && com.tencent.mm.vfs.w6.k(str)) {
                    m2.j("MicroMsg.BizPicWaterMarkService", "writeWaterMark use cache path", null);
                    path = str;
                } else {
                    kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
                    try {
                        Bitmap bitmapF = x.F(path, null);
                        Bitmap bitmapFa = gVar.fa(context, bitmapF, mpInfo, imageUrl);
                        if (bitmapFa != null) {
                            h0Var.f292782d = new ByteArrayInputStream(x.a(bitmapFa));
                            bitmapF.recycle();
                            String strS = com.tencent.mm.vfs.w6.s(path);
                            String strR = com.tencent.mm.vfs.w6.r(path);
                            String strO = com.tencent.mm.vfs.w6.o(path);
                            kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
                            String str3 = strS + strR + System.currentTimeMillis() + '.' + strO;
                            h0Var2.f292782d = str3;
                            if (com.tencent.mm.vfs.w6.k(str3) || com.tencent.mm.vfs.w6.e((String) h0Var2.f292782d)) {
                                x.k0((String) h0Var2.f292782d, new av.f(h0Var2, h0Var));
                                if (!map.containsKey(gVar.aa(imageUrl)) && map.size() < 3) {
                                    m2.j("MicroMsg.BizPicWaterMarkService", "writeWaterMark add cache path", null);
                                    map.put(gVar.aa(imageUrl), h0Var2.f292782d);
                                    Set set4 = gVar.f9419h;
                                    if (set4 != null) {
                                        set4.add(h0Var2.f292782d);
                                    }
                                    ((r4) ((n) gVar.f9420i).getValue()).B("key_biz_water_mark_path_cache", gVar.f9419h);
                                }
                                path = (String) h0Var2.f292782d;
                            } else {
                                m2.e("MicroMsg.BizPicWaterMarkService", "createNewFile failed", null);
                            }
                        }
                    } catch (OutOfMemoryError e16) {
                        m2.e("MicroMsg.BizPicWaterMarkService", "decodeFile oom " + e16, null);
                    }
                }
            }
            zArr[0] = true;
            r3 r3Var = r3VarArr[0];
            if (r3Var != null && r3Var.isShowing()) {
                r3Var.dismiss();
            }
            ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.47.1

                /* renamed from: d */
                public final /* synthetic */ String f162431d;

                public AnonymousClass1(String path2) {
                    str = path2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    WatermarkCallback watermarkCallback = watermarkCallback;
                    if (watermarkCallback != null) {
                        watermarkCallback.a(str);
                    }
                }
            });
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$48 */
    /* loaded from: classes6.dex */
    class AnonymousClass48 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ boolean[] f162433d;

        /* renamed from: e */
        public final /* synthetic */ r3[] f162434e;

        public AnonymousClass48(boolean[] zArr, r3[] r3VarArr) {
            zArr = zArr;
            r3VarArr = r3VarArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (zArr[0]) {
                return;
            }
            vk4.h hVar = vk4.h.f384002a;
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            String string = gestureGalleryUI.getContext().getString(R.string.zq);
            AppCompatActivity context = gestureGalleryUI.getContext();
            r3[] r3VarArr = r3VarArr;
            r3VarArr[0] = hVar.a(string, context, r3VarArr[0]);
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$5 */
    /* loaded from: classes3.dex */
    class AnonymousClass5 implements MenuItem.OnMenuItemClickListener {
        public AnonymousClass5() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) throws IOException {
            GestureGalleryUI.this.r7();
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$6 */
    class AnonymousClass6 implements m4 {
        public AnonymousClass6() {
        }

        @Override // com.tencent.mm.ui.tools.m4
        public void a() throws IOException {
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            if (!gestureGalleryUI.l7(gestureGalleryUI.f162292h2)) {
                if (gestureGalleryUI.Y.f162485d != 1) {
                    gestureGalleryUI.r7();
                }
            } else {
                if (!gestureGalleryUI.f162297l1) {
                    gestureGalleryUI.f162313r1.setVisibility(0);
                } else {
                    gestureGalleryUI.f162313r1.setVisibility(8);
                }
                gestureGalleryUI.f162297l1 = !gestureGalleryUI.f162297l1;
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$7 */
    class AnonymousClass7 implements j4 {
        public AnonymousClass7() {
        }

        @Override // com.tencent.mm.ui.tools.j4
        public void a() {
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            if (gestureGalleryUI.Y.f162485d == 1 || gestureGalleryUI.f162336y1) {
                return;
            }
            gestureGalleryUI.i7();
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$8 */
    /* loaded from: classes6.dex */
    class AnonymousClass8 implements View.OnClickListener {
        public AnonymousClass8() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws JSONException {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            boolean zEquals = view.getTag().equals(1);
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            if (zEquals) {
                GestureGalleryUI.K6(gestureGalleryUI, 1);
            } else {
                GestureGalleryUI.L6(gestureGalleryUI, 16);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$9 */
    class AnonymousClass9 implements ViewTreeObserver.OnPreDrawListener {
        public AnonymousClass9() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            gestureGalleryUI.f162287f.getViewTreeObserver().removeOnPreDrawListener(this);
            gestureGalleryUI.L.c(gestureGalleryUI.f162287f, null, null);
            if (!gestureGalleryUI.I) {
                return true;
            }
            gestureGalleryUI.f162287f.setGalleryScaleListener(gestureGalleryUI.new AnonymousClass11());
            return true;
        }
    }

    /* loaded from: classes8.dex */
    public enum DownloadVideoScene {
        SHARE_TO_FRIEND,
        SAVE_LOCAL
    }

    public class ImageAdapter extends BaseAdapter {

        /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$ImageAdapter$1 */
        class AnonymousClass1 implements View.OnLongClickListener {
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$ImageAdapter$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
                GestureGalleryUI.this.i7();
                ie0.a.i(true, this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$ImageAdapter$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                return true;
            }
        }

        /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$ImageAdapter$2 */
        class AnonymousClass2 implements be0.b {

            /* renamed from: a */
            public final /* synthetic */ ViewHolder f162446a;

            public AnonymousClass2(ImageAdapter imageAdapter, ViewHolder viewHolder) {
                viewHolder = viewHolder;
            }

            @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
            public void onImageLoadError(ImageDecodeResult imageDecodeResult) {
            }

            @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
            public void onImageLoaded(Bitmap bitmap) {
                viewHolder.f162459j.setVisibility(8);
            }

            @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
            public void onPreviewLoadError(ImageDecodeResult imageDecodeResult) {
            }

            @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
            public void onPreviewLoaded() {
            }

            @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
            public void onPreviewReleased() {
            }

            @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
            public void onReady() {
            }

            @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
            public void onTileLoadError(ImageDecodeResult imageDecodeResult) {
            }
        }

        /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$ImageAdapter$3 */
        class AnonymousClass3 implements View.OnClickListener {

            /* renamed from: d */
            public final /* synthetic */ String f162447d;

            /* renamed from: e */
            public final /* synthetic */ int f162448e;

            public AnonymousClass3(String str, int i16) {
                str = str;
                i = i16;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$ImageAdapter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                int i16 = i;
                Integer numValueOf = Integer.valueOf(i16);
                String str = str;
                m2.j("MicroMsg.GestureGalleryUI", "click viewOriginImagebtn downloadUrl:%s, position:%d", str, numValueOf);
                ImageAdapter imageAdapter = ImageAdapter.this;
                GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                gestureGalleryUI.f162293i.c(str, gestureGalleryUI.f162288f2, i16, gestureGalleryUI.f162309q);
                imageAdapter.notifyDataSetChanged();
                ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$ImageAdapter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        }

        public class ViewHolder {

            /* renamed from: a */
            public ProgressBar f162450a;

            /* renamed from: b */
            public MMAnimateView f162451b;

            /* renamed from: c */
            public ImageView f162452c;

            /* renamed from: d */
            public View f162453d;

            /* renamed from: e */
            public VideoView f162454e;

            /* renamed from: f */
            public ImageView f162455f;

            /* renamed from: g */
            public View f162456g;

            /* renamed from: h */
            public TextView f162457h;

            /* renamed from: i */
            public MMProgressLoading f162458i;

            /* renamed from: j */
            public MultiTouchImageView f162459j;

            /* renamed from: k */
            public WxImageView f162460k;

            /* renamed from: l */
            public Button f162461l;

            public ViewHolder(ImageAdapter imageAdapter) {
            }
        }

        public ImageAdapter(Context context) {
        }

        public Bitmap a(String str) {
            if (str == null) {
                return null;
            }
            m2.j("MicroMsg.GestureGalleryUI", str, null);
            Bitmap bitmapE = vu0.a.b().e(str + "_" + com.tencent.mm.vfs.w6.l(str));
            if (bitmapE != null && !bitmapE.isRecycled()) {
                return bitmapE;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            ArrayList arrayList = new ArrayList();
            arrayList.add(options);
            arrayList.add(str);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$ImageAdapter", "extractBitmap", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile((String) arrayList.get(0), (BitmapFactory.Options) arrayList.get(1));
            ie0.a.e(obj, bitmapDecodeFile, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$ImageAdapter", "extractBitmap", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            m2.j("MicroMsg.GestureGalleryUI", String.valueOf(options.outWidth) + ", " + String.valueOf(options.outHeight), null);
            if (bitmapDecodeFile != null) {
                m2.j("MicroMsg.GestureGalleryUI", "recycle bitmap:%s", bitmapDecodeFile.toString());
                bitmapDecodeFile.recycle();
            }
            Bitmap bitmapD0 = x.d0(str);
            if (bitmapD0 == null && MMNativeJpeg.IsJpegFile(str) && MMNativeJpeg.isProgressive(str)) {
                bitmapD0 = MMNativeJpeg.decodeAsBitmap(str);
                Object[] objArr = new Object[1];
                objArr[0] = Boolean.valueOf(bitmapD0 == null);
                m2.j("MicroMsg.GestureGalleryUI", "Progressive jpeg, result isNull:%b", objArr);
            }
            if (bitmapD0 == null) {
                m2.e("MicroMsg.GestureGalleryUI", "getSuitableBmp fail, temBmp is null, filePath = ".concat(str), null);
                return null;
            }
            vu0.a.b().o(str + "_" + com.tencent.mm.vfs.w6.l(str), bitmapD0);
            return bitmapD0;
        }

        public View c() {
            MMGestureGallery mMGestureGallery = GestureGalleryUI.this.f162287f;
            if (mMGestureGallery != null) {
                return mMGestureGallery.getSelectedView();
            }
            return null;
        }

        public void d(MultiTouchImageView multiTouchImageView, Bitmap bitmap, boolean z16) {
            if (bitmap == null) {
                return;
            }
            if (z16) {
                multiTouchImageView.setEnabled(false);
            } else {
                multiTouchImageView.setEnabled(true);
            }
            multiTouchImageView.setEnableHorLongBmpMode(false);
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            multiTouchImageView.f186055o = width;
            multiTouchImageView.f186056p = height;
            multiTouchImageView.setImageBitmap(bitmap);
            multiTouchImageView.setVisibility(0);
        }

        public void f(WxImageView wxImageView, String str) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            Bitmap bitmapD = com.tencent.mm.graphics.e.d(str, options);
            if (bitmapD != null) {
                bitmapD.recycle();
            }
            wxImageView.setVisibility(0);
            wxImageView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.ImageAdapter.1
                public AnonymousClass1() {
                }

                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$ImageAdapter$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
                    GestureGalleryUI.this.i7();
                    ie0.a.i(true, this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$ImageAdapter$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                    return true;
                }
            });
            wxImageView.setOrientation(com.tencent.mm.sdk.platformtools.l.a(str));
            int i16 = options.outWidth;
            int i17 = options.outHeight;
            wxImageView.f64221h = i16;
            wxImageView.f64222i = i17;
            wxImageView.i();
            wxImageView.t(str, null);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
            gestureGalleryUI.f162282b2.size();
            return gestureGalleryUI.f162282b2.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i16) {
            return Integer.valueOf(i16);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i16) {
            return i16;
        }

        /* JADX WARN: Removed duplicated region for block: B:232:0x021e  */
        /* JADX WARN: Removed duplicated region for block: B:252:0x0341 A[ADDED_TO_REGION, Catch: Exception -> 0x048c, REMOVE, TryCatch #0 {Exception -> 0x048c, blocks: (B:237:0x02fd, B:239:0x0308, B:241:0x0311, B:254:0x0346, B:257:0x034c, B:260:0x0354, B:263:0x035a, B:265:0x0360, B:267:0x0368, B:286:0x03b2, B:288:0x03b8, B:290:0x03bc, B:292:0x03c0, B:296:0x03e9, B:299:0x0409, B:301:0x040f, B:304:0x0421, B:306:0x0427, B:308:0x0448, B:310:0x044e, B:312:0x0464, B:314:0x046e, B:316:0x0472, B:317:0x047e, B:318:0x0484, B:274:0x0378, B:276:0x039b, B:278:0x03a1, B:245:0x031e, B:247:0x0322, B:249:0x032a, B:251:0x033c, B:252:0x0341, B:293:0x03c3), top: B:323:0x02fd, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:256:0x034a A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:263:0x035a A[Catch: Exception -> 0x048c, TryCatch #0 {Exception -> 0x048c, blocks: (B:237:0x02fd, B:239:0x0308, B:241:0x0311, B:254:0x0346, B:257:0x034c, B:260:0x0354, B:263:0x035a, B:265:0x0360, B:267:0x0368, B:286:0x03b2, B:288:0x03b8, B:290:0x03bc, B:292:0x03c0, B:296:0x03e9, B:299:0x0409, B:301:0x040f, B:304:0x0421, B:306:0x0427, B:308:0x0448, B:310:0x044e, B:312:0x0464, B:314:0x046e, B:316:0x0472, B:317:0x047e, B:318:0x0484, B:274:0x0378, B:276:0x039b, B:278:0x03a1, B:245:0x031e, B:247:0x0322, B:249:0x032a, B:251:0x033c, B:252:0x0341, B:293:0x03c3), top: B:323:0x02fd, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:270:0x0370  */
        /* JADX WARN: Removed duplicated region for block: B:272:0x0373  */
        /* JADX WARN: Removed duplicated region for block: B:285:0x03b0  */
        /* JADX WARN: Removed duplicated region for block: B:297:0x0405 A[PHI: r17
  0x0405: PHI (r17v3 boolean) = (r17v4 boolean), (r17v4 boolean), (r17v8 boolean) binds: [B:287:0x03b6, B:289:0x03ba, B:283:0x03ad] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:298:0x0407 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:302:0x041d  */
        /* JADX WARN: Removed duplicated region for block: B:307:0x0446  */
        /* JADX WARN: Removed duplicated region for block: B:311:0x0462  */
        /* JADX WARN: Removed duplicated region for block: B:312:0x0464 A[Catch: Exception -> 0x048c, TryCatch #0 {Exception -> 0x048c, blocks: (B:237:0x02fd, B:239:0x0308, B:241:0x0311, B:254:0x0346, B:257:0x034c, B:260:0x0354, B:263:0x035a, B:265:0x0360, B:267:0x0368, B:286:0x03b2, B:288:0x03b8, B:290:0x03bc, B:292:0x03c0, B:296:0x03e9, B:299:0x0409, B:301:0x040f, B:304:0x0421, B:306:0x0427, B:308:0x0448, B:310:0x044e, B:312:0x0464, B:314:0x046e, B:316:0x0472, B:317:0x047e, B:318:0x0484, B:274:0x0378, B:276:0x039b, B:278:0x03a1, B:245:0x031e, B:247:0x0322, B:249:0x032a, B:251:0x033c, B:252:0x0341, B:293:0x03c3), top: B:323:0x02fd, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:318:0x0484 A[Catch: Exception -> 0x048c, TRY_LEAVE, TryCatch #0 {Exception -> 0x048c, blocks: (B:237:0x02fd, B:239:0x0308, B:241:0x0311, B:254:0x0346, B:257:0x034c, B:260:0x0354, B:263:0x035a, B:265:0x0360, B:267:0x0368, B:286:0x03b2, B:288:0x03b8, B:290:0x03bc, B:292:0x03c0, B:296:0x03e9, B:299:0x0409, B:301:0x040f, B:304:0x0421, B:306:0x0427, B:308:0x0448, B:310:0x044e, B:312:0x0464, B:314:0x046e, B:316:0x0472, B:317:0x047e, B:318:0x0484, B:274:0x0378, B:276:0x039b, B:278:0x03a1, B:245:0x031e, B:247:0x0322, B:249:0x032a, B:251:0x033c, B:252:0x0341, B:293:0x03c3), top: B:323:0x02fd, inners: #1 }] */
        @Override // android.widget.Adapter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public android.view.View getView(int r23, android.view.View r24, android.view.ViewGroup r25) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 1259
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.ImageAdapter.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
        }
    }

    public class PlayProgressTask implements Runnable {

        /* renamed from: d */
        public boolean f162462d = true;

        public PlayProgressTask(AnonymousClass1 anonymousClass1) {
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            m2.j("MicroMsg.GestureGalleryUI", "start run play progress task", null);
            while (!this.f162462d) {
                try {
                    GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                    PlayerState playerState = gestureGalleryUI.f162325v1;
                    if ((playerState == PlayerState.Start || playerState == PlayerState.Prepared || playerState == PlayerState.Resume) && gestureGalleryUI.f162335y0 != null) {
                        gestureGalleryUI.f162316s1.post(new Runnable() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.44
                            public AnonymousClass44() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                GestureGalleryUI gestureGalleryUI2 = GestureGalleryUI.this;
                                gestureGalleryUI2.f162316s1.a(gestureGalleryUI2.f162335y0.f162454e.getCurrentPosition() / 1000);
                            }
                        });
                    }
                } catch (Exception e16) {
                    m2.e("MicroMsg.GestureGalleryUI", "PlayProgressTask run exception:" + e16.getMessage(), null);
                }
                try {
                    Thread.sleep(200L);
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    public enum PlayerState {
        Idle,
        Prepared,
        Start,
        Resume,
        Paused,
        Complete,
        Stop,
        Error
    }

    /* loaded from: classes6.dex */
    public interface WatermarkCallback {
        void a(String str);
    }

    public GestureGalleryUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f162281a2 = new IListener<CloseImagePreviewEvent>(b0Var) { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.3
            public AnonymousClass3(y b0Var2) {
                super(b0Var2);
                this.__eventId = 105104325;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                GestureGalleryUI.this.finish();
                return false;
            }
        };
        this.f162282b2 = new ArrayList();
        this.f162283c2 = new ArrayList();
        this.f162284d2 = new ArrayList();
        this.f162286e2 = new ArrayList();
        this.f162288f2 = 0;
        this.f162290g2 = false;
        this.f162292h2 = -1;
        this.f162294i2 = -1;
        this.f162295j2 = null;
        this.f162296k2 = null;
        this.f162298l2 = false;
        this.f162300m2 = false;
        this.f162302n2 = 1.0f;
        this.f162304o2 = 0;
        this.f162308p2 = 0;
        this.f162311q2 = false;
        this.f162314r2 = new AdapterView.OnItemSelectedListener() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.30

            /* renamed from: d */
            public VideoView f162404d;

            public AnonymousClass30() {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView v16, View v17, int v18, long v19) throws JSONException {
                /*
                    Method dump skipped, instructions count: 850
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.AnonymousClass30.onItemSelected(android.widget.AdapterView, android.view.View, int, long):void");
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView adapterView) {
            }
        };
        this.f162317s2 = -1;
        this.f162320t2 = new IListener<RecogQBarOfImageFileResultEvent>(b0Var2) { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.31
            public AnonymousClass31(y b0Var2) {
                super(b0Var2);
                this.__eventId = 812146647;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
                if (recogQBarOfImageFileResultEvent == null) {
                    m2.e("MicroMsg.GestureGalleryUI", "RecogQBarOfImageFileResultEvent is null.", null);
                } else if (recogQBarOfImageFileResultEvent.f52010g.f212846a.equals(GestureGalleryUI.this.B)) {
                    GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                    int i16 = GestureGalleryUI.f162279y2;
                    gestureGalleryUI.getClass();
                    ArrayList arrayListA = i6.f181266a.a(recogQBarOfImageFileResultEvent);
                    if (gestureGalleryUI.f162332x1 || gestureGalleryUI.f162312r) {
                        ArrayList arrayList = new ArrayList();
                        boolean zN = ((f0) ((u) rg0.j1.s(u.class))).n(gestureGalleryUI.f162296k2);
                        Bundle bundleExtra = gestureGalleryUI.getIntent().getBundleExtra("_stat_obj");
                        Iterator it = arrayListA.iterator();
                        while (it.hasNext()) {
                            ImageQBarDataBean imageQBarDataBean = (ImageQBarDataBean) it.next();
                            if (com.tencent.mm.plugin.scanner.y0.c(imageQBarDataBean.f149282e, imageQBarDataBean.f149281d, zN, gestureGalleryUI.f162315s)) {
                                arrayList.add(imageQBarDataBean);
                                gestureGalleryUI.q7(true, imageQBarDataBean.f149282e, imageQBarDataBean.f149281d, false, bundleExtra);
                            } else {
                                gestureGalleryUI.q7(false, imageQBarDataBean.f149282e, imageQBarDataBean.f149281d, false, bundleExtra);
                            }
                        }
                        arrayListA = arrayList;
                    }
                    gestureGalleryUI.f162337z = arrayListA;
                    m2.j("MicroMsg.GestureGalleryUI", "recog result size: " + GestureGalleryUI.this.f162337z.size(), null);
                    GestureGalleryUI.this.A1 = Long.valueOf(System.currentTimeMillis());
                    GestureGalleryUI.this.B1 = Long.valueOf(System.currentTimeMillis() - GestureGalleryUI.this.C1.longValue());
                    if (GestureGalleryUI.this.f162337z.size() != 0) {
                        GestureGalleryUI.this.B = null;
                        if (x8.L0(GestureGalleryUI.this.f162337z)) {
                            GestureGalleryUI.this.A = null;
                        } else {
                            i1 i1Var = GestureGalleryUI.this.f162330x;
                            if ((i1Var != null && i1Var.i()) || GestureGalleryUI.this.f162331x0) {
                                GestureGalleryUI.this.x7();
                            }
                            ImageQBarDataBean imageQBarDataBeanH7 = GestureGalleryUI.this.h7();
                            if (imageQBarDataBeanH7 != null) {
                                GestureGalleryUI gestureGalleryUI2 = GestureGalleryUI.this;
                                gestureGalleryUI2.A = imageQBarDataBeanH7;
                                ((ScanCodeSheetItemLogic) gestureGalleryUI2.W).i(imageQBarDataBeanH7.f149282e, GestureGalleryUI.U6(gestureGalleryUI2, imageQBarDataBeanH7.f149281d));
                            } else if (GestureGalleryUI.this.f162337z.size() == 1) {
                                GestureGalleryUI gestureGalleryUI3 = GestureGalleryUI.this;
                                gestureGalleryUI3.A = (ImageQBarDataBean) gestureGalleryUI3.f162337z.get(0);
                                GestureGalleryUI gestureGalleryUI4 = GestureGalleryUI.this;
                                g2 g2Var = gestureGalleryUI4.W;
                                ImageQBarDataBean imageQBarDataBean2 = gestureGalleryUI4.A;
                                ((ScanCodeSheetItemLogic) g2Var).i(imageQBarDataBean2.f149282e, GestureGalleryUI.U6(gestureGalleryUI4, imageQBarDataBean2.f149281d));
                            } else {
                                GestureGalleryUI.this.A = null;
                            }
                        }
                    }
                } else {
                    m2.e("MicroMsg.GestureGalleryUI", "not same filepath", null);
                }
                return false;
            }
        };
        this.f162323u2 = new IListener<NotifyDealQBarStrResultEvent>(b0Var2) { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.32
            public AnonymousClass32(y b0Var2) {
                super(b0Var2);
                this.__eventId = 1280295539;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ImageQBarDataBean imageQBarDataBean;
                NotifyDealQBarStrResultEvent notifyDealQBarStrResultEvent = (NotifyDealQBarStrResultEvent) iEvent;
                if (notifyDealQBarStrResultEvent == null) {
                    m2.e("MicroMsg.GestureGalleryUI", "NotifyDealQBarStrResultEvent is null.", null);
                    return false;
                }
                kl klVar = notifyDealQBarStrResultEvent.f51885g;
                m2.j("MicroMsg.GestureGalleryUI", "notify Event: %d", Integer.valueOf(klVar.f213423c));
                Activity activity = klVar.f213422b;
                GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                if (activity != gestureGalleryUI || (imageQBarDataBean = gestureGalleryUI.A) == null || !klVar.f213421a.equals(imageQBarDataBean.f149281d)) {
                    m2.e("MicroMsg.GestureGalleryUI", "not the same", null);
                    return false;
                }
                if (klVar.f213423c != 3) {
                    return false;
                }
                gestureGalleryUI.finish();
                return false;
            }
        };
    }

    public static void K6(GestureGalleryUI gestureGalleryUI, int i16) throws JSONException {
        ArrayList arrayList = gestureGalleryUI.X1;
        CircleSearchInfo circleSearchInfo = (arrayList == null || gestureGalleryUI.f162292h2 >= arrayList.size()) ? null : (CircleSearchInfo) gestureGalleryUI.X1.get(gestureGalleryUI.f162292h2);
        HashMap map = new HashMap();
        if (circleSearchInfo != null) {
            map.putAll(circleSearchInfo.b());
        }
        String mpImageUrl = (String) gestureGalleryUI.f162282b2.get(gestureGalleryUI.f162292h2);
        String mpSourceUrl = gestureGalleryUI.f162296k2;
        kotlin.jvm.internal.o.g(mpImageUrl, "mpImageUrl");
        kotlin.jvm.internal.o.g(mpSourceUrl, "mpSourceUrl");
        String string = new JSONObject(ph5.c1.j(new oh5.l("item_show_type", 0), new oh5.l("mp_image_url", mpImageUrl), new oh5.l("mp_source_url", mpSourceUrl))).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        map.put("reportInfoFor33399", string);
        int i17 = gestureGalleryUI.f162300m2 ? 8 : 7;
        map.put("imgPath", gestureGalleryUI.f162291h);
        map.put("imageUrl", gestureGalleryUI.f162282b2.get(gestureGalleryUI.f162292h2));
        map.put("sourceUrl", gestureGalleryUI.f162296k2);
        ((sb0.e) ((p0) n0.c(p0.class))).da(gestureGalleryUI.getContext(), i17, i16, map);
        if (circleSearchInfo == null || x8.K0(circleSearchInfo.f171461p)) {
            return;
        }
        ((sb0.a3) ((tb0.a1) n0.c(tb0.a1.class))).Ma(34875, circleSearchInfo.a(((sb0.e) ((p0) n0.c(p0.class))).f354297d, 3000));
    }

    public static void L6(GestureGalleryUI gestureGalleryUI, int i16) {
        String str = gestureGalleryUI.f162291h;
        if (str == null || str.equals("")) {
            return;
        }
        try {
            mh4.c1 c1Var = new mh4.c1();
            c1Var.f305043b = gestureGalleryUI.getContext();
            c1Var.f305048g = gestureGalleryUI.f162291h;
            c1Var.f305045d = i16;
            c1Var.f305050i = gestureGalleryUI.f162324v;
            c1Var.f305042a = gestureGalleryUI.f162327w;
            ((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) n0.c(mh4.t0.class))).Ma(c1Var);
        } catch (Exception e16) {
            m2.e("MicroMsg.GestureGalleryUI", "doSosAction fail, ex = ", e16);
        }
    }

    public static void M6(GestureGalleryUI gestureGalleryUI, int i16) {
        if (gestureGalleryUI.f162333x2 == null) {
            ((bo3.i) ((zm3.e) n0.c(zm3.e.class))).getClass();
            gestureGalleryUI.f162333x2 = new qn3.o();
        }
        ym3.d dVar = gestureGalleryUI.f162333x2;
        int i17 = (gestureGalleryUI.f162332x1 || gestureGalleryUI.f162312r) ? 6 : 5;
        String str = gestureGalleryUI.f162291h;
        ((qn3.o) dVar).a(i16, i17, (str == null || !((HashSet) gestureGalleryUI.H).contains(str)) ? 0 : 1);
    }

    public static void N6(final GestureGalleryUI gestureGalleryUI) {
        if (x8.K0(gestureGalleryUI.f162291h)) {
            m2.s("MicroMsg.GestureGalleryUI", "share image to friend fail, imgPath is null", null);
            return;
        }
        gestureGalleryUI.X6(1, null);
        int i16 = (gestureGalleryUI.f162312r || gestureGalleryUI.f162332x1) ? 6 : 5;
        if (!y1.c(gestureGalleryUI.f162291h)) {
            if (gestureGalleryUI.l7(gestureGalleryUI.f162292h2)) {
                m2.j("MicroMsg.GestureGalleryUI", "send video to friend", null);
                ot4.d.b(new Runnable() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$$c
                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        GestureGalleryUI gestureGalleryUI2 = this.f162342d;
                        String str = ((AppBrandMediaSource) ((ArrayList) gestureGalleryUI2.f162284d2).get(gestureGalleryUI2.f162292h2)).f64924d;
                        gestureGalleryUI2.b7(str, ya4.a.a(gestureGalleryUI2.getContext()).a(str).getAbsolutePath(), GestureGalleryUI.DownloadVideoScene.SHARE_TO_FRIEND);
                    }
                }, "");
                return;
            }
            bu0.h0 h0Var = gestureGalleryUI.T1;
            if (h0Var == null || !h0Var.f17846b || y1.c(gestureGalleryUI.f162291h)) {
                gestureGalleryUI.Z6(gestureGalleryUI.f162291h, i16);
                return;
            } else {
                gestureGalleryUI.c7(new WatermarkCallback() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.23

                    /* renamed from: a */
                    public final /* synthetic */ int f162388a;

                    public AnonymousClass23(int i162) {
                        i = i162;
                    }

                    @Override // com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.WatermarkCallback
                    public void a(String str) {
                        GestureGalleryUI gestureGalleryUI2 = GestureGalleryUI.this;
                        x.H0(x.T(gestureGalleryUI2.f162291h), str);
                        gestureGalleryUI2.Z6(str, i);
                    }
                });
                return;
            }
        }
        EmojiInfo emojiInfoN = ((cu1.h) ((gz.g) ((s) n0.c(s.class))).aa()).N(com.tencent.mm.vfs.w6.q(gestureGalleryUI.f162291h));
        if (emojiInfoN == null) {
            emojiInfoN = ((cu1.h) ((gz.g) ((s) n0.c(s.class))).aa()).N(((cu1.h) ((gz.g) ((s) n0.c(s.class))).aa()).I(a3.f181960a, gestureGalleryUI.f162291h));
        }
        long jL = emojiInfoN == null ? 0L : com.tencent.mm.vfs.w6.l(emojiInfoN.X0());
        String strX0 = emojiInfoN == null ? gestureGalleryUI.f162291h : emojiInfoN.X0();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        boolean z16 = (x.F(strX0, options) != null && options.outHeight > ho.c.c()) || options.outWidth > ho.c.c();
        if (jL > ho.c.a() || z16) {
            e1.x(gestureGalleryUI.getContext(), gestureGalleryUI.getString(R.string.k21), "", gestureGalleryUI.getString(R.string.apu), null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Retr_File_Name", emojiInfoN != null ? emojiInfoN.getMd5() : "");
        intent.putExtra("Retr_Msg_Type", 5);
        intent.putExtra("Retr_MsgImgScene", 1);
        intent.putExtra("from_scene_forward_to_wework", i162);
        intent.putExtra("content_type_forward_to_wework", 14);
        ((ur.d) ((v1) n0.c(v1.class))).f375172d.s(intent, gestureGalleryUI.getContext());
    }

    public static void O6(GestureGalleryUI gestureGalleryUI, int i16) {
        gestureGalleryUI.getClass();
        FTSSeachSimilarImgActionReportStruct fTSSeachSimilarImgActionReportStruct = new FTSSeachSimilarImgActionReportStruct();
        fTSSeachSimilarImgActionReportStruct.f53368d = 2L;
        fTSSeachSimilarImgActionReportStruct.f53372h = fTSSeachSimilarImgActionReportStruct.b("PicMD5", z2.a(gestureGalleryUI.f162306p0), true);
        fTSSeachSimilarImgActionReportStruct.f53373i = i16;
        fTSSeachSimilarImgActionReportStruct.f53369e = fTSSeachSimilarImgActionReportStruct.b("SessionId", "", true);
        fTSSeachSimilarImgActionReportStruct.f53371g = fTSSeachSimilarImgActionReportStruct.b("DocId", "", true);
        fTSSeachSimilarImgActionReportStruct.f53370f = fTSSeachSimilarImgActionReportStruct.b("SearchId", "", true);
        fTSSeachSimilarImgActionReportStruct.k();
    }

    public static void P6(final GestureGalleryUI gestureGalleryUI) {
        String str = gestureGalleryUI.f162291h;
        if (str == null || str.equals("")) {
            return;
        }
        ArrayList arrayList = gestureGalleryUI.f162337z;
        gestureGalleryUI.X6(2, (arrayList == null || arrayList.size() <= 0) ? null : (ImageQBarDataBean) gestureGalleryUI.f162337z.get(0));
        if (!n8.b().F()) {
            u7.k(gestureGalleryUI, null);
            return;
        }
        if (gestureGalleryUI.l7(gestureGalleryUI.f162292h2)) {
            m2.j("MicroMsg.GestureGalleryUI", "save video to album", null);
            ot4.d.b(new Runnable() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$$f
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    GestureGalleryUI gestureGalleryUI2 = this.f162347d;
                    String str2 = ((AppBrandMediaSource) ((ArrayList) gestureGalleryUI2.f162284d2).get(gestureGalleryUI2.f162292h2)).f64924d;
                    gestureGalleryUI2.b7(str2, ya4.a.a(gestureGalleryUI2.getContext()).a(str2).getAbsolutePath(), GestureGalleryUI.DownloadVideoScene.SAVE_LOCAL);
                }
            }, "");
            return;
        }
        bu0.h0 h0Var = gestureGalleryUI.T1;
        if (h0Var != null && h0Var.f17846b && !y1.c(gestureGalleryUI.f162291h)) {
            gestureGalleryUI.c7(new WatermarkCallback() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.26

                /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$26$1 */
                class AnonymousClass1 implements a0 {
                    public AnonymousClass1() {
                    }

                    @Override // n70.a0
                    public void a(String str2, String str22) {
                        AnonymousClass26 anonymousClass26 = AnonymousClass26.this;
                        x.H0(x.T(GestureGalleryUI.this.f162291h), str22);
                        GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                        co.a.makeText(gestureGalleryUI, gestureGalleryUI.getString(R.string.g00, str22), 1).show();
                    }

                    @Override // n70.a0
                    public void b(String str2, String str22) {
                        GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                        co.a.makeText(gestureGalleryUI, gestureGalleryUI.getString(R.string.i87), 1).show();
                    }
                }

                public AnonymousClass26() {
                }

                @Override // com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.WatermarkCallback
                public void a(String str2) {
                    b0 b0Var = (b0) n0.c(b0.class);
                    ((m70.g) b0Var).aa(GestureGalleryUI.this, str2, new a0() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.26.1
                        public AnonymousClass1() {
                        }

                        @Override // n70.a0
                        public void a(String str22, String str222) {
                            AnonymousClass26 anonymousClass26 = AnonymousClass26.this;
                            x.H0(x.T(GestureGalleryUI.this.f162291h), str222);
                            GestureGalleryUI gestureGalleryUI2 = GestureGalleryUI.this;
                            co.a.makeText(gestureGalleryUI2, gestureGalleryUI2.getString(R.string.g00, str222), 1).show();
                        }

                        @Override // n70.a0
                        public void b(String str22, String str222) {
                            GestureGalleryUI gestureGalleryUI2 = GestureGalleryUI.this;
                            co.a.makeText(gestureGalleryUI2, gestureGalleryUI2.getString(R.string.i87), 1).show();
                        }
                    });
                }
            });
            return;
        }
        o oVar = (o) n0.c(o.class);
        String str2 = gestureGalleryUI.f162291h;
        ((i70.e) oVar).getClass();
        g7.a(str2, gestureGalleryUI);
    }

    public static void Q6(GestureGalleryUI gestureGalleryUI) {
        gestureGalleryUI.X6(3, null);
        if (gestureGalleryUI.l7(gestureGalleryUI.f162292h2)) {
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            String strC = ((AppBrandMediaSource) ((ArrayList) gestureGalleryUI.f162284d2).get(gestureGalleryUI.f162292h2)).f64926f;
            if (!com.tencent.mm.vfs.w6.k(strC)) {
                strC = gestureGalleryUI.f162293i.c(strC, gestureGalleryUI.f162288f2, gestureGalleryUI.f162292h2, gestureGalleryUI.f162309q);
            }
            x1.h(doFavoriteEvent, 1, gestureGalleryUI.f162291h, strC, 0, "", "", true);
            d4 d4Var = doFavoriteEvent.f51437g;
            d4Var.f212565i = gestureGalleryUI;
            d4Var.f212569m = 32;
            doFavoriteEvent.e();
            return;
        }
        bu0.h0 h0Var = gestureGalleryUI.T1;
        if (h0Var != null && h0Var.f17846b && !y1.c(gestureGalleryUI.f162291h)) {
            gestureGalleryUI.c7(new WatermarkCallback() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.22
                public AnonymousClass22() {
                }

                @Override // com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.WatermarkCallback
                public void a(String str) {
                    GestureGalleryUI gestureGalleryUI2 = GestureGalleryUI.this;
                    x.H0(x.T(gestureGalleryUI2.f162291h), str);
                    DoFavoriteEvent doFavoriteEvent2 = new DoFavoriteEvent();
                    x1.g(doFavoriteEvent2, 1, str);
                    d4 d4Var2 = doFavoriteEvent2.f51437g;
                    d4Var2.f212565i = gestureGalleryUI2;
                    d4Var2.f212569m = 32;
                    doFavoriteEvent2.e();
                }
            });
            return;
        }
        String str = gestureGalleryUI.f162291h;
        DoFavoriteEvent doFavoriteEvent2 = new DoFavoriteEvent();
        x1.g(doFavoriteEvent2, 1, str);
        d4 d4Var2 = doFavoriteEvent2.f51437g;
        d4Var2.f212565i = gestureGalleryUI;
        d4Var2.f212569m = 32;
        doFavoriteEvent2.e();
    }

    public static void R6(GestureGalleryUI gestureGalleryUI) throws Resources.NotFoundException {
        Bundle bundleExtra = gestureGalleryUI.getIntent().getBundleExtra("_stat_obj");
        m2.j("MicroMsg.GestureGalleryUI", "request deal QBAR string", null);
        i1 i1Var = gestureGalleryUI.f162330x;
        if (i1Var != null && i1Var.i()) {
            gestureGalleryUI.f162330x.t();
        }
        if (gestureGalleryUI.f162337z.size() > 0) {
            com.tencent.mm.plugin.scanner.b0.b(gestureGalleryUI, gestureGalleryUI.f162285e.c(), gestureGalleryUI.f162337z, 0, new com.tencent.mm.plugin.scanner.a0() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.27

                /* renamed from: a */
                public final /* synthetic */ Bundle f162397a;

                /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$27$1 */
                class AnonymousClass1 implements e0 {
                    public AnonymousClass1() {
                    }

                    @Override // com.tencent.mm.plugin.scanner.e0
                    public void a(ArrayList arrayList4, ImageQBarDataBean imageQBarDataBean, boolean z16) {
                        AnonymousClass27 anonymousClass27 = AnonymousClass27.this;
                        GestureGalleryUI gestureGalleryUI2 = GestureGalleryUI.this;
                        gestureGalleryUI2.A = null;
                        GestureGalleryUI.S6(gestureGalleryUI2, imageQBarDataBean, bundle);
                        c0.f149383a.b(GestureGalleryUI.this.A1.longValue(), z16 ? 1 : 2, arrayList4, imageQBarDataBean, GestureGalleryUI.this.B1.longValue(), 1, GestureGalleryUI.this.e7());
                    }

                    @Override // com.tencent.mm.plugin.scanner.e0
                    public void b(ArrayList arrayList4) {
                        AnonymousClass27 anonymousClass27 = AnonymousClass27.this;
                        GestureGalleryUI gestureGalleryUI2 = GestureGalleryUI.this;
                        gestureGalleryUI2.A = null;
                        c0.f149383a.b(gestureGalleryUI2.A1.longValue(), 3, arrayList4, null, GestureGalleryUI.this.B1.longValue(), 1, GestureGalleryUI.this.e7());
                    }
                }

                public AnonymousClass27(Bundle bundleExtra2) {
                    bundle = bundleExtra2;
                }

                @Override // com.tencent.mm.plugin.scanner.a0
                public void a(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
                    GestureGalleryUI gestureGalleryUI2 = GestureGalleryUI.this;
                    MultiCodeMaskView multiCodeMaskView = gestureGalleryUI2.f162338z1;
                    if (multiCodeMaskView != null) {
                        multiCodeMaskView.c(gestureGalleryUI2.e7(), arrayList3, arrayList, arrayList2, gestureGalleryUI2.f162287f.getMeasuredHeight());
                        gestureGalleryUI2.f162338z1.setMMultiCodeMaskViewListener(new e0() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.27.1
                            public AnonymousClass1() {
                            }

                            @Override // com.tencent.mm.plugin.scanner.e0
                            public void a(ArrayList arrayList4, ImageQBarDataBean imageQBarDataBean, boolean z16) {
                                AnonymousClass27 anonymousClass27 = AnonymousClass27.this;
                                GestureGalleryUI gestureGalleryUI22 = GestureGalleryUI.this;
                                gestureGalleryUI22.A = null;
                                GestureGalleryUI.S6(gestureGalleryUI22, imageQBarDataBean, bundle);
                                c0.f149383a.b(GestureGalleryUI.this.A1.longValue(), z16 ? 1 : 2, arrayList4, imageQBarDataBean, GestureGalleryUI.this.B1.longValue(), 1, GestureGalleryUI.this.e7());
                            }

                            @Override // com.tencent.mm.plugin.scanner.e0
                            public void b(ArrayList arrayList4) {
                                AnonymousClass27 anonymousClass27 = AnonymousClass27.this;
                                GestureGalleryUI gestureGalleryUI22 = GestureGalleryUI.this;
                                gestureGalleryUI22.A = null;
                                c0.f149383a.b(gestureGalleryUI22.A1.longValue(), 3, arrayList4, null, GestureGalleryUI.this.B1.longValue(), 1, GestureGalleryUI.this.e7());
                            }
                        });
                        if (arrayList.size() > 1) {
                            c0.f149383a.b(gestureGalleryUI2.A1.longValue(), 11, arrayList3, null, gestureGalleryUI2.B1.longValue(), 1, gestureGalleryUI2.e7());
                        }
                        GestureGalleryUI.T6(gestureGalleryUI2, arrayList.size());
                    }
                }

                @Override // com.tencent.mm.plugin.scanner.a0
                public void b(ImageQBarDataBean imageQBarDataBean, ArrayList arrayList) {
                    GestureGalleryUI gestureGalleryUI2 = GestureGalleryUI.this;
                    gestureGalleryUI2.A = null;
                    GestureGalleryUI.S6(gestureGalleryUI2, imageQBarDataBean, bundle);
                    GestureGalleryUI.T6(gestureGalleryUI2, 0);
                    c0.f149383a.b(gestureGalleryUI2.A1.longValue(), 1, arrayList, imageQBarDataBean, gestureGalleryUI2.B1.longValue(), 1, gestureGalleryUI2.e7());
                }
            });
        }
    }

    public static void S6(GestureGalleryUI gestureGalleryUI, ImageQBarDataBean imageQBarDataBean, Bundle bundle) {
        Bundle bundle2;
        gestureGalleryUI.X6(4, imageQBarDataBean);
        DealQBarStrEvent dealQBarStrEvent = new DealQBarStrEvent();
        s3 s3Var = dealQBarStrEvent.f51426g;
        s3Var.f214054b = gestureGalleryUI;
        s3Var.f214053a = imageQBarDataBean.f149281d;
        s3Var.f214055c = imageQBarDataBean.f149282e;
        s3Var.f214056d = imageQBarDataBean.f149283f;
        s3Var.f214065m = imageQBarDataBean.f149289o;
        int i16 = gestureGalleryUI.C;
        if (44 == i16) {
            s3Var.f214061i = i16;
        } else {
            s3Var.f214061i = 40;
        }
        s3Var.f214064l = bundle;
        s3Var.f214071s = imageQBarDataBean.f149288n;
        s3Var.f214070r = imageQBarDataBean.f149287m;
        s3Var.f214069q = imageQBarDataBean.f149292r;
        if (bundle == null) {
            m2.j("MicroMsg.GestureGalleryUI", "addStatInfo4AppBrand, statObj is null", null);
            bundle2 = new Bundle();
            s3Var.f214064l = bundle2;
        } else {
            bundle2 = bundle;
        }
        if (gestureGalleryUI.f162332x1 || gestureGalleryUI.f162312r) {
            m2.j("MicroMsg.GestureGalleryUI", "addStatInfo4AppBrand, from app brand", null);
            bundle2.putInt("LaunchCodeScene_ScanScene", 5);
        } else {
            m2.j("MicroMsg.GestureGalleryUI", "addStatInfo4AppBrand, from h5", null);
            bundle2.putInt("LaunchCodeScene_ScanScene", 3);
        }
        if (gestureGalleryUI.f162312r || gestureGalleryUI.f162332x1) {
            yb4 yb4Var = new yb4();
            Bundle bundle3 = s3Var.f214064l;
            if (bundle3 != null) {
                yb4Var.f415084d = bundle3.getString("stat_app_id");
            }
            yb4Var.f415085e = gestureGalleryUI.getIntent().getIntExtra("wxaScene", 0);
            ((d2) ((i2) n0.c(i2.class))).da(dealQBarStrEvent, 0, yb4Var);
        } else if (gestureGalleryUI.f162299m) {
            try {
                tk3 tk3Var = new tk3();
                tk3Var.f410823d = qj4.b.c(gestureGalleryUI.f162296k2);
                d2 d2Var = (d2) ((i2) n0.c(i2.class));
                d2Var.getClass();
                d2Var.aa(dealQBarStrEvent);
                s3Var.f214068p.f408079d.f405726i = tk3Var;
            } catch (Exception e16) {
                m2.n("MicroMsg.GestureGalleryUI", e16, "addDealQBarStrExtraInfo exception", new Object[0]);
            }
        }
        dealQBarStrEvent.e();
        gestureGalleryUI.q7(true, imageQBarDataBean.f149282e, imageQBarDataBean.f149281d, true, bundle);
    }

    public static void T6(GestureGalleryUI gestureGalleryUI, int i16) {
        g0.INSTANCE.c(23040, Long.valueOf(gestureGalleryUI.A1.longValue()), Integer.valueOf(gestureGalleryUI.f162337z.size()), Integer.valueOf(i16), Integer.valueOf((gestureGalleryUI.f162332x1 || gestureGalleryUI.f162312r) ? 6 : 4), "");
    }

    public static w80.x1 U6(GestureGalleryUI gestureGalleryUI, String str) {
        Bundle bundleExtra = gestureGalleryUI.getIntent().getBundleExtra("_stat_obj");
        if (bundleExtra != null) {
            String string = bundleExtra.getString("stat_app_id");
            if (string != null) {
                w80.x1 x1Var = new w80.x1(str);
                x1Var.f389784b = 5;
                x1Var.f389785c = string;
                return x1Var;
            }
            String string2 = bundleExtra.getString("stat_url");
            if (!x8.K0(string2)) {
                w80.x1 x1Var2 = new w80.x1(str);
                x1Var2.f389784b = 4;
                x1Var2.f389785c = string2;
                return x1Var2;
            }
        }
        return new w80.x1(str);
    }

    public static void V6(GestureGalleryUI gestureGalleryUI) {
        List list;
        m2.j("MicroMsg.GestureGalleryUI", "resumeVideo currentVideoPos:%d", Long.valueOf(gestureGalleryUI.f162322u1));
        ImageAdapter.ViewHolder viewHolder = gestureGalleryUI.f162335y0;
        if (viewHolder != null && !viewHolder.f162454e.isPlaying() && gestureGalleryUI.f162325v1 == PlayerState.Paused) {
            long j16 = gestureGalleryUI.f162322u1;
            if (j16 >= 0) {
                gestureGalleryUI.f162335y0.f162454e.seekTo((int) j16);
                gestureGalleryUI.f162316s1.a(((int) gestureGalleryUI.f162322u1) / 1000);
            }
            gestureGalleryUI.f162335y0.f162454e.start();
            gestureGalleryUI.f162335y0.f162455f.setVisibility(8);
            if (gestureGalleryUI.f162335y0.f162452c.getVisibility() == 0) {
                gestureGalleryUI.f162335y0.f162452c.setVisibility(8);
            }
            gestureGalleryUI.f162325v1 = PlayerState.Resume;
            gestureGalleryUI.f162316s1.setIsPlay(true);
            gestureGalleryUI.y7();
            PlayProgressTask playProgressTask = gestureGalleryUI.new PlayProgressTask(null);
            gestureGalleryUI.f162329w2 = playProgressTask;
            playProgressTask.f162462d = false;
            ot4.d.b(playProgressTask, "gesture_gallery_ui_video_update_progress");
            m2.j("MicroMsg.GestureGalleryUI", "start", null);
            return;
        }
        m2.j("MicroMsg.GestureGalleryUI", "call playVideo", null);
        if (gestureGalleryUI.f162335y0 == null || gestureGalleryUI.f162292h2 < 0 || (list = gestureGalleryUI.f162284d2) == null || ((ArrayList) list).size() == 0) {
            m2.e("MicroMsg.GestureGalleryUI", "playVideo fail", null);
            return;
        }
        m2.j("MicroMsg.GestureGalleryUI", "playVideo", null);
        gestureGalleryUI.y7();
        PlayProgressTask playProgressTask2 = gestureGalleryUI.new PlayProgressTask(null);
        gestureGalleryUI.f162329w2 = playProgressTask2;
        playProgressTask2.f162462d = false;
        ot4.d.b(playProgressTask2, "gesture_gallery_ui_video_update_progress");
        gestureGalleryUI.f162316s1.setIsPlay(true);
        String strF7 = gestureGalleryUI.f7();
        gestureGalleryUI.f162335y0.f162455f.setVisibility(8);
        gestureGalleryUI.f162335y0.f162450a.setVisibility(0);
        View view = gestureGalleryUI.f162335y0.f162456g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI", "playVideo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI", "playVideo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        gestureGalleryUI.f162335y0.f162454e.setVisibility(0);
        gestureGalleryUI.f162335y0.f162454e.setVideoURI(Uri.parse(strF7));
        gestureGalleryUI.f162335y0.f162454e.start();
        gestureGalleryUI.f162325v1 = PlayerState.Start;
    }

    public final void W6(int i16) throws JSONException {
        boolean z16 = true;
        if (i16 == 1) {
            g7();
            View view = this.M;
            View view2 = (View) view.getParent();
            if (!view.getTag().equals(1) || view.getVisibility() != 0 || view2 == null || view2.getVisibility() != 0 || this.f162317s2 == this.f162292h2) {
                z16 = false;
            }
        }
        if (z16) {
            int i17 = this.f162292h2;
            this.f162317s2 = i17;
            ArrayList arrayList = this.X1;
            CircleSearchInfo circleSearchInfo = (arrayList == null || i17 >= arrayList.size()) ? null : (CircleSearchInfo) this.X1.get(this.f162292h2);
            HashMap map = new HashMap();
            if (circleSearchInfo != null) {
                map.putAll(circleSearchInfo.b());
            }
            String mpImageUrl = (String) this.f162282b2.get(this.f162292h2);
            String mpSourceUrl = this.f162296k2;
            kotlin.jvm.internal.o.g(mpImageUrl, "mpImageUrl");
            kotlin.jvm.internal.o.g(mpSourceUrl, "mpSourceUrl");
            String string = new JSONObject(ph5.c1.j(new oh5.l("item_show_type", 0), new oh5.l("mp_image_url", mpImageUrl), new oh5.l("mp_source_url", mpSourceUrl))).toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            map.put("reportInfoFor33399", string);
            ((sb0.e) ((p0) n0.c(p0.class))).ya(this.f162300m2 ? 8 : 7, i16, o0.f362981d, map);
            if (circleSearchInfo == null || x8.K0(circleSearchInfo.f171461p)) {
                return;
            }
            ((sb0.a3) ((tb0.a1) n0.c(tb0.a1.class))).Ma(34875, circleSearchInfo.a("", 2000));
        }
    }

    public final void X6(int i16, ImageQBarDataBean imageQBarDataBean) {
        if (this.Z == null || x8.K0(this.f162296k2)) {
            return;
        }
        h0 h0Var = this.Z;
        h0Var.f384004b = this.f162296k2;
        h0Var.f384006d = this.C;
        if (imageQBarDataBean != null) {
            h0Var.f384005c = true;
            h0Var.f384009g = imageQBarDataBean.f149282e == 22 ? "WX_CODE" : "QR_CODE";
            h0Var.f384008f = imageQBarDataBean.f149281d;
        }
        String str = this.f162306p0;
        m6 m6Var = z8.f181549a;
        String strA = ba.a(str);
        h0 h0Var2 = this.Z;
        h0Var2.f384010h = strA;
        h0Var2.a(i16);
    }

    public final void Y6() {
        Point point;
        if (x8.K0(this.f162291h)) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.G;
        if (concurrentHashMap.containsKey(this.f162291h)) {
            return;
        }
        rg0.j1.i();
        if (rg0.j1.n().f345592b.o() == 0 || !j1.e()) {
            return;
        }
        try {
            String str = this.f162295j2;
            if (!(str == null || str.length() == 0) && com.tencent.mm.vfs.w6.k(str)) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                com.tencent.mm.graphics.e.d(str, options);
                point = new Point(options.outWidth, options.outHeight);
            } else {
                point = null;
            }
            if (point == null || !((v80.u2) ((p2) n0.c(p2.class))).aa(point.x, point.y)) {
                this.Y.f(this.f162291h);
                m2.j("MicroMsg.GestureGalleryUI", "photoTransLogic.scan :" + this.f162291h, null);
                return;
            }
            m2.j("MicroMsg.GestureGalleryUI", "doWordDetectImage image overRatioLimit: %s , imagePath:%s", point, this.f162291h);
            String str2 = this.f162291h;
            Boolean bool = Boolean.TRUE;
            concurrentHashMap.put(str2, bool);
            this.F.put(this.f162291h, bool);
            ((HashSet) this.H).add(this.f162291h);
        } catch (Exception e16) {
            m2.n("MicroMsg.GestureGalleryUI", e16, "", new Object[0]);
        }
    }

    public final void Z6(String str, int i16) {
        ((ds2.b0) n0.c(ds2.b0.class)).getClass();
        ey4.a aVar = new ey4.a();
        aVar.s(str);
        r rVar = new r();
        rVar.f215816a = true;
        rVar.f215819d.f215830a = this.f162299m ? 3 : 9;
        ((d0) ((ds2.b0) n0.c(ds2.b0.class))).da(getContext(), aVar, rVar);
    }

    public final void a7(int i16) {
        ChatImageWebSearchActionStruct chatImageWebSearchActionStruct = new ChatImageWebSearchActionStruct();
        chatImageWebSearchActionStruct.t(p.c(this.f162327w));
        chatImageWebSearchActionStruct.r("");
        chatImageWebSearchActionStruct.f52909f = i16;
        chatImageWebSearchActionStruct.f52908e = 1;
        chatImageWebSearchActionStruct.q("");
        chatImageWebSearchActionStruct.p("");
        int i17 = this.f162324v;
        if (i17 == 0) {
            i17 = 83;
        }
        chatImageWebSearchActionStruct.f52910g = i17;
        chatImageWebSearchActionStruct.f52913j = 0;
        chatImageWebSearchActionStruct.s(k.e(this.f162291h));
        chatImageWebSearchActionStruct.f52916m = System.currentTimeMillis();
        chatImageWebSearchActionStruct.k();
        e3.m(chatImageWebSearchActionStruct);
    }

    public final void b7(final String str, final String str2, final DownloadVideoScene downloadVideoScene) throws IOException {
        Set set = this.U1;
        if (set != null && set.contains(str)) {
            m2.j("MicroMsg.GestureGalleryUI", "video is downloading, skip", null);
            return;
        }
        if (com.tencent.mm.vfs.w6.k(str)) {
            m2.j("MicroMsg.GestureGalleryUI", "video exist, path = " + str, null);
            runOnUiThread(new Runnable() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$$l
                @Override // java.lang.Runnable
                public final void run() {
                    int i16 = GestureGalleryUI.f162279y2;
                    this.f162354d.t7(downloadVideoScene, str);
                }
            });
            return;
        }
        r6 r6Var = new r6(z7.a(str2));
        m2.j("MicroMsg.GestureGalleryUI", "file isExist = " + r6Var.m() + ", originUrl = " + str + ", filePath = " + r6Var.o(), null);
        if (r6Var.m() && r6Var.z() > 0) {
            m2.j("MicroMsg.GestureGalleryUI", "video is downloaded", null);
            runOnUiThread(new Runnable() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$$m
                @Override // java.lang.Runnable
                public final void run() {
                    int i16 = GestureGalleryUI.f162279y2;
                    this.f162357d.t7(downloadVideoScene, str2);
                }
            });
            return;
        }
        if (this.f162316s1.f181004z) {
            m2.j("MicroMsg.GestureGalleryUI", "video is playing, needs to be paused until the download is complete", null);
            runOnUiThread(new Runnable() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$$n
                @Override // java.lang.Runnable
                public final void run() {
                    int i16 = GestureGalleryUI.f162279y2;
                    this.f162360d.o7();
                }
            });
        }
        m2.j("MicroMsg.GestureGalleryUI", "file not exist, begin to download", null);
        runOnUiThread(new Runnable() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$$b
            @Override // java.lang.Runnable
            public final void run() {
                final GestureGalleryUI gestureGalleryUI = this.f162339d;
                q3 q3Var = gestureGalleryUI.T;
                q3Var.removeCallbacks(gestureGalleryUI.Y1);
                final GestureGalleryUI.DownloadVideoScene downloadVideoScene2 = downloadVideoScene;
                final String str3 = str;
                Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$$e
                    @Override // java.lang.Runnable
                    public final void run() {
                        GestureGalleryUI.DownloadVideoScene downloadVideoScene3 = GestureGalleryUI.DownloadVideoScene.SHARE_TO_FRIEND;
                        GestureGalleryUI gestureGalleryUI2 = gestureGalleryUI;
                        if (downloadVideoScene2 != downloadVideoScene3) {
                            int i16 = GestureGalleryUI.f162279y2;
                            gestureGalleryUI2.getClass();
                        } else if (((CopyOnWriteArraySet) gestureGalleryUI2.U1).contains(str3)) {
                            u7.makeText(gestureGalleryUI2.getContext(), R.string.bkr, 0).show();
                        }
                    }
                };
                gestureGalleryUI.Y1 = runnable;
                q3Var.postDelayed(runnable, 500L);
                GestureGalleryUI.ImageAdapter.ViewHolder viewHolderD7 = gestureGalleryUI.d7();
                if (viewHolderD7 != null) {
                    m2.j("MicroMsg.GestureGalleryUI", "set videoDownloadingPB", null);
                    viewHolderD7.f162455f.setVisibility(8);
                    gestureGalleryUI.f162316s1.setVisibility(8);
                    viewHolderD7.f162458i.setVisibility(0);
                    gestureGalleryUI.s7(viewHolderD7, 0, str3);
                }
            }
        });
        if (this.U1 == null) {
            this.U1 = new CopyOnWriteArraySet();
        }
        this.U1.add(str);
        aj4.d.a(str, str2, new AnonymousClass24(str, downloadVideoScene, str2));
    }

    @Override // io3.g
    public void c5(Object obj, Object obj2) {
        String str = (String) obj;
        io3.j jVar = (io3.j) obj2;
        int iB = j1.b(jVar.f271767a);
        boolean zH = j1.h(iB);
        List list = jVar.f271767a;
        boolean zG = j1.g(list);
        this.F.put(str, Boolean.valueOf(zH));
        this.G.put(str, Boolean.valueOf(zG));
        m2.j("MicroMsg.GestureGalleryUI", "local translate, img %s, result %s, ratio %d, showTransEntrance %b, showOCREntrance %b", str, list, Integer.valueOf(iB), Boolean.valueOf(zH), Boolean.valueOf(zG));
    }

    public final void c7(WatermarkCallback watermarkCallback) {
        boolean[] zArr = {false};
        r3[] r3VarArr = {null};
        String strValueOf = String.valueOf(System.currentTimeMillis());
        int size = this.f162282b2.size();
        int i16 = this.f162289g;
        if (size > i16 && i16 >= 0) {
            strValueOf = (String) this.f162282b2.get(i16);
        }
        ((t0) t0.f344539d).g(new Runnable() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.47

            /* renamed from: d */
            public final /* synthetic */ String f162426d;

            /* renamed from: e */
            public final /* synthetic */ boolean[] f162427e;

            /* renamed from: f */
            public final /* synthetic */ r3[] f162428f;

            /* renamed from: g */
            public final /* synthetic */ WatermarkCallback f162429g;

            /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$47$1 */
            class AnonymousClass1 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ String f162431d;

                public AnonymousClass1(String path2) {
                    str = path2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    WatermarkCallback watermarkCallback = watermarkCallback;
                    if (watermarkCallback != null) {
                        watermarkCallback.a(str);
                    }
                }
            }

            public AnonymousClass47(String strValueOf2, boolean[] zArr2, r3[] r3VarArr2, WatermarkCallback watermarkCallback2) {
                str = strValueOf2;
                zArr = zArr2;
                r3VarArr = r3VarArr2;
                watermarkCallback = watermarkCallback2;
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                String str;
                w2 w2Var = (w2) n0.c(w2.class);
                AppCompatActivity context = GestureGalleryUI.this.getContext();
                GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                String path2 = gestureGalleryUI.f162291h;
                bu0.h0 mpInfo = gestureGalleryUI.T1;
                String imageUrl = str;
                av.g gVar = (av.g) w2Var;
                gVar.getClass();
                kotlin.jvm.internal.o.g(context, "context");
                kotlin.jvm.internal.o.g(path2, "path");
                kotlin.jvm.internal.o.g(mpInfo, "mpInfo");
                kotlin.jvm.internal.o.g(imageUrl, "imageUrl");
                if (Utils.isNullOrEmpty(path2)) {
                    m2.j("MicroMsg.BizPicWaterMarkService", "writeWaterMark path null", null);
                } else {
                    if ((gVar.f9416e.length() == 0) || !kotlin.jvm.internal.o.b(gVar.f9416e, mpInfo.f17845a)) {
                        Set setU = ((r4) ((n) gVar.f9420i).getValue()).u("key_biz_water_mark_path_cache");
                        gVar.f9419h = setU;
                        if (setU != null && setU.size() > 0) {
                            StringBuilder sb6 = new StringBuilder("writeWaterMark clean set size ");
                            Set set = gVar.f9419h;
                            sb6.append(set != null ? Integer.valueOf(set.size()) : null);
                            m2.j("MicroMsg.BizPicWaterMarkService", sb6.toString(), null);
                            Set<String> set2 = gVar.f9419h;
                            if (set2 != null) {
                                for (String str2 : set2) {
                                    if (com.tencent.mm.vfs.w6.k(str2)) {
                                        m2.j("MicroMsg.BizPicWaterMarkService", "writeWaterMark clean set file success", null);
                                        com.tencent.mm.vfs.w6.h(str2);
                                    }
                                }
                            }
                            Set set3 = gVar.f9419h;
                            if (set3 != null) {
                                set3.clear();
                            }
                        }
                    }
                    boolean zContainsKey = gVar.f9417f.containsKey(gVar.aa(imageUrl));
                    HashMap map = gVar.f9418g;
                    if (zContainsKey && (str = (String) map.get(gVar.aa(imageUrl))) != null && com.tencent.mm.vfs.w6.k(str)) {
                        m2.j("MicroMsg.BizPicWaterMarkService", "writeWaterMark use cache path", null);
                        path2 = str;
                    } else {
                        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
                        try {
                            Bitmap bitmapF = x.F(path2, null);
                            Bitmap bitmapFa = gVar.fa(context, bitmapF, mpInfo, imageUrl);
                            if (bitmapFa != null) {
                                h0Var.f292782d = new ByteArrayInputStream(x.a(bitmapFa));
                                bitmapF.recycle();
                                String strS = com.tencent.mm.vfs.w6.s(path2);
                                String strR = com.tencent.mm.vfs.w6.r(path2);
                                String strO = com.tencent.mm.vfs.w6.o(path2);
                                kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
                                String str3 = strS + strR + System.currentTimeMillis() + '.' + strO;
                                h0Var2.f292782d = str3;
                                if (com.tencent.mm.vfs.w6.k(str3) || com.tencent.mm.vfs.w6.e((String) h0Var2.f292782d)) {
                                    x.k0((String) h0Var2.f292782d, new av.f(h0Var2, h0Var));
                                    if (!map.containsKey(gVar.aa(imageUrl)) && map.size() < 3) {
                                        m2.j("MicroMsg.BizPicWaterMarkService", "writeWaterMark add cache path", null);
                                        map.put(gVar.aa(imageUrl), h0Var2.f292782d);
                                        Set set4 = gVar.f9419h;
                                        if (set4 != null) {
                                            set4.add(h0Var2.f292782d);
                                        }
                                        ((r4) ((n) gVar.f9420i).getValue()).B("key_biz_water_mark_path_cache", gVar.f9419h);
                                    }
                                    path2 = (String) h0Var2.f292782d;
                                } else {
                                    m2.e("MicroMsg.BizPicWaterMarkService", "createNewFile failed", null);
                                }
                            }
                        } catch (OutOfMemoryError e16) {
                            m2.e("MicroMsg.BizPicWaterMarkService", "decodeFile oom " + e16, null);
                        }
                    }
                }
                zArr[0] = true;
                r3 r3Var = r3VarArr[0];
                if (r3Var != null && r3Var.isShowing()) {
                    r3Var.dismiss();
                }
                ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.47.1

                    /* renamed from: d */
                    public final /* synthetic */ String f162431d;

                    public AnonymousClass1(String path22) {
                        str = path22;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        WatermarkCallback watermarkCallback2 = watermarkCallback;
                        if (watermarkCallback2 != null) {
                            watermarkCallback2.a(str);
                        }
                    }
                });
            }
        });
        rd5.u0 u0Var = t0.f344539d;
        AnonymousClass48 anonymousClass48 = new Runnable() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.48

            /* renamed from: d */
            public final /* synthetic */ boolean[] f162433d;

            /* renamed from: e */
            public final /* synthetic */ r3[] f162434e;

            public AnonymousClass48(boolean[] zArr2, r3[] r3VarArr2) {
                zArr = zArr2;
                r3VarArr = r3VarArr2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (zArr[0]) {
                    return;
                }
                vk4.h hVar = vk4.h.f384002a;
                GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                String string = gestureGalleryUI.getContext().getString(R.string.zq);
                AppCompatActivity context = gestureGalleryUI.getContext();
                r3[] r3VarArr2 = r3VarArr;
                r3VarArr2[0] = hVar.a(string, context, r3VarArr2[0]);
            }
        };
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(anonymousClass48, 1000L, false);
    }

    public final ImageAdapter.ViewHolder d7() {
        return (ImageAdapter.ViewHolder) this.f162285e.c().getTag();
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) throws IOException {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        MultiCodeMaskView multiCodeMaskView = this.f162338z1;
        if (multiCodeMaskView == null || multiCodeMaskView.getVisibility() != 0) {
            r7();
            return true;
        }
        this.f162338z1.d(this.A1.longValue(), false);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.D1;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        if (motionEvent.getActionMasked() == 0) {
            View selectedView = this.f162287f.getSelectedView();
            if (selectedView instanceof WxImageView) {
                ((WxImageView) selectedView).setInternalTouchEventConsumed(true);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final int e7() {
        try {
            if (!this.f162312r && !this.f162332x1) {
                return ((f0) ((u) rg0.j1.s(u.class))).o(this.f162296k2) ? 5 : 3;
            }
            return 4;
        } catch (Exception e16) {
            m2.n("MicroMsg.GestureGalleryUI", e16, "getCurrScene", new Object[0]);
            return 0;
        }
    }

    public final String f7() {
        List list;
        if (this.f162292h2 < 0 || (list = this.f162284d2) == null) {
            return "";
        }
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() == 0) {
            return "";
        }
        String str = ((AppBrandMediaSource) arrayList.get(this.f162292h2)).f64924d;
        m2.j("MicroMsg.GestureGalleryUI", "playVideo url :%s", str);
        if (str == null || !str.startsWith("http")) {
            return str;
        }
        l7.i iVarA = ya4.a.a(this);
        if (iVarA.a(str).exists()) {
            File fileA = iVarA.a(str);
            try {
                m7.h hVar = (m7.h) iVarA.f296297f.f296277c;
                hVar.getClass();
                hVar.f302913a.submit(new m7.g(hVar, fileA));
            } catch (IOException unused) {
                Objects.toString(fileA);
            }
            return Uri.fromFile(fileA).toString();
        }
        Locale locale = Locale.US;
        Object[] objArr = new Object[3];
        objArr[0] = "127.0.0.1";
        objArr[1] = Integer.valueOf(iVarA.f296296e);
        try {
            objArr[2] = URLEncoder.encode(str, ProtocolPackage.ServerEncoding);
            return String.format(locale, "http://%s:%d/%s", objArr);
        } catch (UnsupportedEncodingException e16) {
            throw new RuntimeException("Error encoding url", e16);
        }
    }

    public final GestureGalleryUI g7() {
        if (this.M == null) {
            if (((sb0.e) ((p0) n0.c(p0.class))).ma(this.f162300m2 ? 8 : 7, 1)) {
                RelativeLayout relativeLayout = this.f162310q1;
                if (relativeLayout == null || relativeLayout.getVisibility() != 0) {
                    this.M = findViewById(R.id.t7q);
                } else {
                    this.M = findViewById(R.id.t_d);
                }
                this.M.setTag(1);
            } else {
                View viewFindViewById = findViewById(R.id.gib);
                this.M = viewFindViewById;
                viewFindViewById.setTag(0);
            }
        }
        return this;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return (this.f162312r || this.f162315s) ? getIntent().getIntExtra("KOrientation", -1) : super.getForceOrientation();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cc6;
    }

    public final ImageQBarDataBean h7() {
        Object obj = com.tencent.mm.plugin.scanner.b0.a(this, this.f162285e.c(), this.f162337z, 0).f319907d;
        if (((ArrayList) obj).size() == 1) {
            return (ImageQBarDataBean) ((ArrayList) obj).get(0);
        }
        return null;
    }

    public void i7() {
        int intExtra = getIntent().getIntExtra("nevNext", 1);
        if (this.Y.f162485d == 1) {
            return;
        }
        if (!this.f162318t) {
            m2.e("MicroMsg.GestureGalleryUI", "showmenu is false, don't show menu", null);
            return;
        }
        h0 h0Var = new h0();
        this.Z = h0Var;
        h0Var.f384007e = 2;
        h0Var.f384003a = System.currentTimeMillis();
        if (1 != intExtra) {
            if (2 == intExtra) {
                e1.h(this, null, getContext().getResources().getStringArray(R.array.a7), "", false, new c1() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.4
                    public AnonymousClass4() {
                    }

                    @Override // tw4.c1
                    public void l(int i16) {
                        GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                        if (i16 == 0) {
                            gestureGalleryUI.u7(gestureGalleryUI.f162291h);
                            return;
                        }
                        if (i16 != 1) {
                            return;
                        }
                        String str = gestureGalleryUI.f162291h;
                        gestureGalleryUI.getClass();
                        if (str == null || str.length() == 0) {
                            return;
                        }
                        ((ds2.b0) n0.c(ds2.b0.class)).getClass();
                        ey4.a aVar = new ey4.a();
                        aVar.s(str);
                        r rVar = new r();
                        rVar.f215816a = true;
                        rVar.f215819d.f215830a = 9;
                        ((d0) ((ds2.b0) n0.c(ds2.b0.class))).da(gestureGalleryUI.getContext(), aVar, rVar);
                    }
                });
                return;
            }
            return;
        }
        nt0.i2 i2VarC = k2.d().c("basescanui@datacenter", true);
        PointF pointFC = go3.z2.c(this.f162285e.c(), this.f162287f.getXDown(), this.f162287f.getYDown());
        if (pointFC != null) {
            i2VarC.i("key_basescanui_touch_normalize_x", Float.valueOf(pointFC.x));
            i2VarC.i("key_basescanui_touch_normalize_y", Float.valueOf(pointFC.y));
        }
        j jVar = this.Y;
        int i16 = jVar.f162485d;
        if (i16 != 0 && i16 != 2) {
            x7();
            return;
        }
        GalleryTranslateReportStruct galleryTranslateReportStruct = new GalleryTranslateReportStruct();
        galleryTranslateReportStruct.f55480d = jVar.f162485d == 2 ? 1L : 0L;
        galleryTranslateReportStruct.f55481e = 1L;
        galleryTranslateReportStruct.f55482f = jVar.f162493l ? 6L : 5L;
        galleryTranslateReportStruct.k();
        x7();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws JSONException, Resources.NotFoundException, ClassNotFoundException {
        int iIndexOf;
        String stringExtra = getIntent().getStringExtra("nowUrl");
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("nowUrlPath");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f162295j2 = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("nowWebUrl");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.f162296k2 = stringExtra3;
        this.f162288f2 = getIntent().getIntExtra("type", 0);
        this.f162298l2 = ((f0) ((u) rg0.j1.s(u.class))).n(this.f162296k2);
        this.f162300m2 = getIntent().hasExtra("liteAppId");
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("mediaSource");
        if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
            ArrayList arrayList = (ArrayList) this.f162284d2;
            arrayList.clear();
            arrayList.addAll(parcelableArrayListExtra);
        }
        String[] stringArrayExtra = getIntent().getStringArrayExtra("urlList");
        String[] stringArrayExtra2 = getIntent().getStringArrayExtra("cacheList");
        this.X1 = getIntent().getParcelableArrayListExtra("searchInfos");
        if (stringArrayExtra == null || stringArrayExtra.length == 0) {
            String stringExtra4 = getIntent().getStringExtra("htmlData");
            String str = stringExtra4 != null ? stringExtra4 : "";
            int i16 = 0;
            while (i16 >= 0) {
                int iIndexOf2 = str.indexOf("weixin://viewimage/", i16);
                if (iIndexOf2 < 0 || (iIndexOf = str.indexOf("\"", iIndexOf2)) < 0) {
                    break;
                }
                this.f162282b2.add(str.substring(iIndexOf2 + 19, iIndexOf));
                i16 = iIndexOf;
            }
        } else {
            this.f162282b2 = Arrays.asList(stringArrayExtra);
        }
        if (stringArrayExtra2 != null && stringArrayExtra2.length != 0) {
            this.f162283c2 = Arrays.asList(stringArrayExtra2);
        }
        String stringExtra5 = getIntent().getStringExtra("pageInfos");
        if (!x8.K0(stringExtra5)) {
            try {
                this.f162321u = new JSONArray(stringExtra5);
            } catch (Exception unused) {
            }
        }
        int i17 = 0;
        while (true) {
            if (i17 >= this.f162282b2.size()) {
                break;
            }
            if (stringExtra.equals(this.f162282b2.get(i17))) {
                this.f162292h2 = i17;
                break;
            }
            i17++;
        }
        this.f162294i2 = this.f162292h2;
        if (getIntent().getIntExtra("currentPos", -1) >= 0) {
            this.f162294i2 = getIntent().getIntExtra("currentPos", -1);
        }
        setBackBtn(new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.5
            public AnonymousClass5() {
            }

            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) throws IOException {
                GestureGalleryUI.this.r7();
                return true;
            }
        });
        TextView textView = (TextView) findViewById(R.id.koa);
        this.U = textView;
        if (this.F1) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(4);
        }
        MMPageControlView mMPageControlView = (MMPageControlView) findViewById(R.id.pwm);
        this.V = mMPageControlView;
        mMPageControlView.setIndicatorLayoutRes(R.layout.cv4);
        if (this.G1) {
            this.V.setVisibility(0);
        } else {
            this.V.setVisibility(4);
        }
        int i18 = nk.i(getContext(), R.dimen.hj);
        int iF = is4.a.f(getContext(), R.dimen.j_);
        this.U.getY();
        ((RelativeLayout.LayoutParams) this.U.getLayoutParams()).topMargin = i18 + iF;
        this.S = (ImageView) findViewById(R.id.ght);
        this.f162313r1 = (RelativeLayout) findViewById(R.id.p0u);
        this.f162316s1 = (RedesignVideoPlayerSeekBar) findViewById(R.id.ozz);
        ((PressAlphaImageView) findViewById(R.id.oy5)).setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.36
            public AnonymousClass36() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws IOException {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                Object[] array = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$36", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                GestureGalleryUI.this.r7();
                ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$36", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        this.f162316s1.setPlayBtnOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.37
            public AnonymousClass37() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                Object[] array = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$37", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                if (gestureGalleryUI.f162316s1.f181004z) {
                    gestureGalleryUI.o7();
                } else {
                    GestureGalleryUI.V6(gestureGalleryUI);
                }
                ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$37", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        this.f162316s1.setVideoTotalTime(0);
        this.f162316s1.a(0);
        this.f162316s1.setIplaySeekCallback(new oq3.e() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.38
            public AnonymousClass38() {
            }

            @Override // oq3.e
            public void a(int i162) {
                GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                ImageAdapter.ViewHolder viewHolder = gestureGalleryUI.f162335y0;
                if (viewHolder != null) {
                    gestureGalleryUI.f162322u1 = i162 * 1000;
                    viewHolder.f162454e.seekTo(i162 * 1000);
                }
            }

            @Override // oq3.e
            public void b() {
            }

            @Override // oq3.e
            public void d(int i162) {
            }
        });
        this.f162310q1 = (RelativeLayout) findViewById(R.id.thi);
        if (e7() == 5) {
            this.f162310q1.setVisibility(0);
        }
        this.f162285e = new ImageAdapter(this);
        MMGestureGallery mMGestureGallery = (MMGestureGallery) findViewById(R.id.ghs);
        this.f162287f = mMGestureGallery;
        mMGestureGallery.setVisibility(0);
        this.f162287f.setVerticalFadingEdgeEnabled(false);
        this.f162287f.setHorizontalFadingEdgeEnabled(false);
        this.f162287f.setAdapter((SpinnerAdapter) this.f162285e);
        this.f162287f.setSelection(this.f162292h2);
        this.f162287f.setOnItemSelectedListener(this.f162314r2);
        z7(this.f162292h2);
        this.f162287f.setSingleClickOverListener(new m4() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.6
            public AnonymousClass6() {
            }

            @Override // com.tencent.mm.ui.tools.m4
            public void a() throws IOException {
                GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                if (!gestureGalleryUI.l7(gestureGalleryUI.f162292h2)) {
                    if (gestureGalleryUI.Y.f162485d != 1) {
                        gestureGalleryUI.r7();
                    }
                } else {
                    if (!gestureGalleryUI.f162297l1) {
                        gestureGalleryUI.f162313r1.setVisibility(0);
                    } else {
                        gestureGalleryUI.f162313r1.setVisibility(8);
                    }
                    gestureGalleryUI.f162297l1 = !gestureGalleryUI.f162297l1;
                }
            }
        });
        getIntent().getIntExtra("nevNext", 1);
        this.f162287f.setLongClickOverListener(new j4() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.7
            public AnonymousClass7() {
            }

            @Override // com.tencent.mm.ui.tools.j4
            public void a() {
                GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                if (gestureGalleryUI.Y.f162485d == 1 || gestureGalleryUI.f162336y1) {
                    return;
                }
                gestureGalleryUI.i7();
            }
        });
        this.L = new n3(this);
        if ((!this.f162318t || this.f162331x0 || ((w6) rg0.j1.s(w6.class)).isTeenMode()) ? false : true) {
            g7();
            this.M.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.8
                public AnonymousClass8() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) throws JSONException {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(view);
                    Object[] array = arrayList2.toArray();
                    arrayList2.clear();
                    ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    boolean zEquals = view.getTag().equals(1);
                    GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                    if (zEquals) {
                        GestureGalleryUI.K6(gestureGalleryUI, 1);
                    } else {
                        GestureGalleryUI.L6(gestureGalleryUI, 16);
                    }
                    ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            g7();
            View view = this.M;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            g7();
            if (this.M.getTag().equals(1)) {
                W6(1);
            } else {
                a7(16);
            }
        } else {
            g7();
            View view2 = this.M;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f162338z1 = (MultiCodeMaskView) findViewById(R.id.jun);
    }

    public final boolean j7() {
        boolean zBooleanValue = false;
        try {
            String str = this.f162291h;
            if (str != null) {
                ConcurrentHashMap concurrentHashMap = this.G;
                if (concurrentHashMap.containsKey(str)) {
                    zBooleanValue = ((Boolean) concurrentHashMap.get(str)).booleanValue();
                }
            }
        } catch (Exception e16) {
            m2.m("MicroMsg.GestureGalleryUI", "", e16);
        }
        m2.j("MicroMsg.GestureGalleryUI", "isCurrentImgCanShowOCREntrance:" + zBooleanValue, null);
        return zBooleanValue;
    }

    public final boolean k7() {
        boolean zBooleanValue = false;
        try {
            String str = this.f162291h;
            if (str != null) {
                ConcurrentHashMap concurrentHashMap = this.F;
                if (concurrentHashMap.containsKey(str)) {
                    zBooleanValue = ((Boolean) concurrentHashMap.get(str)).booleanValue();
                }
            }
        } catch (Exception e16) {
            m2.m("MicroMsg.GestureGalleryUI", "", e16);
        }
        m2.j("MicroMsg.GestureGalleryUI", "isCurrentImgCanShowTransEntrance:" + zBooleanValue, null);
        return zBooleanValue;
    }

    public final boolean l7(int i16) {
        List list = this.f162284d2;
        return list != null && ((ArrayList) list).size() > i16 && ((ArrayList) list).get(i16) != null && "video".endsWith(((AppBrandMediaSource) ((ArrayList) list).get(i16)).f64925e);
    }

    public void m7(String str, String str2, int i16, int i17) {
        List list;
        m2.j("MicroMsg.GestureGalleryUI", "onDownFailed, url:%s, pos:%d", str, Integer.valueOf(i16));
        if (this.H1 == 1) {
            m2.j("MicroMsg.GestureGalleryUI", "onDownFailed, curFilename:%s, url:%s", this.f162291h, str);
            p7(false, i17);
        }
        if (i16 != this.f162287f.getSelectedItemPosition() || (list = this.f162284d2) == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty() || arrayList.size() <= i16) {
            return;
        }
        AppBrandMediaSource appBrandMediaSource = (AppBrandMediaSource) arrayList.get(i16);
        String str3 = (String) this.f162282b2.get(i16);
        if (appBrandMediaSource == null || l7(i16) || TextUtils.isEmpty(str) || !str.equalsIgnoreCase(appBrandMediaSource.f64927g) || !w7(str3, this.f162288f2, appBrandMediaSource)) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.f162286e2;
        if (!arrayList2.contains(appBrandMediaSource.f64927g)) {
            arrayList2.add(appBrandMediaSource.f64927g);
        }
        m2.j("MicroMsg.GestureGalleryUI", "onDownFailed, load thumbUrl:%s fail, load imageUrl:%s", appBrandMediaSource.f64927g, str3);
        this.f162293i.c(str3, this.f162288f2, i16, this.f162309q);
    }

    public void n7() {
        this.f162336y1 = false;
        MMGestureGallery mMGestureGallery = this.f162287f;
        if (mMGestureGallery != null) {
            mMGestureGallery.f196841o = false;
        }
        if (this.F1) {
            this.U.setVisibility(0);
        }
    }

    public final void o7() {
        m2.j("MicroMsg.GestureGalleryUI", "pauseVideo", null);
        ImageAdapter.ViewHolder viewHolder = this.f162335y0;
        if (viewHolder != null) {
            viewHolder.f162454e.pause();
            long currentPosition = this.f162335y0.f162454e.getCurrentPosition();
            this.f162322u1 = currentPosition;
            m2.j("MicroMsg.GestureGalleryUI", "pauseVideo currentVideoPos\uff1a%d", Long.valueOf(currentPosition));
            this.f162335y0.f162455f.setVisibility(0);
            PlayerState playerState = this.f162325v1;
            if (playerState == PlayerState.Start || playerState == PlayerState.Resume) {
                this.f162325v1 = PlayerState.Paused;
                this.f162328w1 = true;
            }
            this.f162316s1.setIsPlay(false);
        }
        y7();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 1 || -1 != i17) {
            super.onActivityResult(i16, i17, intent);
            return;
        }
        String stringExtra = intent == null ? null : intent.getStringExtra("Select_Conv_User");
        String stringExtra2 = intent == null ? null : intent.getStringExtra("custom_send_text");
        AnonymousClass45 anonymousClass45 = new Runnable(this) { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.45

            /* renamed from: d */
            public final /* synthetic */ Dialog f162421d;

            public AnonymousClass45(GestureGalleryUI this, Dialog dialog) {
                dialog = dialog;
            }

            @Override // java.lang.Runnable
            public void run() {
                dialog.dismiss();
            }
        };
        if (x8.K0(stringExtra)) {
            return;
        }
        Iterator it = x8.P1(stringExtra.split(",")).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String strC = ((AppBrandMediaSource) ((ArrayList) this.f162284d2).get(this.f162292h2)).f64926f;
            if (!com.tencent.mm.vfs.w6.k(strC)) {
                strC = this.f162293i.c(strC, this.f162288f2, this.f162292h2, this.f162309q);
            }
            m2.j("MicroMsg.GestureGalleryUI", "onActivityResult,  sendVideo video:%s,  thumbFilename:%s", f7(), strC);
            rg0.j1.e().j(new Runnable() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.46

                /* renamed from: d */
                public final /* synthetic */ String f162422d;

                /* renamed from: e */
                public final /* synthetic */ String f162423e;

                /* renamed from: f */
                public final /* synthetic */ Runnable f162424f;

                public AnonymousClass46(String strC2, String str2, Runnable anonymousClass452) {
                    str = strC2;
                    str = str2;
                    runnable = anonymousClass452;
                }

                @Override // java.lang.Runnable
                public void run() {
                    Bitmap bitmapZ;
                    String str2 = str;
                    boolean zK0 = x8.K0(str2);
                    GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                    if (zK0) {
                        int i162 = GestureGalleryUI.f162279y2;
                        String strF7 = gestureGalleryUI.f7();
                        gestureGalleryUI.getClass();
                        if (x8.K0(strF7)) {
                            str2 = "";
                        } else {
                            String strO = new r6(u2.m(), "temp" + System.currentTimeMillis() + ResourcesUtils.JPG).o();
                            if (!com.tencent.mm.vfs.w6.k(strO) && (bitmapZ = x.z(strF7, 1, -1)) != null) {
                                try {
                                    m2.j("MicroMsg.GestureGalleryUI", "create thumbpath bitmap, saveBitmapToImage ", null);
                                    x.z0(bitmapZ, 60, Bitmap.CompressFormat.JPEG, strO, true);
                                } catch (Exception e16) {
                                    m2.n("MicroMsg.GestureGalleryUI", e16, "", new Object[0]);
                                }
                            }
                            m2.j("MicroMsg.GestureGalleryUI", "createThumbFilePath thumbPath:%s, exist:%b", strO, Boolean.valueOf(com.tencent.mm.vfs.w6.k(strO)));
                            str2 = strO;
                        }
                    }
                    String str22 = str2;
                    z0 z0VarA = s1.a();
                    AppCompatActivity context = gestureGalleryUI.getContext();
                    String str3 = str;
                    int i172 = GestureGalleryUI.f162279y2;
                    ((u5) z0VarA).Na(context, str3, gestureGalleryUI.f7(), str22, 1, (int) gestureGalleryUI.f162319t1, false, false, "", "");
                    x3.h(runnable);
                }

                public String toString() {
                    return super.toString() + "send video";
                }
            });
            if (!x8.K0(stringExtra2)) {
                ((u5) s1.a()).Fa(str2, stringExtra2, b2.A(str2), 0);
            }
        }
        com.tencent.mm.ui.widget.snackbar.j.b(getString(R.string.f_p), null, this, null, null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        MultiCodeMaskView multiCodeMaskView = this.f162338z1;
        if (multiCodeMaskView == null || multiCodeMaskView.getVisibility() != 0) {
            super.onBackPressed();
        } else {
            this.f162338z1.d(this.A1.longValue(), false);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException, Resources.NotFoundException, ClassNotFoundException {
        super.onCreate(bundle);
        this.f162280J = bundle;
        this.f162281a2.alive();
        getWindow().setFlags(1024, 1024);
        getWindow().addFlags(67108864);
        fullScreenNoTitleBar(true);
        this.D1 = new GestureDetector(new GestureDetector.SimpleOnGestureListener() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.1
            public AnonymousClass1() {
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
            public boolean onContextClick(MotionEvent motionEvent) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(motionEvent);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
                boolean zOnContextClick = super.onContextClick(motionEvent);
                ie0.a.i(zOnContextClick, this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
                return zOnContextClick;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(motionEvent);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
                boolean zOnDoubleTap = super.onDoubleTap(motionEvent);
                ie0.a.i(zOnDoubleTap, this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
                return zOnDoubleTap;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(motionEvent);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$1", "android/view/GestureDetector$SimpleOnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
                super.onLongPress(motionEvent);
                ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$1", "android/view/GestureDetector$SimpleOnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V");
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) throws IOException {
                GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                MMGestureGallery mMGestureGallery = gestureGalleryUI.f162287f;
                if (mMGestureGallery == null || !(mMGestureGallery.getSelectedView() instanceof WxImageView)) {
                    return false;
                }
                gestureGalleryUI.r7();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(motionEvent);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
                boolean zOnSingleTapUp = super.onSingleTapUp(motionEvent);
                ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
                return zOnSingleTapUp;
            }
        });
        boolean zN = false;
        this.f162312r = getIntent().getBooleanExtra("isFromAppBrand", false);
        this.f162315s = getIntent().getBooleanExtra("isFromAppBrandGame", false);
        this.f162332x1 = getIntent().getBooleanExtra("isFromAppBrandWebView", false);
        this.f162331x0 = getIntent().getBooleanExtra("forBidForward", false);
        this.f162299m = getIntent().getBooleanExtra("isFromWebView", false);
        this.f162301n = getIntent().getIntExtra("webViewId", 0);
        this.f162318t = getIntent().getBooleanExtra("showmenu", true);
        getIntent().getBooleanExtra("isFromSimilarImg", false);
        getIntent().getBooleanExtra("isOfficialAccountImg", false);
        this.f162303o = getIntent().getBooleanExtra("isOuntLink", false);
        this.f162305p = getIntent().getStringExtra("IsFromWebViewReffer");
        this.f162334y = getIntent().getBooleanExtra("shouldShowScanQrCodeMenu", false);
        this.I = getIntent().getBooleanExtra("shouldRunDragAnimation", false);
        this.C = getIntent().getIntExtra("scanQrCodeGetA8KeyScene", 40);
        int[] intArrayExtra = getIntent().getIntArrayExtra("scanCodeTypes");
        this.f162324v = getIntent().getIntExtra("KScene", 0);
        ((o10.u) ((q) n0.c(q.class))).getClass();
        this.f162327w = es2.n.g(67);
        this.E1 = getIntent().getIntExtra("BottomSheetStyle", 1);
        this.Z1 = getIntent().getBooleanExtra("isCustomImageSearch", false);
        this.F1 = getIntent().getBooleanExtra("ShowIndicator", true);
        this.G1 = getIntent().getBooleanExtra("ShowGalleryIndicator", false);
        this.H1 = getIntent().getIntExtra("FinderScene", 0);
        this.I1 = getIntent().getLongExtra("FinderCommentId", 0L);
        this.J1 = getIntent().getLongExtra("FinderFeedId", 0L);
        this.K1 = getIntent().getIntExtra("key_ref_comment_scene", 0);
        this.L1 = getIntent().getStringExtra("key_click_tab_context_id");
        this.M1 = getIntent().getStringExtra("key_context_id");
        this.N1 = getIntent().getStringExtra("FinderRawUrl");
        this.O1 = getIntent().getStringExtra("FinderUrlToken");
        this.P1 = getIntent().getIntExtra("KEY_FINDER_OPEN_CONTEXT_HASH", 0);
        this.Q1 = getIntent().getBooleanExtra("showGifAsPic", false);
        if (intArrayExtra != null && intArrayExtra.length > 0) {
            for (int i16 : intArrayExtra) {
                ((HashSet) this.D).add(Integer.valueOf(i16));
            }
        }
        int[] intArrayExtra2 = getIntent().getIntArrayExtra("scanResultCodeTypes");
        if (intArrayExtra2 != null && intArrayExtra2.length > 0) {
            for (int i17 : intArrayExtra2) {
                ((HashSet) this.E).add(Integer.valueOf(i17));
            }
        }
        this.Y = new j(this, this, this, this, this.f162303o);
        this.f162309q = getIntent().getStringExtra("cookie");
        d7 d7Var = new d7(this.f162299m, this.f162305p);
        this.f162293i = d7Var;
        hashCode();
        d7Var.f314171e = this;
        d7Var.f314172f = this;
        this.f162320t2.alive();
        this.f162323u2.alive();
        initView();
        this.f162311q2 = false;
        if (this.f162312r) {
            getWindow().setBackgroundDrawableResource(R.drawable.bgn);
        }
        n2 n2Var = (n2) n0.c(n2.class);
        AnonymousClass2 anonymousClass2 = new e2() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.2
            public AnonymousClass2() {
            }

            @Override // w80.e2
            public void a() {
                GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                i1 i1Var = gestureGalleryUI.f162330x;
                if (i1Var != null && i1Var.i()) {
                    gestureGalleryUI.x7();
                }
                gestureGalleryUI.A = null;
            }
        };
        ((q2) n2Var).getClass();
        this.W = new ScanCodeSheetItemLogic(this, anonymousClass2);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.h8o);
        this.f162307p1 = relativeLayout;
        if (this.f162321u != null) {
            this.f162326v2 = findViewById(R.id.neb);
            this.f162307p1.setVisibility(0);
            RelativeLayout relativeLayout2 = this.f162310q1;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(8);
            }
            ((TextView) findViewById(R.id.ljo)).setTextSize(1, 12.0f);
            this.f162326v2.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.33
                public AnonymousClass33() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) throws JSONException {
                    GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$33", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    try {
                        JSONObject jSONObjectOptJSONObject = gestureGalleryUI.f162321u.optJSONObject(gestureGalleryUI.f162289g);
                        if (jSONObjectOptJSONObject.optInt("jumpType", 0) == 9) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("feedId", jSONObjectOptJSONObject.optString("feedId", ""));
                            jSONObject.put("extInfo", jSONObjectOptJSONObject.optJSONObject("extInfo"));
                            jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, jSONObjectOptJSONObject.optString(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, ""));
                            ((f5) n0.c(f5.class)).getClass();
                            a1.f11528a.x(a3.f181960a, jSONObject.toString(), null);
                        } else if (jSONObjectOptJSONObject.optInt("jumpType", 0) == 2) {
                            String strOptString = jSONObjectOptJSONObject.optString("userName");
                            String strOptString2 = jSONObjectOptJSONObject.optString("weappUrl");
                            StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
                            jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
                            jxVar.f213336a = strOptString;
                            jxVar.f213337b = strOptString2;
                            startAppBrandUIFromOuterEvent.e();
                        } else if (jSONObjectOptJSONObject.optInt("jumpType", 0) == 3) {
                            String strOptString3 = jSONObjectOptJSONObject.optString("jumpUrl");
                            Intent intent = new Intent();
                            intent.putExtra("rawUrl", strOptString3);
                            l.j(gestureGalleryUI, "webview", ".ui.tools.WebViewUI", intent, null);
                        }
                        GestureGalleryUI.O6(gestureGalleryUI, 5);
                    } catch (Exception unused) {
                    }
                    ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$33", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            View viewFindViewById = findViewById(R.id.h_4);
            if (this.f162318t && !this.f162331x0) {
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.34
                    public AnonymousClass34() {
                    }

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$34", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                        int i162 = GestureGalleryUI.f162279y2;
                        GestureGalleryUI.this.x7();
                        ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$34", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
            } else {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI", "initImageToolBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI", "initImageToolBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById2 = findViewById(R.id.d2y);
            if (this.f162318t && !this.f162331x0) {
                viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.35
                    public AnonymousClass35() {
                    }

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(view);
                        Object[] array = arrayList2.toArray();
                        arrayList2.clear();
                        ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$35", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                        GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                        GestureGalleryUI.O6(gestureGalleryUI, 4);
                        GestureGalleryUI.P6(gestureGalleryUI);
                        ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$35", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
            } else {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI", "initImageToolBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI", "initImageToolBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            relativeLayout.setVisibility(8);
        }
        if (this.H1 == 1) {
            ((com.tencent.mm.pluginsdk.forward.m) ((w1) n0.c(w1.class))).getClass();
            this.S1 = new com.tencent.mm.pluginsdk.forward.m();
            HashMap map = new HashMap();
            map.put("comment_id", ah0.v.t(this.I1));
            map.put("feed_id", ah0.v.t(this.J1));
            map.put("comment_scene", Long.valueOf(this.K1));
            map.put("finder_tab_context_id", this.L1);
            map.put("finder_context_id", this.M1);
            kq1.a aVar = (kq1.a) ((kq1.a) ((v) n0.c(v.class))).Ld(this, qq1.c.finder_image_comment_browse);
            aVar.Rd(this, "finder_image_comment_browse");
            aVar.sd(this, qq1.a.Finder);
            aVar.Xd(this, map);
            aVar.xd(this, 12, 1, false);
            View viewFindViewById3 = findViewById(R.id.ght);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewFindViewById3.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewFindViewById3.animate().alpha(1.0f).setDuration(400L).start();
        }
        boolean booleanExtra = getIntent().getBooleanExtra("key_enable_share_image_watermark", false);
        if (booleanExtra) {
            String stringExtra = getIntent().getStringExtra("key_brand_name");
            String stringExtra2 = getIntent().getStringExtra("key_alias");
            int intExtra = getIntent().getIntExtra("key_brand_service_type", 0);
            int intExtra2 = getIntent().getIntExtra("key_image_watermark_type", 0);
            String stringExtra3 = getIntent().getStringExtra("key_share_image_watermark_params");
            String url = this.f162296k2;
            if (x8.K0(url)) {
                url = "";
            } else {
                if (url != null && rg0.j1.s(u.class) != null) {
                    zN = ((f0) ((u) rg0.j1.s(u.class))).n(url);
                }
                if (zN) {
                    ((f0) ((u) rg0.j1.s(u.class))).getClass();
                    kotlin.jvm.internal.o.g(url, "url");
                    url = com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.n(url);
                }
            }
            this.T1 = new bu0.h0(url, booleanExtra, stringExtra, stringExtra2, intExtra, intExtra2, stringExtra3);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.GestureGalleryUI", "clearVideoDownloaderCache", null);
        Map map = this.W1;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                m2.j("MicroMsg.GestureGalleryUI", "leave gestureGalleryUI, delete cache: " + l7.v.a(str2) + ", task id = " + str + ", cache path = " + str2, null);
                this.W1.remove(str);
            }
        }
        Set set = this.U1;
        if (set != null) {
            ((CopyOnWriteArraySet) set).clear();
        }
        this.T.removeCallbacks(this.Y1);
        Set set2 = this.V1;
        if (set2 != null && !set2.isEmpty()) {
            ot4.d.b(new Runnable() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$$g
                @Override // java.lang.Runnable
                public final void run() {
                    GestureGalleryUI gestureGalleryUI = this.f162348d;
                    for (String str3 : gestureGalleryUI.V1) {
                        m2.j("MicroMsg.GestureGalleryUI", "leave gestureGalleryUI, cancel downloading task id = " + str3, null);
                        CronetLogic.cancelCronetTask(str3);
                        gestureGalleryUI.V1.remove(str3);
                    }
                }
            }, "");
        }
        d7 d7Var = this.f162293i;
        d7Var.getClass();
        hashCode();
        d7Var.f314171e = null;
        d7Var.f314172f = null;
        d7 d7Var2 = this.f162293i;
        z6 z6Var = d7Var2.f314167a;
        if (z6Var != null) {
            z6Var.f314569d = true;
        }
        d7Var2.f314167a = null;
        this.f162320t2.dead();
        this.f162323u2.dead();
        this.f162281a2.dead();
        j jVar = this.Y;
        if (jVar != null) {
            jVar.g();
            jVar.f162492k.removeAllUpdateListeners();
            jVar.f162494m.dead();
            jVar.a();
            rg0.j1.n().d(jVar.f162495n);
            jVar.f162482a = null;
            jVar.f162487f = null;
            jVar.f162486e = null;
            jVar.f162488g = null;
        }
        ReleaseDealQBarStrEvent releaseDealQBarStrEvent = new ReleaseDealQBarStrEvent();
        releaseDealQBarStrEvent.f52020g.f213867a = this;
        releaseDealQBarStrEvent.e();
        m2.j("MicroMsg.GestureGalleryUI", "stopVideo", null);
        ImageAdapter.ViewHolder viewHolder = this.f162335y0;
        if (viewHolder != null) {
            viewHolder.f162454e.stopPlayback();
            this.f162325v1 = PlayerState.Stop;
            this.f162316s1.setIsPlay(false);
            this.f162316s1.setIplaySeekCallback(null);
            this.f162335y0.f162455f.setVisibility(0);
            this.f162335y0.f162452c.setVisibility(0);
            this.f162335y0.f162454e.setVisibility(8);
        }
        y7();
        if (this.P1 != 0) {
            ((dz0.w6) ((f5) n0.c(f5.class))).tg(d5.f329420d, false);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        o7();
        getWindow().setFlags(2048, 2048);
        ji1.h0.b();
        w1 w1Var = this.S1;
        if (w1Var != null) {
            w1Var.getClass();
        }
        if (this.P1 == 0 || isFinishing()) {
            return;
        }
        ((dz0.w6) ((f5) n0.c(f5.class))).zf(false, this.P1, isFinishing());
        this.R1 = true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getWindow().clearFlags(2048);
        ji1.h0.a(true, true, true);
        w1 w1Var = this.S1;
        if (w1Var != null) {
            w1Var.getClass();
        }
        if (this.P1 == 0 || !this.R1) {
            return;
        }
        ((dz0.w6) ((f5) n0.c(f5.class))).zf(true, this.P1, false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        Bundle bundle = this.f162280J;
        if (!this.K && this.I) {
            this.K = true;
            this.N = getIntent().getIntExtra("img_gallery_top", 0);
            this.P = getIntent().getIntExtra("img_gallery_left", 0);
            this.Q = getIntent().getIntExtra("img_gallery_width", 0);
            int intExtra = getIntent().getIntExtra("img_gallery_height", 0);
            this.R = intExtra;
            this.L.e(this.P, this.N, this.Q, intExtra);
            if (bundle == null) {
                this.f162287f.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.9
                    public AnonymousClass9() {
                    }

                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public boolean onPreDraw() {
                        GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                        gestureGalleryUI.f162287f.getViewTreeObserver().removeOnPreDrawListener(this);
                        gestureGalleryUI.L.c(gestureGalleryUI.f162287f, null, null);
                        if (!gestureGalleryUI.I) {
                            return true;
                        }
                        gestureGalleryUI.f162287f.setGalleryScaleListener(gestureGalleryUI.new AnonymousClass11());
                        return true;
                    }
                });
            }
        }
        super.onStart();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (this.A != null) {
            CancelDealQBarStrEvent cancelDealQBarStrEvent = new CancelDealQBarStrEvent();
            q1 q1Var = cancelDealQBarStrEvent.f51372g;
            q1Var.f213891b = this;
            q1Var.f213890a = this.A.f149281d;
            cancelDealQBarStrEvent.e();
            this.A = null;
        }
        this.f162337z.clear();
    }

    public void p7(boolean z16, int i16) {
        FinderCommentResourceLoadingStruct finderCommentResourceLoadingStruct = new FinderCommentResourceLoadingStruct();
        finderCommentResourceLoadingStruct.q(ah0.v.t(this.J1));
        finderCommentResourceLoadingStruct.p(ah0.v.t(this.I1));
        finderCommentResourceLoadingStruct.f53841g = z16 ? 0L : 1L;
        finderCommentResourceLoadingStruct.f53840f = 2L;
        finderCommentResourceLoadingStruct.f53843i = finderCommentResourceLoadingStruct.b("Url", this.N1, true);
        finderCommentResourceLoadingStruct.f53846l = finderCommentResourceLoadingStruct.b("Token", this.O1, true);
        finderCommentResourceLoadingStruct.f53844j = 0L;
        finderCommentResourceLoadingStruct.f53842h = i16;
        finderCommentResourceLoadingStruct.k();
        g0.INSTANCE.idkeyStat(2091L, z16 ? 2L : 3L, 1L, false);
    }

    public final void q7(boolean z16, int i16, String str, boolean z17, Bundle bundle) {
        String string;
        String str2;
        if (this.f162312r || this.f162332x1) {
            String stringExtra = getIntent().getStringExtra("wxaSessionId");
            int intExtra = getIntent().getIntExtra("wxaScene", 0);
            if (bundle != null) {
                String string2 = bundle.getString("wxappPathWithQuery");
                string = bundle.getString("stat_app_id");
                str2 = string2;
            } else {
                string = "";
                str2 = string;
            }
            com.tencent.mm.plugin.scanner.a.f149319a.b(stringExtra, intExtra, string, this.f162332x1, str2, i16, str, z16, z17, this.f162296k2);
        }
    }

    public void r7() throws IOException {
        if (this.f162336y1) {
            return;
        }
        if (this.f162287f.getSelectedItemPosition() != this.f162294i2 || !this.I) {
            finish();
            overridePendingTransition(0, 0);
            return;
        }
        if (this.f162311q2 || this.f162285e == null) {
            m2.j("MicroMsg.GestureGalleryUI", "isRunningExitAnimation", null);
            return;
        }
        m2.j("MicroMsg.GestureGalleryUI", "runExitAnimation", null);
        int width = this.f162287f.getWidth();
        int height = this.f162287f.getHeight();
        int selectedItemPosition = this.f162287f.getSelectedItemPosition();
        String strC = (String) this.f162282b2.get(selectedItemPosition);
        if (!com.tencent.mm.vfs.w6.k(strC)) {
            strC = this.f162293i.c(strC, this.f162288f2, selectedItemPosition, this.f162309q);
        }
        if (!x8.K0(strC)) {
            BitmapFactory.Options optionsJ0 = x.j0(strC);
            height = (int) ((width / optionsJ0.outWidth) * optionsJ0.outHeight);
            if (height > this.f162287f.getHeight()) {
                if (height < this.f162287f.getHeight() * 2.5d) {
                    this.R = (this.f162287f.getHeight() * this.R) / height;
                }
                height = this.f162287f.getHeight();
            }
        }
        n3 n3Var = this.L;
        n3Var.f197277f = width;
        n3Var.f197278g = height;
        n3Var.e(this.P, this.N, this.Q, this.R);
        float f16 = this.f162302n2;
        if (f16 != 1.0d) {
            this.L.f197285n = 1.0f / f16;
            if (this.f162304o2 != 0 || this.f162308p2 != 0) {
                int width2 = ((int) ((this.f162287f.getWidth() / 2) * (1.0f - this.f162302n2))) + this.f162304o2;
                int height2 = (int) (((this.f162287f.getHeight() / 2) + this.f162308p2) - ((height / 2) * this.f162302n2));
                n3 n3Var2 = this.L;
                n3Var2.f197286o = width2;
                n3Var2.f197287p = height2;
            }
        }
        this.L.d(this.f162287f, this.S, false, new i3() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.10

            /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$10$1 */
            class AnonymousClass1 implements Runnable {
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    View viewC = GestureGalleryUI.this.f162285e.c();
                    if (viewC instanceof MultiTouchImageView) {
                        ((MultiTouchImageView) viewC).i();
                    }
                }
            }

            /* renamed from: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$10$2 */
            class AnonymousClass2 implements Runnable {
                public AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                    GestureGalleryUI.this.finish();
                    GestureGalleryUI.this.overridePendingTransition(0, 0);
                }
            }

            public AnonymousClass10() {
            }

            @Override // com.tencent.mm.ui.tools.i3
            public void a() {
            }

            @Override // com.tencent.mm.ui.tools.i3
            public void onAnimationEnd() {
                GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                gestureGalleryUI.T.post(new Runnable() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.10.2
                    public AnonymousClass2() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                        GestureGalleryUI.this.finish();
                        GestureGalleryUI.this.overridePendingTransition(0, 0);
                    }
                });
                gestureGalleryUI.f162311q2 = false;
            }

            @Override // com.tencent.mm.ui.tools.i3
            public void onAnimationStart() {
                GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                gestureGalleryUI.f162311q2 = true;
                gestureGalleryUI.T.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.10.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        View viewC = GestureGalleryUI.this.f162285e.c();
                        if (viewC instanceof MultiTouchImageView) {
                            ((MultiTouchImageView) viewC).i();
                        }
                    }
                }, 20L);
            }
        }, null);
    }

    public final void s7(ImageAdapter.ViewHolder viewHolder, int i16, String str) {
        if (viewHolder != null) {
            if (str.equals(((AppBrandMediaSource) ((ArrayList) this.f162284d2).get(this.f162292h2)).f64924d)) {
                viewHolder.f162458i.setProgress(i16);
                viewHolder.f162458i.invalidate();
            }
        }
    }

    public final void t7(DownloadVideoScene downloadVideoScene, String str) {
        if (downloadVideoScene != DownloadVideoScene.SHARE_TO_FRIEND) {
            if (downloadVideoScene == DownloadVideoScene.SAVE_LOCAL) {
                ((m70.g) ((b0) n0.c(b0.class))).ga(this, f7(), new a0() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.25
                    public AnonymousClass25() {
                    }

                    @Override // n70.a0
                    public void a(String str2, String str22) {
                        Object[] objArr = {mt4.c.c(str22)};
                        GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                        co.a.makeText(gestureGalleryUI, gestureGalleryUI.getString(R.string.k7b, objArr), 1).show();
                        ((i70.e) ((o) n0.c(o.class))).getClass();
                        mt4.c.f(str22, gestureGalleryUI);
                    }

                    @Override // n70.a0
                    public void b(String str2, String str22) {
                        GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                        co.a.makeText(gestureGalleryUI, gestureGalleryUI.getString(R.string.k7a), 1).show();
                    }
                });
                return;
            }
            return;
        }
        r6 r6Var = new r6(z7.a(str));
        long jZ = r6Var.m() ? r6Var.z() : -1L;
        m2.j("MicroMsg.GestureGalleryUI", "send video to file size :%d, MaxSendVideoSize:%d", Long.valueOf(jZ), Long.valueOf(ho.c.k()));
        if (jZ <= 0) {
            e1.x(getContext(), getString(R.string.fje), "", getString(R.string.fz1), null);
            return;
        }
        if (jZ > ho.c.k()) {
            e1.x(getContext(), getString(R.string.fjz), "", getString(R.string.fz1), null);
            return;
        }
        m2.j("MicroMsg.GestureGalleryUI", "select contact in SelectConversationUI", null);
        String strF7 = f7();
        ((ds2.b0) n0.c(ds2.b0.class)).getClass();
        rz4.a aVar = new rz4.a();
        aVar.s(strF7 != null ? strF7 : "");
        ds2.b0 b0Var = (ds2.b0) n0.c(ds2.b0.class);
        AppCompatActivity context = getContext();
        r rVarA = r.a(1);
        rVarA.f215819d.f215830a = 9;
        ((d0) b0Var).da(context, aVar, rVarA);
    }

    public final void u7(String str) {
        if (str == null || str.length() == 0 || xp4.i1.m(this.mController, str, null, true, "", new com.tencent.mm.ui.widget.dialog.g() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.29

            /* renamed from: a */
            public final /* synthetic */ String f162401a;

            public AnonymousClass29(String str2) {
                str = str2;
            }

            @Override // com.tencent.mm.ui.widget.dialog.g
            public void a(boolean z16, String str2, int i16) throws Throwable {
                if (z16) {
                    if (q0.g() != null) {
                        ((x7) q0.g()).getClass();
                        SnsMethodCalculate.markStartTimeMs("shareImg", "com.tencent.mm.plugin.sns.model.UploadManager");
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(l4.ma());
                        String str22 = str;
                        sb6.append(k.g(str22.getBytes()));
                        String string = sb6.toString();
                        com.tencent.mm.vfs.w6.c(str22, string);
                        h8 h8Var = new h8(1, null);
                        h8Var.s(str2);
                        h8Var.N(6);
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(new u0(string, 2));
                        h8Var.V(linkedList);
                        h8Var.i();
                        SnsMethodCalculate.markEndTimeMs("shareImg", "com.tencent.mm.plugin.sns.model.UploadManager");
                        ((x7) q0.g()).d();
                    }
                    GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                    e1.S(gestureGalleryUI, gestureGalleryUI.getResources().getString(R.string.yi));
                }
            }
        }) != null) {
            return;
        }
        m2.e("MicroMsg.GestureGalleryUI", "doTimeline fail, cannot show dialog", null);
    }

    public final boolean v7() {
        return this.f162334y && !x8.L0(this.f162337z);
    }

    public final boolean w7(String str, int i16, AppBrandMediaSource appBrandMediaSource) {
        boolean zK = com.tencent.mm.vfs.w6.k(str);
        if (!zK) {
            zK = com.tencent.mm.vfs.w6.k(d7.b(str, i16));
        }
        boolean z16 = (zK || appBrandMediaSource == null || x8.K0(appBrandMediaSource.f64927g)) ? false : true;
        m2.j("MicroMsg.GestureGalleryUI", "url:%s, showImageThumb:%b", str, Boolean.valueOf(z16));
        return z16;
    }

    public final void x7() {
        if (this.f162330x == null) {
            this.f162330x = new i1((Context) getContext(), this.E1, false);
        }
        int i16 = this.E1;
        if (i16 == 1) {
            i1 i1Var = this.f162330x;
            i1Var.f198461i = new o4() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.12
                public AnonymousClass12() {
                }

                @Override // tw4.o4
                public void onCreateMMMenu(g4 g4Var) throws JSONException {
                    GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                    gestureGalleryUI.f162330x.o(null);
                    g4Var.clear();
                    if (!gestureGalleryUI.f162331x0) {
                        g4Var.a(1, R.string.hr_);
                        if (gestureGalleryUI.l7(gestureGalleryUI.f162292h2)) {
                            g4Var.a(2, R.string.i8d);
                        } else {
                            g4Var.a(2, R.string.i89);
                        }
                        g4Var.a(3, R.string.hjg);
                    }
                    if ((gestureGalleryUI.X || gestureGalleryUI.k7()) && !x8.K0(gestureGalleryUI.f162291h)) {
                        g4Var.a(4, R.string.b2e);
                        gestureGalleryUI.Y.c();
                    }
                    if (gestureGalleryUI.j7()) {
                        g4Var.g(12, gestureGalleryUI.getString(R.string.b2c), R.raw.icons_outlined_ocr);
                        GestureGalleryUI.M6(gestureGalleryUI, 2);
                    }
                    if (!gestureGalleryUI.f162312r && !((w6) rg0.j1.s(w6.class)).isTeenMode()) {
                        if (((sb0.e) ((p0) n0.c(p0.class))).ma(gestureGalleryUI.f162300m2 ? 8 : 7, 2)) {
                            g4Var.add(0, 13, 0, ((sb0.e) ((p0) n0.c(p0.class))).ga(gestureGalleryUI.f162300m2 ? 8 : 7, 2));
                            gestureGalleryUI.W6(2);
                        } else {
                            g4Var.add(0, 6, 0, gestureGalleryUI.getString(R.string.cg4));
                        }
                        gestureGalleryUI.a7(15);
                    }
                    if (gestureGalleryUI.v7()) {
                        View viewC = ((ScanCodeSheetItemLogic) gestureGalleryUI.W).c(new View.OnClickListener() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.28
                            public AnonymousClass28() {
                            }

                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) throws Resources.NotFoundException {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(view);
                                Object[] array = arrayList.toArray();
                                arrayList.clear();
                                ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                                GestureGalleryUI.R6(GestureGalleryUI.this);
                                ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryUI$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                            }
                        }, gestureGalleryUI.f162337z, gestureGalleryUI.h7(), 8);
                        gestureGalleryUI.f162330x.o(viewC);
                        if (viewC instanceof ViewTitleWithAnimation) {
                            if (g4Var.size() > 1) {
                                ((ViewTitleWithAnimation) viewC).setTopPaddingVisibility(0);
                            } else {
                                ((ViewTitleWithAnimation) viewC).setTopPaddingVisibility(8);
                            }
                        }
                    }
                }
            };
            i1Var.f198469q = new t4() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.13
                public AnonymousClass13() {
                }

                @Override // tw4.t4
                public void onMMMenuItemSelected(MenuItem menuItem, int i162) throws JSONException, Resources.NotFoundException {
                    int itemId = menuItem.getItemId();
                    GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                    if (itemId == 12) {
                        j jVar = gestureGalleryUI.Y;
                        MMGestureGallery mMGestureGallery = gestureGalleryUI.f162287f;
                        jVar.b(mMGestureGallery, mMGestureGallery.getSelectedView(), gestureGalleryUI.f162291h);
                        GestureGalleryUI.M6(gestureGalleryUI, 1);
                    }
                    if (itemId == 13) {
                        int i17 = GestureGalleryUI.f162279y2;
                        gestureGalleryUI.X6(7, null);
                        GestureGalleryUI.K6(gestureGalleryUI, 2);
                        return;
                    }
                    switch (itemId) {
                        case 1:
                            GestureGalleryUI.N6(gestureGalleryUI);
                            GestureGalleryUI.O6(gestureGalleryUI, 1);
                            break;
                        case 2:
                            GestureGalleryUI.P6(gestureGalleryUI);
                            GestureGalleryUI.O6(gestureGalleryUI, 2);
                            break;
                        case 3:
                            GestureGalleryUI.O6(gestureGalleryUI, 3);
                            GestureGalleryUI.Q6(gestureGalleryUI);
                            break;
                        case 4:
                            if (i9.ContextTranslate.k(gestureGalleryUI.getContext(), null)) {
                                int i18 = GestureGalleryUI.f162279y2;
                                gestureGalleryUI.X6(6, null);
                                gestureGalleryUI.Y.d();
                                break;
                            }
                            break;
                        case 5:
                            GestureGalleryUI.R6(gestureGalleryUI);
                            break;
                        case 6:
                            int i19 = GestureGalleryUI.f162279y2;
                            gestureGalleryUI.X6(7, null);
                            GestureGalleryUI.L6(gestureGalleryUI, 15);
                            break;
                    }
                }
            };
        } else if (i16 == 0) {
            i1 i1Var2 = this.f162330x;
            i1Var2.f198461i = new o4() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.14
                public AnonymousClass14() {
                }

                @Override // tw4.o4
                public void onCreateMMMenu(g4 g4Var) {
                    g4Var.clear();
                    GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                    if (!gestureGalleryUI.f162331x0) {
                        g4Var.h(1, gestureGalleryUI.getString(R.string.jdx), R.raw.icons_filled_share, gestureGalleryUI.getResources().getColor(R.color.m));
                        l.g("favorite");
                        g4Var.h(3, gestureGalleryUI.getString(R.string.hjg), R.raw.bottomsheet_icon_fav, 0);
                    }
                    if (gestureGalleryUI.f162312r || ((w6) rg0.j1.s(w6.class)).isTeenMode()) {
                        return;
                    }
                    g4Var.h(6, gestureGalleryUI.getString(R.string.b44), R.raw.icons_filled_search_logo, gestureGalleryUI.getResources().getColor(R.color.ac));
                    gestureGalleryUI.a7(15);
                }
            };
            i1Var2.f198463m = new o4() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.15
                public AnonymousClass15() {
                }

                @Override // tw4.o4
                public void onCreateMMMenu(g4 g4Var) {
                    g4Var.clear();
                    GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                    if (!gestureGalleryUI.f162331x0) {
                        g4Var.g(2, gestureGalleryUI.l7(gestureGalleryUI.f162292h2) ? gestureGalleryUI.getString(R.string.i8d) : gestureGalleryUI.getString(R.string.i89), R.raw.icons_outlined_download);
                    }
                    if ((gestureGalleryUI.X || gestureGalleryUI.k7()) && !x8.K0(gestureGalleryUI.f162291h)) {
                        g4Var.g(4, gestureGalleryUI.getString(R.string.b2f), R.raw.icons_outlined_translate);
                        gestureGalleryUI.Y.c();
                    }
                    if (gestureGalleryUI.j7()) {
                        g4Var.g(12, gestureGalleryUI.getString(R.string.b2c), R.raw.icons_outlined_ocr);
                        GestureGalleryUI.M6(gestureGalleryUI, 2);
                    }
                }
            };
            i1Var2.f198465o = new o4() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.16
                public AnonymousClass16() {
                }

                @Override // tw4.o4
                public void onCreateMMMenu(g4 g4Var) {
                    g4Var.clear();
                    int i162 = GestureGalleryUI.f162279y2;
                    GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                    if (gestureGalleryUI.v7()) {
                        ((ScanCodeSheetItemLogic) gestureGalleryUI.W).e(gestureGalleryUI.f162337z, gestureGalleryUI.h7(), gestureGalleryUI.f162330x, g4Var, 5);
                    }
                }
            };
            i1Var2.f198469q = new t4() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.17
                public AnonymousClass17() {
                }

                @Override // tw4.t4
                public void onMMMenuItemSelected(MenuItem menuItem, int i162) throws JSONException {
                    int itemId = menuItem.getItemId();
                    GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                    if (itemId == 1) {
                        GestureGalleryUI.N6(gestureGalleryUI);
                        GestureGalleryUI.O6(gestureGalleryUI, 1);
                        return;
                    }
                    if (itemId == 3) {
                        GestureGalleryUI.O6(gestureGalleryUI, 3);
                        GestureGalleryUI.Q6(gestureGalleryUI);
                    } else {
                        if (itemId != 6) {
                            return;
                        }
                        int i17 = GestureGalleryUI.f162279y2;
                        gestureGalleryUI.X6(7, null);
                        if (gestureGalleryUI.Z1) {
                            GestureGalleryUI.K6(gestureGalleryUI, 8);
                        } else {
                            GestureGalleryUI.L6(gestureGalleryUI, 15);
                        }
                    }
                }
            };
            i1Var2.f198475t = new t4() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.18
                public AnonymousClass18() {
                }

                @Override // tw4.t4
                public void onMMMenuItemSelected(MenuItem menuItem, int i162) {
                    int itemId = menuItem.getItemId();
                    GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                    if (itemId == 2) {
                        GestureGalleryUI.P6(gestureGalleryUI);
                        GestureGalleryUI.O6(gestureGalleryUI, 2);
                        return;
                    }
                    if (itemId == 4) {
                        if (i9.ContextTranslate.k(gestureGalleryUI.getContext(), null)) {
                            int i17 = GestureGalleryUI.f162279y2;
                            gestureGalleryUI.X6(6, null);
                            gestureGalleryUI.Y.d();
                            return;
                        }
                        return;
                    }
                    if (itemId != 12) {
                        return;
                    }
                    j jVar = gestureGalleryUI.Y;
                    MMGestureGallery mMGestureGallery = gestureGalleryUI.f162287f;
                    jVar.b(mMGestureGallery, mMGestureGallery.getSelectedView(), gestureGalleryUI.f162291h);
                    GestureGalleryUI.M6(gestureGalleryUI, 1);
                }
            };
            i1Var2.f198481w = new t4() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.19
                public AnonymousClass19() {
                }

                @Override // tw4.t4
                public void onMMMenuItemSelected(MenuItem menuItem, int i162) throws Resources.NotFoundException {
                    GestureGalleryUI.R6(GestureGalleryUI.this);
                }
            };
        }
        final HashMap map = new HashMap();
        map.put("comment_id", ah0.v.t(this.I1));
        map.put("feed_id", ah0.v.t(this.J1));
        final HashMap map2 = new HashMap(map);
        map2.put("page_name", "image_detail_long_press_half_screen");
        this.f162330x.p(new y0() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.20

            /* renamed from: d */
            public final /* synthetic */ HashMap f162383d;

            public AnonymousClass20(final HashMap map22) {
                map = map22;
            }

            @Override // com.tencent.mm.ui.widget.dialog.y0
            public void onDismiss() {
                int i162 = GestureGalleryUI.f162279y2;
                GestureGalleryUI gestureGalleryUI = GestureGalleryUI.this;
                gestureGalleryUI.X6(5, null);
                gestureGalleryUI.A = null;
                gestureGalleryUI.f162337z.clear();
                gestureGalleryUI.f162330x = null;
                ((ScanCodeSheetItemLogic) gestureGalleryUI.W).n();
                if (gestureGalleryUI.H1 == 1) {
                    ((kq1.a) ((v) n0.c(v.class))).Qb("page_out", null, map, 1, false);
                }
            }
        });
        if (this.H1 == 1) {
            i1 i1Var3 = this.f162330x;
            i1Var3.f198464n = new o4() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$$h
                @Override // tw4.o4
                public final void onCreateMMMenu(g4 g4Var) {
                    GestureGalleryUI gestureGalleryUI = this.f162349d;
                    if (gestureGalleryUI.l7(gestureGalleryUI.f162292h2)) {
                        return;
                    }
                    ((com.tencent.mm.pluginsdk.forward.m) gestureGalleryUI.S1).aa(gestureGalleryUI.getContext(), g4Var, gestureGalleryUI.f162330x);
                }
            };
            i1Var3.f198477u = new t4() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$$i
                @Override // tw4.t4
                public final void onMMMenuItemSelected(MenuItem menuItem, int i17) {
                    final GestureGalleryUI gestureGalleryUI = this.f162350d;
                    ((com.tencent.mm.pluginsdk.forward.m) gestureGalleryUI.S1).Fa((h4) menuItem, new di5.l() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$$d
                        @Override // di5.l
                        public final Object invoke(Object obj) {
                            String str = (String) obj;
                            int i18 = GestureGalleryUI.f162279y2;
                            GestureGalleryUI gestureGalleryUI2 = gestureGalleryUI;
                            gestureGalleryUI2.getClass();
                            GestureGalleryUI.AnonymousClass21 anonymousClass21 = new com.tencent.mm.ui.widget.dialog.g() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.21

                                /* renamed from: a */
                                public final /* synthetic */ String f162385a;

                                public AnonymousClass21(String str2) {
                                    str = str2;
                                }

                                @Override // com.tencent.mm.ui.widget.dialog.g
                                public void a(boolean z16, String str2, int i162) {
                                    if (z16) {
                                        lq4.b.f299301a.a(str, str2, 0);
                                        z0 z0VarA = s1.a();
                                        GestureGalleryUI gestureGalleryUI3 = GestureGalleryUI.this;
                                        ((u5) z0VarA).ya(gestureGalleryUI3.getContext(), str, gestureGalleryUI3.f162291h, 0, "", "", null);
                                        com.tencent.mm.ui.widget.snackbar.j.b(gestureGalleryUI3.getContext().getString(R.string.fw6), null, gestureGalleryUI3.getContext(), null, null);
                                    }
                                }
                            };
                            ((ds2.b0) n0.c(ds2.b0.class)).getClass();
                            ey4.a aVar = new ey4.a();
                            aVar.s(gestureGalleryUI2.f162291h);
                            t tVar = new t();
                            tVar.f215825a = anonymousClass21;
                            ((b45.b0) n0.c(b45.b0.class)).aa(gestureGalleryUI2.getContext(), aVar, str2, tVar);
                            return null;
                        }
                    });
                }
            };
            i1Var3.f198455e = new com.tencent.mm.ui.widget.dialog.z0() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$$j
                @Override // com.tencent.mm.ui.widget.dialog.z0
                public final void onShow() {
                    HashMap map3 = map22;
                    int i17 = GestureGalleryUI.f162279y2;
                    ((kq1.a) ((v) n0.c(v.class))).Qb("page_in", null, map3, 1, false);
                }
            };
            final HashMap map3 = new HashMap();
            map3.put(4, "translate_button");
            map3.put(12, "ocr_button");
            map3.put(2, "save_image_to_local");
            map3.put(6, "search_button");
            map3.put(3, "finder_forward_menu_fav");
            map3.put(1, "finder_forward_share_to_chat");
            this.f162330x.f198483x = new tw4.r4() { // from class: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI$$k
                @Override // tw4.r4
                public final void a(View view, int i17, MenuItem menuItem) {
                    int i18 = GestureGalleryUI.f162279y2;
                    String str = (String) map3.get(Integer.valueOf(menuItem.getItemId()));
                    if (str == null && (menuItem instanceof v5)) {
                        str = "quick_forward_avatar";
                    }
                    if (str != null) {
                        kq1.a aVar = (kq1.a) ((v) n0.c(v.class));
                        aVar.pe(view, str);
                        aVar.xd(view, 40, 1, false);
                        aVar.Xd(view, map);
                    }
                }
            };
        }
        if (!getContext().isFinishing()) {
            if (!this.f162331x0 || v7() || k7() || j7()) {
                this.f162330x.u();
            }
        }
        if (this.f162334y && x8.L0(this.f162337z) && n8.e().o() != 0) {
            RecogQBarOfImageFileEvent recogQBarOfImageFileEvent = new RecogQBarOfImageFileEvent();
            recogQBarOfImageFileEvent.f52008g.f212627a = System.currentTimeMillis();
            dq dqVar = recogQBarOfImageFileEvent.f52008g;
            dqVar.f212628b = this.f162291h;
            dqVar.f212630d = new HashSet(this.D);
            dq dqVar2 = recogQBarOfImageFileEvent.f52008g;
            dqVar2.f212631e = true;
            dqVar2.f212632f = 2;
            this.B = this.f162291h;
            recogQBarOfImageFileEvent.e();
            this.C1 = Long.valueOf(System.currentTimeMillis());
        }
    }

    public final void y7() {
        PlayProgressTask playProgressTask = this.f162329w2;
        if (playProgressTask != null) {
            playProgressTask.f162462d = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void z7(int r5) {
        /*
            r4 = this;
            r4.g7()
            android.view.View r0 = r4.M
            r1 = 2131300487(0x7f091087, float:1.8219005E38)
            android.view.View r0 = r0.findViewById(r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            if (r0 == 0) goto L6a
            java.util.ArrayList r1 = r4.X1
            if (r1 == 0) goto L6a
            android.content.res.Resources r1 = r4.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            float r1 = r1.density
            r2 = 1086324736(0x40c00000, float:6.0)
            float r1 = r1 * r2
            int r1 = (int) r1
            android.content.res.Resources r2 = r4.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            float r2 = r2.density
            r3 = 1090519040(0x41000000, float:8.0)
            float r2 = r2 * r3
            int r2 = (int) r2
            java.util.ArrayList r3 = r4.X1
            int r3 = r3.size()
            if (r5 >= r3) goto L5a
            java.util.ArrayList r3 = r4.X1
            java.lang.Object r5 = r3.get(r5)
            com.tencent.mm.plugin.websearch.api.circlesearch.CircleSearchInfo r5 = (com.tencent.mm.plugin.websearch.api.circlesearch.CircleSearchInfo) r5
            if (r5 == 0) goto L5a
            java.lang.String r5 = r5.f171456h
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r5)
            if (r3 != 0) goto L5a
            r0.setText(r5)
            r5 = 0
            r0.setVisibility(r5)
            r4.g7()
            android.view.View r3 = r4.M
            r3.setPadding(r2, r1, r2, r1)
            goto L5b
        L5a:
            r5 = 1
        L5b:
            if (r5 == 0) goto L6a
            r5 = 8
            r0.setVisibility(r5)
            r4.g7()
            android.view.View r5 = r4.M
            r5.setPadding(r1, r1, r1, r1)
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI.z7(int):void");
    }
}
