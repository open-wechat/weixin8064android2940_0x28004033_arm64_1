package com.tencent.mm.plugin.game.chatroom.ui;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import bu2.y;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.sdk.platformtools.MMNativeJpeg;
import com.tencent.mm.sdk.platformtools.l1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u1;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.base.WxImageView;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import rg0.a2;
import xv.z;

@a2
@tw4.a(3)
@p55.d(0)
/* loaded from: classes13.dex */
public class GameImagePreviewUI extends MMActivity {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f130416r = 0;

    /* renamed from: e, reason: collision with root package name */
    public GestureDetector f130417e;

    /* renamed from: f, reason: collision with root package name */
    public gu2.e f130418f;

    /* renamed from: g, reason: collision with root package name */
    public String f130419g;

    /* renamed from: h, reason: collision with root package name */
    public String f130420h;

    /* renamed from: i, reason: collision with root package name */
    public String f130421i;

    /* renamed from: m, reason: collision with root package name */
    public String f130422m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f130423n = true;

    /* renamed from: o, reason: collision with root package name */
    public i1 f130424o;

    /* renamed from: p, reason: collision with root package name */
    public String f130425p;

    /* renamed from: q, reason: collision with root package name */
    public String f130426q;

    public final Bitmap K6(String str) {
        if (str == null) {
            return null;
        }
        m2.j("MicroMsg.GameImagePreviewUI", str, null);
        Bitmap bitmapE = vu0.a.b().e(str + "_" + w6.l(str));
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
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/ui/GameImagePreviewUI", "extractBitmap", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile((String) arrayList.get(0), (BitmapFactory.Options) arrayList.get(1));
        ie0.a.e(obj, bitmapDecodeFile, "com/tencent/mm/plugin/game/chatroom/ui/GameImagePreviewUI", "extractBitmap", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        m2.j("MicroMsg.GameImagePreviewUI", String.valueOf(options.outWidth) + ", " + String.valueOf(options.outHeight), null);
        if (bitmapDecodeFile != null) {
            m2.j("MicroMsg.GameImagePreviewUI", "recycle bitmap:%s", bitmapDecodeFile.toString());
            bitmapDecodeFile.recycle();
        }
        Bitmap bitmapD0 = x.d0(str);
        if (bitmapD0 == null && MMNativeJpeg.IsJpegFile(str) && MMNativeJpeg.isProgressive(str)) {
            bitmapD0 = MMNativeJpeg.decodeAsBitmap(str);
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(bitmapD0 == null);
            m2.j("MicroMsg.GameImagePreviewUI", "Progressive jpeg, result isNull:%b", objArr);
        }
        if (bitmapD0 == null) {
            m2.e("MicroMsg.GameImagePreviewUI", "getSuitableBmp fail, temBmp is null, filePath = ".concat(str), null);
            return null;
        }
        vu0.a.b().o(str + "_" + w6.l(str), bitmapD0);
        return bitmapD0;
    }

    public final void L6(String str, boolean z16) {
        Bitmap bitmapK6;
        boolean z17;
        if (x8.K0(str)) {
            return;
        }
        try {
            this.f130418f.f256131d.setVisibility(8);
            this.f130418f.f256129b.setVisibility(8);
            this.f130418f.f256132e.setVisibility(8);
            this.f130418f.f256130c.setVisibility(8);
            int i16 = 1;
            if (oa5.a.d(str)) {
                bitmapK6 = null;
                z17 = true;
            } else {
                bitmapK6 = K6(str);
                z17 = false;
            }
            if (!((bitmapK6 == null || bitmapK6.isRecycled() || (bitmapK6.getWidth() <= 1024 && bitmapK6.getHeight() <= 1024)) ? false : true) && y1.c(str)) {
                try {
                    this.f130418f.f256129b.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                    this.f130418f.f256129b.setVisibility(0);
                    this.f130418f.f256129b.setImageFilePath(str);
                } catch (Exception e16) {
                    m2.n("MicroMsg.GameImagePreviewUI", e16, "", new Object[0]);
                    this.f130418f.f256129b.setVisibility(0);
                    this.f130418f.f256129b.setImageBitmap(bitmapK6);
                }
            } else if (bitmapK6 != null && !bitmapK6.isRecycled()) {
                this.f130418f.f256129b.setVisibility(8);
                MultiTouchImageView multiTouchImageView = this.f130418f.f256130c;
                multiTouchImageView.setEnabled(true);
                int width = bitmapK6.getWidth();
                int height = bitmapK6.getHeight();
                boolean z18 = l1.f182313a;
                int i17 = u1.f182526a.f182551a;
                if (width < i17 && height < i17) {
                    i16 = 0;
                }
                if (multiTouchImageView.getLayerType() != i16) {
                    multiTouchImageView.setLayerType(i16, null);
                }
                multiTouchImageView.setEnableHorLongBmpMode(false);
                int width2 = bitmapK6.getWidth();
                int height2 = bitmapK6.getHeight();
                multiTouchImageView.f186055o = width2;
                multiTouchImageView.f186056p = height2;
                multiTouchImageView.setImageBitmap(bitmapK6);
                multiTouchImageView.setVisibility(0);
            } else if (!z17) {
                m2.e("MicroMsg.GameImagePreviewUI", "load image failed", null);
            } else if (this.f130418f.f256132e.getVisibility() == 8) {
                M6(this.f130418f.f256132e, str);
            }
            if (z16) {
                return;
            }
            this.f130425p = str;
        } catch (Exception unused) {
            m2.j("MicroMsg.GameImagePreviewUI", "Catch Exception", null);
        }
    }

    public final void M6(WxImageView wxImageView, String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        Bitmap bitmapD = com.tencent.mm.graphics.e.d(str, options);
        if (bitmapD != null) {
            bitmapD.recycle();
        }
        wxImageView.setVisibility(0);
        wxImageView.setOnLongClickListener(new h(this));
        wxImageView.setOrientation(com.tencent.mm.sdk.platformtools.l.a(str));
        int i16 = options.outWidth;
        int i17 = options.outHeight;
        wxImageView.f64221h = i16;
        wxImageView.f64222i = i17;
        wxImageView.i();
        wxImageView.t(str, null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.f130417e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/ui/GameImagePreviewUI", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/plugin/game/chatroom/ui/GameImagePreviewUI", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFlags(1024, 1024);
        getWindow().addFlags(67108864);
        fullScreenNoTitleBar(true);
        this.f130417e = new GestureDetector(new d(this));
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.bge, (ViewGroup) null, false);
        int i16 = R.id.h88;
        MMAnimateView mMAnimateView = (MMAnimateView) q5.b.a(viewInflate, R.id.h88);
        if (mMAnimateView != null) {
            i16 = R.id.jut;
            MultiTouchImageView multiTouchImageView = (MultiTouchImageView) q5.b.a(viewInflate, R.id.jut);
            if (multiTouchImageView != null) {
                i16 = R.id.lc6;
                ProgressBar progressBar = (ProgressBar) q5.b.a(viewInflate, R.id.lc6);
                if (progressBar != null) {
                    i16 = R.id.pr8;
                    WxImageView wxImageView = (WxImageView) q5.b.a(viewInflate, R.id.pr8);
                    if (wxImageView != null) {
                        RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
                        this.f130418f = new gu2.e(relativeLayout, mMAnimateView, multiTouchImageView, progressBar, wxImageView);
                        setContentView(relativeLayout);
                        this.f130419g = getIntent().getStringExtra("img_aeskey");
                        this.f130420h = getIntent().getStringExtra("img_url");
                        this.f130421i = getIntent().getStringExtra("img_md5");
                        this.f130426q = getIntent().getStringExtra("img_thumb");
                        String strM = y.m(this.f130420h, false);
                        if (x8.K0(strM) || !w6.k(strM)) {
                            if (!x8.K0(this.f130426q) && w6.k(this.f130426q)) {
                                L6(this.f130426q, true);
                            }
                            this.f130422m = nu2.c.a(false, this.f130420h, this.f130419g, this.f130421i, new e(this));
                        } else {
                            this.f130423n = false;
                            L6(strM, false);
                        }
                        this.f130418f.f256132e.setOnImageLoadEventListener(new g(this));
                        if (this.f130423n) {
                            this.f130418f.f256131d.setVisibility(0);
                            return;
                        }
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f130422m != null) {
            ((wv.l) ((z) n0.c(z.class))).ga(this.f130422m);
        }
    }
}
