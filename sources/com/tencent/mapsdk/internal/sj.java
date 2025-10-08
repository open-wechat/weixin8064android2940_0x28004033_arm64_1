package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.map.tools.net.NetManager;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.eu;
import com.tencent.mapsdk.internal.ko;
import com.tencent.mapsdk.internal.kp;
import com.tencent.mapsdk.internal.qs.AnonymousClass1;
import com.tencent.mapsdk.vector.VectorMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes11.dex */
public final class sj extends es {

    /* renamed from: aa */
    private static final int f32809aa = 6;

    /* renamed from: ad */
    private static final float f32810ad = 0.7f;

    /* renamed from: ae */
    private static final float f32811ae = 1.3f;

    /* renamed from: f */
    public static final float[] f32812f = {1000000.0f, 500000.0f, 200000.0f, 100000.0f, 50000.0f, 25000.0f, 20000.0f, 10000.0f, 5000.0f, 2000.0f, 1000.0f, 500.0f, 200.0f, 100.0f, 50.0f, 20.0f, 10.0f, 5.0f, 2.0f, 1.0f};
    private volatile boolean A;
    private gb B;
    private boolean C;
    private Context D;
    private Bitmap E;
    private Bitmap F;
    private e Z;

    /* renamed from: a */
    public ImageView f32814a;

    /* renamed from: ab */
    private LinearLayout f32815ab;

    /* renamed from: af */
    private Animation f32817af;

    /* renamed from: ai */
    private kp.a f32820ai;

    /* renamed from: aj */
    private final tr f32821aj;

    /* renamed from: j */
    public float f32830j;

    /* renamed from: k */
    public int f32831k;

    /* renamed from: l */
    public double f32832l;

    /* renamed from: o */
    public LinearLayout f32835o;

    /* renamed from: p */
    public final int f32836p;

    /* renamed from: u */
    public qs f32841u;

    /* renamed from: x */
    private Bitmap f32844x;

    /* renamed from: y */
    private Rect f32845y;

    /* renamed from: z */
    private boolean f32846z;

    /* renamed from: v */
    private final int f32842v = 500;

    /* renamed from: w */
    private final int f32843w = 1000;
    private eu.b G = eu.b.RIGHT_BOTTOM;
    private eu.b H = eu.b.LEFT_BOTTOM;

    /* renamed from: b */
    public boolean f32823b = true;

    /* renamed from: c */
    public float[] f32824c = {-1.0f, -1.0f, -1.0f, -1.0f};
    private int[] I = {-1, -1, -1, -1};

    /* renamed from: J */
    private int[] f32813J = {-1, -1, -1, -1};
    private int[] K = new int[eu.a.values().length];
    private int[] L = new int[eu.a.values().length];
    private float[] M = {0.02f, 0.02f, 0.012f, 0.012f};
    private float[] N = {0.022f, 0.022f, 0.0125f, 0.0125f};
    private float[] O = {0.0185f, 0.0185f, 0.0104f, 0.0104f};

    /* renamed from: d */
    public int f32825d = 0;
    private int P = 0;
    private int Q = 0;
    private int R = 0;
    private int S = 0;
    private int T = 0;
    private final List<sn> U = new CopyOnWriteArrayList();
    private final ConcurrentHashMap<String, Bitmap> V = new ConcurrentHashMap<>();
    private final List<String> W = new CopyOnWriteArrayList();
    private String X = null;

    /* renamed from: e */
    public int f32826e = 0;

    /* renamed from: g */
    public float f32827g = 0.0f;

    /* renamed from: h */
    public String f32828h = "50\u7c73";
    private int Y = 26;

    /* renamed from: i */
    public int f32829i = 109;

    /* renamed from: m */
    public boolean f32833m = true;

    /* renamed from: n */
    public boolean f32834n = false;

    /* renamed from: ac */
    private final int f32816ac = 18;

    /* renamed from: q */
    public float f32837q = Float.MIN_VALUE;

    /* renamed from: r */
    public List<c> f32838r = new ArrayList();

    /* renamed from: ag */
    private int f32818ag = -1;

    /* renamed from: ah */
    private int f32819ah = -1;

    /* renamed from: s */
    public int f32839s = -1;

    /* renamed from: t */
    public int f32840t = -1;

    /* renamed from: ak */
    private boolean f32822ak = true;

    /* renamed from: com.tencent.mapsdk.internal.sj$1 */
    public class AnonymousClass1 implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ tr f32847a;

        public AnonymousClass1(tr trVar) {
            trVar = trVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (sj.this.f32820ai == null) {
                sj sjVar = sj.this;
                sjVar.f32820ai = kp.a(sjVar.D, null, " ", 0);
            }
            LogUtil.a(trVar.f30456f).a(sj.this.D, sj.this.f32820ai);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.sj$2 */
    public class AnonymousClass2 implements View.OnLongClickListener {

        /* renamed from: a */
        final /* synthetic */ tr f32849a;

        public AnonymousClass2(tr trVar) {
            trVar = trVar;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            return go.a(trVar.d_);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.sj$3 */
    public class AnonymousClass3 implements Animation.AnimationListener {
        public AnonymousClass3() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            sj.this.d(false);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            sj.this.d(true);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.sj$4 */
    public class AnonymousClass4 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f32852a;

        public AnonymousClass4(boolean z16) {
            z = z16;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (sj.this.Z == null) {
                return;
            }
            e.a(sj.this.Z, z);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.sj$5 */
    public class AnonymousClass5 implements Runnable {
        public AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            tr trVar = sj.this.f32821aj;
            float f16 = sj.this.f32827g;
            TencentMap.OnScaleViewChangedListener onScaleViewChangedListener = trVar.A;
            if (onScaleViewChangedListener != null) {
                onScaleViewChangedListener.onScaleViewChanged(f16);
            }
            trVar.f33615n.f30220j.onScaleViewChanged(f16);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.sj$6 */
    public static /* synthetic */ class AnonymousClass6 {

        /* renamed from: a */
        static final /* synthetic */ int[] f32855a;

        static {
            int[] iArr = new int[eu.b.values().length];
            f32855a = iArr;
            try {
                iArr[eu.b.LEFT_BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32855a[eu.b.CENTER_BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32855a[eu.b.RIGHT_BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32855a[eu.b.LEFT_TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f32855a[eu.b.CENTER_TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f32855a[eu.b.RIGHT_TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static class a extends ko.g<Bitmap> {

        /* renamed from: a */
        private final WeakReference<sj> f32856a;

        /* renamed from: b */
        private String f32857b;

        /* renamed from: c */
        private String f32858c;

        public a(sj sjVar, String str, String str2) {
            this.f32856a = new WeakReference<>(sjVar);
            this.f32857b = str;
            this.f32858c = str2;
        }

        private Bitmap a() {
            sj sjVar;
            WeakReference<sj> weakReference = this.f32856a;
            Bitmap bitmapDecodeByteArray = null;
            if (weakReference != null && (sjVar = weakReference.get()) != null) {
                File file = new File(sj.a(sjVar, this.f32858c));
                LogUtil.c(kx.f31660w, "Logo[" + this.f32858c + "] request url[" + this.f32857b + "]...");
                LogUtil.c(kx.f31660w, "Logo[" + this.f32858c + "] save to[" + file + "]...");
                NetResponse netResponseDownloadTo = NetManager.getInstance().builder().url(this.f32857b).downloadTo(file);
                if (netResponseDownloadTo != null && netResponseDownloadTo.available()) {
                    byte[] bArr = netResponseDownloadTo.data;
                    int length = bArr.length;
                    LogUtil.c(kx.f31660w, "Logo[" + this.f32858c + "] request url ok! bitmap size[" + length + "]...");
                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, length);
                    if (bitmapDecodeByteArray != null) {
                        sjVar.V.put(this.f32858c, bitmapDecodeByteArray);
                    }
                }
            }
            return bitmapDecodeByteArray;
        }

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Object call() {
            sj sjVar;
            WeakReference<sj> weakReference = this.f32856a;
            Bitmap bitmapDecodeByteArray = null;
            if (weakReference != null && (sjVar = weakReference.get()) != null) {
                File file = new File(sj.a(sjVar, this.f32858c));
                LogUtil.c(kx.f31660w, "Logo[" + this.f32858c + "] request url[" + this.f32857b + "]...");
                LogUtil.c(kx.f31660w, "Logo[" + this.f32858c + "] save to[" + file + "]...");
                NetResponse netResponseDownloadTo = NetManager.getInstance().builder().url(this.f32857b).downloadTo(file);
                if (netResponseDownloadTo != null && netResponseDownloadTo.available()) {
                    byte[] bArr = netResponseDownloadTo.data;
                    int length = bArr.length;
                    LogUtil.c(kx.f31660w, "Logo[" + this.f32858c + "] request url ok! bitmap size[" + length + "]...");
                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, length);
                    if (bitmapDecodeByteArray != null) {
                        sjVar.V.put(this.f32858c, bitmapDecodeByteArray);
                    }
                }
            }
            return bitmapDecodeByteArray;
        }
    }

    public static class b extends ko.a<Bitmap> {

        /* renamed from: a */
        private WeakReference<sj> f32859a;

        /* renamed from: b */
        private String f32860b;

        public b(sj sjVar, String str) {
            this.f32859a = new WeakReference<>(sjVar);
            this.f32860b = str;
        }

        private void a(Bitmap bitmap) {
            WeakReference<sj> weakReference;
            sj sjVar;
            if (bitmap == null || (weakReference = this.f32859a) == null || (sjVar = weakReference.get()) == null) {
                return;
            }
            ks.a(new File(sj.a(sjVar, this.f32860b)), new File(sjVar.a(this.f32860b)));
            if (this.f32860b.equals(sjVar.X) || TextUtils.isEmpty(sjVar.X)) {
                LogUtil.c(kx.f31660w, "Logo[" + this.f32860b + "] set from net");
                sjVar.a(bitmap);
            }
            sjVar.W.remove(this.f32860b);
        }

        @Override // com.tencent.mapsdk.internal.ko.a, com.tencent.map.tools.Callback
        public final /* synthetic */ void callback(Object obj) {
            WeakReference<sj> weakReference;
            sj sjVar;
            Bitmap bitmap = (Bitmap) obj;
            if (bitmap == null || (weakReference = this.f32859a) == null || (sjVar = weakReference.get()) == null) {
                return;
            }
            ks.a(new File(sj.a(sjVar, this.f32860b)), new File(sjVar.a(this.f32860b)));
            if (this.f32860b.equals(sjVar.X) || TextUtils.isEmpty(sjVar.X)) {
                LogUtil.c(kx.f31660w, "Logo[" + this.f32860b + "] set from net");
                sjVar.a(bitmap);
            }
            sjVar.W.remove(this.f32860b);
        }
    }

    public interface c {
        void a(View view, Rect rect, boolean z16);

        void a(sj sjVar);

        void b(View view, Rect rect, boolean z16);

        void c();
    }

    public static final class d extends Enum<d> {

        /* renamed from: a */
        public static final int f32861a = 1;

        /* renamed from: b */
        public static final int f32862b = 2;

        /* renamed from: c */
        private static final /* synthetic */ int[] f32863c = {1, 2};

        private d(String str, int i16) {
            super(str, i16);
        }

        private static int[] a() {
            return (int[]) f32863c.clone();
        }
    }

    public static class f implements Runnable {

        /* renamed from: a */
        private WeakReference<sj> f32872a;

        public f(sj sjVar) {
            this.f32872a = new WeakReference<>(sjVar);
        }

        @Override // java.lang.Runnable
        public final void run() {
            sj sjVar;
            WeakReference<sj> weakReference = this.f32872a;
            if (weakReference == null || (sjVar = weakReference.get()) == null) {
                return;
            }
            sjVar.a(sj.k(sjVar), (Bundle) null);
        }
    }

    public sj(Context context, tr trVar, int i16) {
        this.f32830j = 1.0f;
        this.D = context;
        this.f32821aj = trVar;
        this.f32836p = i16;
        this.f32830j = context.getResources().getDisplayMetrics().density;
        this.f32814a = new ImageView(context);
        this.Z = new e(this.D);
        if (this.f32830j <= 0.0f) {
            this.f32830j = 1.0f;
        }
        LinearLayout linearLayout = new LinearLayout(this.D);
        this.f32815ab = linearLayout;
        linearLayout.setOrientation(1);
        this.f32815ab.setGravity(16);
        this.f32815ab.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mapsdk.internal.sj.1

            /* renamed from: a */
            final /* synthetic */ tr f32847a;

            public AnonymousClass1(tr trVar2) {
                trVar = trVar2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (sj.this.f32820ai == null) {
                    sj sjVar = sj.this;
                    sjVar.f32820ai = kp.a(sjVar.D, null, " ", 0);
                }
                LogUtil.a(trVar.f30456f).a(sj.this.D, sj.this.f32820ai);
            }
        });
        this.f32815ab.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tencent.mapsdk.internal.sj.2

            /* renamed from: a */
            final /* synthetic */ tr f32849a;

            public AnonymousClass2(tr trVar2) {
                trVar = trVar2;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return go.a(trVar.d_);
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(this.D);
        this.f32835o = linearLayout2;
        linearLayout2.setOrientation(1);
        this.f32835o.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 3;
        this.f32835o.addView(this.Z, layoutParams);
        this.f32835o.setVisibility(8);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        this.f32817af = alphaAnimation;
        alphaAnimation.setDuration(1000L);
        this.f32817af.setStartOffset(500L);
        this.f32817af.setAnimationListener(new AnonymousClass3());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 3;
        this.f32815ab.addView(this.f32814a, layoutParams2);
        so soVar = trVar2.f33611j.f32935b;
        if (soVar != null) {
            a(soVar.c());
        }
    }

    private ViewGroup o() {
        return this.f32821aj.ac();
    }

    private String p() {
        return this.D.getFilesDir().getAbsolutePath() + "/tencentMapSdk/logos";
    }

    private String q() {
        return this.D.getFilesDir().getAbsolutePath() + "/tencentMapSdk/oldLogos";
    }

    private void r() {
        this.V.clear();
    }

    private FrameLayout.LayoutParams s() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        LinearLayout linearLayout = this.f32835o;
        if (linearLayout == null) {
            return layoutParams;
        }
        int measuredWidth = linearLayout.getMeasuredWidth();
        int measuredHeight = this.f32835o.getMeasuredHeight();
        switch (AnonymousClass6.f32855a[this.H.ordinal()]) {
            case 1:
                layoutParams.gravity = 83;
                int[] iArr = this.L;
                int i16 = iArr[eu.a.BOTTOM.f30851e];
                layoutParams.bottomMargin = i16;
                int i17 = iArr[eu.a.LEFT.f30851e];
                layoutParams.leftMargin = i17;
                this.f32840t = (this.P - i16) - measuredHeight;
                this.f32839s = i17;
                return layoutParams;
            case 2:
                layoutParams.gravity = 81;
                int i18 = this.L[eu.a.BOTTOM.f30851e];
                layoutParams.bottomMargin = i18;
                this.f32840t = (this.P - i18) - measuredHeight;
                this.f32839s = (this.f32825d - measuredWidth) / 2;
                return layoutParams;
            case 3:
                layoutParams.gravity = 85;
                int[] iArr2 = this.L;
                int i19 = iArr2[eu.a.BOTTOM.f30851e];
                layoutParams.bottomMargin = i19;
                int i26 = iArr2[eu.a.RIGHT.f30851e];
                layoutParams.rightMargin = i26;
                this.f32840t = (this.P - i19) - measuredHeight;
                this.f32839s = (this.f32825d - i26) - measuredWidth;
                return layoutParams;
            case 4:
                layoutParams.gravity = 51;
                int[] iArr3 = this.L;
                int i27 = iArr3[eu.a.TOP.f30851e];
                layoutParams.topMargin = i27;
                int i28 = iArr3[eu.a.LEFT.f30851e];
                layoutParams.leftMargin = i28;
                this.f32840t = i27;
                this.f32839s = i28;
                return layoutParams;
            case 5:
                layoutParams.gravity = 49;
                int i29 = this.L[eu.a.TOP.f30851e];
                layoutParams.topMargin = i29;
                this.f32840t = i29;
                this.f32839s = (this.f32825d - measuredWidth) / 2;
                return layoutParams;
            case 6:
                layoutParams.gravity = 53;
                int[] iArr4 = this.L;
                int i36 = iArr4[eu.a.TOP.f30851e];
                layoutParams.topMargin = i36;
                int i37 = iArr4[eu.a.RIGHT.f30851e];
                layoutParams.rightMargin = i37;
                this.f32840t = i36;
                this.f32839s = (this.f32825d - i37) - measuredWidth;
                return layoutParams;
            default:
                LogUtil.d("Unknown positionScale:" + this.H);
                return layoutParams;
        }
    }

    private eu.b t() {
        return this.H;
    }

    private void u() {
        h();
    }

    private void v() {
        i();
    }

    private boolean w() {
        return this.f32833m;
    }

    private void x() {
        y();
        this.f32835o.startAnimation(this.f32817af);
    }

    private void y() {
        LinearLayout linearLayout = this.f32835o;
        if (linearLayout == null || this.f32817af == null) {
            return;
        }
        linearLayout.clearAnimation();
        this.f32817af.reset();
    }

    private void z() {
        String str;
        int width = this.f32814a.getWidth();
        if (width <= 0) {
            width = 1000;
        }
        int iCeil = (int) Math.ceil(width / 4.0f);
        int iCeil2 = (int) (Math.ceil((this.f32825d * 3.0f) / 8.0f) - (this.f32830j * 6.0f));
        float[] fArr = f32812f;
        int length = fArr.length;
        int i16 = this.f32831k - this.f32836p;
        if (i16 < 0) {
            i16 = 0;
        }
        if (i16 >= length) {
            i16 = length - 1;
        }
        float f16 = fArr[i16];
        if (this.f32827g != f16) {
            this.f32827g = f16;
            ko.a(new AnonymousClass5());
        }
        float f17 = iCeil;
        double d16 = this.f32832l;
        if (d16 != 0.0d) {
            f17 = (float) (f16 / d16);
        }
        int iRound = Math.round(f17);
        this.f32829i = iRound;
        if (iRound > iCeil2) {
            this.f32829i = iCeil2;
        } else if (iRound < iCeil) {
            this.f32829i = iCeil;
        }
        if (f16 >= 1000.0f) {
            f16 /= 1000.0f;
            str = "\u516c\u91cc";
        } else {
            str = "\u7c73";
        }
        this.f32828h = ((int) f16) + str;
    }

    public final boolean k() {
        return hr.a(this.X) || this.X.contains("tencent") || this.X.contains(sm.f32897d);
    }

    private Bitmap c(String str) throws IOException {
        FileInputStream fileInputStream;
        try {
            File file = new File(a(str));
            if (!file.exists()) {
                kt.a((Closeable) null);
                return null;
            }
            fileInputStream = new FileInputStream(file);
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStream);
                kt.a((Closeable) fileInputStream);
                return bitmapDecodeStream;
            } catch (Throwable unused) {
                kt.a((Closeable) fileInputStream);
                return null;
            }
        } catch (Throwable unused2) {
            fileInputStream = null;
        }
    }

    private void n() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        this.f32817af = alphaAnimation;
        alphaAnimation.setDuration(1000L);
        this.f32817af.setStartOffset(500L);
        this.f32817af.setAnimationListener(new AnonymousClass3());
    }

    @Override // com.tencent.mapsdk.internal.eu
    public final eu.b d() {
        return this.G;
    }

    public final void e() {
        if (!this.f32833m) {
            d(false);
        } else if (this.f32834n) {
            d(true);
            y();
        } else {
            d(true);
            x();
        }
    }

    public final void f() {
        ko.a(new f(this));
    }

    public final void g() {
        LogUtil.c(kx.f31660w, "clearLogoCache..");
        this.V.clear();
        this.W.clear();
        try {
            File file = new File(p());
            if (file.exists()) {
                File file2 = new File(q());
                if (file.renameTo(file2)) {
                    kt.c(file2.getAbsolutePath());
                } else {
                    kt.c(file.getAbsolutePath());
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void h() {
        if (this.f32825d == 0 || this.P == 0) {
            return;
        }
        float f16 = this.Q;
        float f17 = this.f32830j;
        int i16 = (int) ((f16 * f17) / 3.0f);
        int i17 = (int) ((this.R * f17) / 3.0f);
        int[] iArrD = d(i16, i17);
        int i18 = this.S;
        int i19 = iArrD[0];
        if (i18 != i19 || this.T != iArrD[1]) {
            this.S = i19;
            this.T = iArrD[1];
            this.A = true;
        }
        float[] fArr = this.M;
        int i26 = this.f32825d;
        if (i26 >= 1080) {
            fArr = this.O;
        } else if (i26 >= 720) {
            fArr = this.N;
        }
        int i27 = eu.a.LEFT.f30851e;
        float f18 = fArr[i27];
        float[] fArr2 = this.f32824c;
        float f19 = fArr2[i27];
        if (f19 >= 0.0f) {
            f18 = f19;
        }
        int[] iArr = this.K;
        iArr[i27] = (int) (i26 * f18);
        if (this.f32822ak) {
            this.f32813J[eu.a.BOTTOM.f30851e] = i17;
        }
        int[] iArr2 = this.I;
        int i28 = iArr2[i27];
        if (i28 >= 0 && i28 < i26 - i16) {
            iArr[i27] = i28;
        }
        int i29 = eu.a.RIGHT.f30851e;
        float f26 = fArr[i29];
        float f27 = fArr2[i29];
        if (f27 >= 0.0f) {
            f26 = f27;
        }
        iArr[i29] = (int) (i26 * f26);
        int i36 = iArr2[i29];
        if (i36 >= 0 && i36 < i26 - i16) {
            iArr[i29] = i36;
        }
        int i37 = eu.a.BOTTOM.f30851e;
        float f28 = fArr[i37];
        float f29 = fArr2[i37];
        if (f29 >= 0.0f) {
            f28 = f29;
        }
        int i38 = this.P;
        iArr[i37] = (int) (i38 * f28);
        int i39 = iArr2[i37];
        if (i39 >= 0 && i39 < i38 - i17) {
            iArr[i37] = i39;
        }
        int i46 = eu.a.TOP.f30851e;
        float f36 = fArr[i46];
        float f37 = fArr2[i46];
        if (f37 >= 0.0f) {
            f36 = f37;
        }
        iArr[i46] = (int) (i38 * f36);
        int i47 = iArr2[i46];
        if (i47 >= 0 && i47 < i38 - i17) {
            iArr[i46] = i47;
        }
        f();
    }

    public final void i() {
        if (this.f32825d == 0 || this.P == 0) {
            return;
        }
        int measuredHeight = this.f32835o.getMeasuredHeight();
        int measuredWidth = this.f32835o.getMeasuredWidth();
        float[] fArr = this.M;
        int i16 = this.f32825d;
        if (i16 >= 1080) {
            fArr = this.O;
        } else if (i16 >= 720) {
            fArr = this.N;
        }
        int i17 = eu.a.LEFT.f30851e;
        float f16 = fArr[i17];
        float[] fArr2 = this.f32824c;
        float f17 = fArr2[i17];
        if (f17 >= 0.0f) {
            f16 = f17;
        }
        int[] iArr = this.L;
        iArr[i17] = (int) (i16 * f16);
        int[] iArr2 = this.f32813J;
        int i18 = iArr2[i17];
        if (i18 >= 0 && i18 < i16 - measuredWidth) {
            iArr[i17] = i18;
        }
        int i19 = eu.a.RIGHT.f30851e;
        float f18 = fArr[i19];
        float f19 = fArr2[i19];
        if (f19 >= 0.0f) {
            f18 = f19;
        }
        iArr[i19] = (int) (i16 * f18);
        int i26 = iArr2[i19];
        if (i26 >= 0 && i26 < i16 - measuredWidth) {
            iArr[i19] = i26;
        }
        int i27 = eu.a.BOTTOM.f30851e;
        float f26 = fArr[i27];
        float f27 = fArr2[i27];
        if (f27 >= 0.0f) {
            f26 = f27;
        }
        int i28 = this.P;
        iArr[i27] = (int) (i28 * f26);
        int i29 = iArr2[i27];
        if (i29 >= 0 && i29 < i28 - measuredHeight) {
            iArr[i27] = i29;
        }
        int i36 = eu.a.TOP.f30851e;
        float f28 = fArr[i36];
        float f29 = fArr2[i36];
        if (f29 >= 0.0f) {
            f28 = f29;
        }
        iArr[i36] = (int) (i28 * f28);
        int i37 = iArr2[i36];
        if (i37 >= 0 && i37 < i28 - measuredHeight) {
            iArr[i36] = i37;
        }
        f();
    }

    public final Bitmap j() {
        Drawable drawable;
        ImageView imageView = this.f32814a;
        if (imageView == null || (drawable = imageView.getDrawable()) == null) {
            return null;
        }
        return ((BitmapDrawable) drawable).getBitmap();
    }

    public final void l() {
        List<c> list = this.f32838r;
        if (list != null) {
            Iterator<c> it = list.iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
        }
    }

    public final void m() {
        List<c> list = this.f32838r;
        if (list != null) {
            Iterator<c> it = list.iterator();
            while (it.hasNext()) {
                it.next().c();
            }
        }
    }

    private String b(String str) {
        return a(str) + ".tmp";
    }

    private int d(eu.a aVar) {
        return this.f32813J[aVar.f30851e];
    }

    public static /* synthetic */ ViewGroup k(sj sjVar) {
        return sjVar.f32821aj.ac();
    }

    public void d(boolean z16) {
        LinearLayout linearLayout = this.f32835o;
        if (linearLayout != null) {
            linearLayout.setVisibility(z16 ? 0 : 8);
            this.f32835o.requestLayout();
            this.f32835o.invalidate();
        }
        e eVar = this.Z;
        if (eVar != null) {
            eVar.invalidate();
        }
    }

    @Override // com.tencent.mapsdk.internal.fn
    public final void b(int i16, int i17) {
        this.f32825d = i16;
        this.P = i17;
        h();
        i();
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x02e8  */
    @Override // com.tencent.mapsdk.internal.eu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(android.view.ViewGroup r18, android.os.Bundle r19) {
        /*
            Method dump skipped, instructions count: 850
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.sj.a(android.view.ViewGroup, android.os.Bundle):boolean");
    }

    public class e extends View {

        /* renamed from: b */
        private static final int f32864b = -16777216;

        /* renamed from: c */
        private static final int f32865c = -7368817;

        /* renamed from: d */
        private static final int f32866d = 35;

        /* renamed from: e */
        private Paint f32868e;

        /* renamed from: f */
        private Paint f32869f;

        /* renamed from: g */
        private Paint f32870g;

        /* renamed from: h */
        private int f32871h;

        public e(Context context) {
            super(context);
            this.f32871h = f32864b;
            Paint paint = new Paint();
            this.f32868e = paint;
            paint.setAntiAlias(true);
            this.f32868e.setStrokeWidth(sj.this.f32830j * 1.0f);
            this.f32868e.setStyle(Paint.Style.STROKE);
            Paint paint2 = new Paint();
            this.f32869f = paint2;
            paint2.setTextSize(sj.this.f32830j * 12.0f);
            this.f32869f.setAntiAlias(true);
            Paint paint3 = new Paint(65);
            this.f32870g = paint3;
            paint3.setStyle(Paint.Style.FILL);
            this.f32870g.setColor(0);
        }

        private void a(Canvas canvas, int i16) {
            int i17 = (int) (sj.this.f32830j * 6.0f);
            int i18 = (i16 / 2) + ((int) (sj.this.f32830j * 7.0f));
            float fMeasureText = this.f32869f.measureText(sj.this.f32828h);
            canvas.drawPaint(this.f32870g);
            float f16 = i17;
            float f17 = i18;
            canvas.drawText(sj.this.f32828h, ((sj.this.f32829i / 2.0f) + f16) - (fMeasureText / 2.0f), f17 - (sj.this.f32830j * 6.0f), this.f32869f);
            canvas.drawLine(f16, f17, sj.this.f32829i + i17, f17, this.f32868e);
            canvas.drawLine(f16, f17 - (sj.this.f32830j * 3.0f), f16, f17 + (sj.this.f32830j * 0.5f), this.f32868e);
            canvas.drawLine(sj.this.f32829i + i17, f17 - (sj.this.f32830j * 3.0f), i17 + sj.this.f32829i, f17 + (sj.this.f32830j * 0.5f), this.f32868e);
        }

        @Override // android.view.View
        public final void draw(Canvas canvas) {
            super.draw(canvas);
            this.f32868e.setColor(this.f32871h);
            this.f32869f.setColor(this.f32871h);
            int height = getHeight();
            int i16 = (int) (sj.this.f32830j * 6.0f);
            int i17 = (height / 2) + ((int) (sj.this.f32830j * 7.0f));
            float fMeasureText = this.f32869f.measureText(sj.this.f32828h);
            canvas.drawPaint(this.f32870g);
            float f16 = i16;
            float f17 = i17;
            canvas.drawText(sj.this.f32828h, ((sj.this.f32829i / 2.0f) + f16) - (fMeasureText / 2.0f), f17 - (sj.this.f32830j * 6.0f), this.f32869f);
            canvas.drawLine(f16, f17, sj.this.f32829i + i16, f17, this.f32868e);
            canvas.drawLine(f16, f17 - (sj.this.f32830j * 3.0f), f16, f17 + (sj.this.f32830j * 0.5f), this.f32868e);
            canvas.drawLine(sj.this.f32829i + i16, f17 - (sj.this.f32830j * 3.0f), i16 + sj.this.f32829i, f17 + (sj.this.f32830j * 0.5f), this.f32868e);
        }

        @Override // android.view.View
        public final void onMeasure(int i16, int i17) {
            super.onMeasure(i16, i17);
            setMeasuredDimension(Math.min(Math.round(sj.this.f32829i + (sj.this.f32830j * 12.0f)), sj.this.f32825d / 2), Math.round(sj.this.Y * sj.this.f32830j));
        }

        private void a(boolean z16) {
            int i16 = z16 ? f32865c : f32864b;
            if (i16 != this.f32871h) {
                this.f32871h = i16;
            }
        }

        public static /* synthetic */ void a(e eVar, boolean z16) {
            int i16 = z16 ? f32865c : f32864b;
            if (i16 != eVar.f32871h) {
                eVar.f32871h = i16;
            }
        }
    }

    public final void b(eu.b bVar) {
        if (this.H != bVar) {
            f();
        }
        this.H = bVar;
    }

    private void e(boolean z16) {
        this.f32834n = !z16;
        e();
    }

    @Override // com.tencent.mapsdk.internal.eu
    public final void c() {
        Iterator<Map.Entry<String, Bitmap>> it = this.V.entrySet().iterator();
        while (it.hasNext()) {
            kt.a(it.next().getValue());
        }
        kt.a(this.E);
        kt.a(this.F);
        y();
    }

    private int[] d(int i16, int i17) {
        int[] iArr = new int[2];
        float f16 = this.f32837q;
        if (f16 == Float.MIN_VALUE) {
            int i18 = this.f32826e;
            f16 = i18 != -3 ? i18 != -2 ? i18 != -1 ? i18 != 1 ? 1.0f : 1.2f : 0.8333333f : 0.8f : f32810ad;
        }
        iArr[0] = (int) (i16 * f16);
        iArr[1] = (int) (i17 * f16);
        return iArr;
    }

    @Override // com.tencent.mapsdk.internal.es
    public final View[] b() {
        return new View[]{this.f32815ab, this.f32835o};
    }

    private int b(eu.a aVar) {
        return this.I[aVar.f30851e];
    }

    private void b(boolean z16) {
        this.f32823b = z16;
        ImageView imageView = this.f32814a;
        if (imageView != null) {
            imageView.setVisibility(z16 ? 0 : 4);
        }
    }

    private int c(eu.a aVar) {
        return this.K[aVar.f30851e];
    }

    private void c(boolean z16) {
        if (this.f32833m != z16) {
            this.f32833m = z16;
            List<c> list = this.f32838r;
            if (list != null) {
                Iterator<c> it = list.iterator();
                while (it.hasNext()) {
                    it.next().b(this.f32835o, new Rect(this.f32839s, this.f32840t, 0, 0), this.f32833m);
                }
            }
        }
        e();
    }

    public final void b(eu.a aVar, int i16) {
        if (this.f32822ak) {
            this.f32822ak = false;
        }
        this.f32813J[aVar.f30851e] = i16;
        i();
    }

    private void b(float f16) {
        if (f16 > f32811ae) {
            f16 = 1.3f;
        }
        if (f16 < f32810ad) {
            f16 = 0.7f;
        }
        this.f32826e = 0;
        this.f32837q = f16;
        h();
    }

    private void c(int i16, int i17) {
        String str;
        float[] fArr = f32812f;
        int length = fArr.length;
        int i18 = this.f32831k - this.f32836p;
        if (i18 < 0) {
            i18 = 0;
        }
        if (i18 >= length) {
            i18 = length - 1;
        }
        float f16 = fArr[i18];
        if (this.f32827g != f16) {
            this.f32827g = f16;
            ko.a(new AnonymousClass5());
        }
        float f17 = i16;
        double d16 = this.f32832l;
        if (d16 != 0.0d) {
            f17 = (float) (f16 / d16);
        }
        int iRound = Math.round(f17);
        this.f32829i = iRound;
        if (iRound > i17) {
            this.f32829i = i17;
        } else if (iRound < i16) {
            this.f32829i = i16;
        }
        if (f16 >= 1000.0f) {
            f16 /= 1000.0f;
            str = "\u516c\u91cc";
        } else {
            str = "\u7c73";
        }
        this.f32828h = ((int) f16) + str;
    }

    public final void a(boolean z16) {
        ko.a(new Runnable() { // from class: com.tencent.mapsdk.internal.sj.4

            /* renamed from: a */
            final /* synthetic */ boolean f32852a;

            public AnonymousClass4(boolean z162) {
                z = z162;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (sj.this.Z == null) {
                    return;
                }
                e.a(sj.this.Z, z);
            }
        });
    }

    public final void a(gb gbVar, boolean z16) {
        if (this.E == null || gbVar.a(this.B) || this.C != z16) {
            this.B = gbVar.clone();
            this.C = z16;
            int i16 = (int) gbVar.f31000c;
            if (i16 > 18) {
                i16 = 18;
            }
            sn snVar = null;
            for (sn snVar2 : this.U) {
                if (i16 >= snVar2.f32910a && i16 <= snVar2.f32911b) {
                    Object[] objArrA = snVar2.a(gbVar, z16);
                    if (objArrA != null) {
                        String str = (String) objArrA[0];
                        String str2 = (String) objArrA[1];
                        Bitmap bitmap = (Bitmap) objArrA[2];
                        if (bitmap != null) {
                            a(bitmap);
                            this.X = str;
                        } else if (!hr.a(str, this.X)) {
                            LogUtil.c(kx.f31660w, "Logo[" + str + "] changed! old=" + this.X + "|dark=" + z16 + "|level=" + i16);
                            Bitmap bitmap2 = this.V.get(str);
                            if (bitmap2 != null) {
                                if (!bitmap2.isRecycled()) {
                                    a(bitmap2);
                                    this.X = str;
                                    LogUtil.c(kx.f31660w, "Logo[" + str + "] set from mem cache");
                                    return;
                                }
                                this.V.remove(str);
                            }
                            Bitmap bitmapC = c(str);
                            if (bitmapC != null) {
                                this.X = str;
                                this.V.put(str, bitmapC);
                                a(bitmapC);
                                LogUtil.c(kx.f31660w, "Logo[" + str + "] set from file cache");
                                return;
                            }
                            this.X = null;
                            a(str2, str);
                        }
                        snVar = snVar2;
                        break;
                    }
                    snVar = snVar2;
                }
            }
            if (snVar == null) {
                Bitmap bitmap3 = this.f32844x;
                if (bitmap3 == null || bitmap3.isRecycled()) {
                    this.f32844x = hl.b(this.D, "default_tencent_map_logo.png");
                }
                Bitmap bitmap4 = this.f32844x;
                if (bitmap4 != null) {
                    a(bitmap4);
                }
            }
        }
    }

    private void a(String str, String str2) {
        if (this.W.contains(str2)) {
            LogUtil.c(kx.f31660w, "Logo[" + str2 + "] is downloading.");
            return;
        }
        this.W.add(str2);
        LogUtil.c(kx.f31660w, "Logo[" + str2 + "] start download..");
        ko.a((ko.g) new a(this, str, str2)).a((ko.b.a) null, (ko.a<ko.b.a>) new b(this, str2));
    }

    public String a(String str) {
        String strP = p();
        kt.a(strP);
        return strP + "/" + str;
    }

    public final void a(List<ss> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.U.clear();
        for (int i16 = 0; i16 < list.size(); i16++) {
            ss ssVar = list.get(i16);
            int[] iArr = ssVar.f32951a;
            this.U.add(new sn(iArr[0], iArr[1], ssVar.f32952b));
        }
    }

    public void a(Bitmap bitmap) {
        try {
            this.E = bitmap;
            if (bitmap != null) {
                this.Q = bitmap.getWidth();
                this.R = this.E.getHeight();
                this.A = true;
            }
            h();
            i();
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.mapsdk.internal.eu
    public final void a(eu.b bVar) {
        if (this.G != bVar) {
            f();
        }
        this.G = bVar;
    }

    private void a(qs qsVar) {
        this.f32841u = qsVar;
    }

    private FrameLayout.LayoutParams a(int i16, int i17) {
        qs qsVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (i16 != 0 && i17 != 0) {
            switch (AnonymousClass6.f32855a[this.G.ordinal()]) {
                case 1:
                    layoutParams.gravity = 83;
                    int[] iArr = this.K;
                    int i18 = iArr[eu.a.BOTTOM.f30851e];
                    layoutParams.bottomMargin = i18;
                    int i19 = iArr[eu.a.LEFT.f30851e];
                    layoutParams.leftMargin = i19;
                    this.f32819ah = (this.P - i18) - i17;
                    this.f32818ag = i19;
                    break;
                case 2:
                    layoutParams.gravity = 81;
                    int i26 = this.K[eu.a.BOTTOM.f30851e];
                    layoutParams.bottomMargin = i26;
                    this.f32819ah = (this.P - i26) - i17;
                    this.f32818ag = (this.f32825d - i16) / 2;
                    break;
                case 3:
                    layoutParams.gravity = 85;
                    int[] iArr2 = this.K;
                    layoutParams.bottomMargin = iArr2[eu.a.BOTTOM.f30851e];
                    layoutParams.rightMargin = iArr2[eu.a.RIGHT.f30851e];
                    if (tf.f33002c.equals("wechat") && (qsVar = this.f32841u) != null) {
                        int i27 = layoutParams.bottomMargin + (i17 * 2);
                        qsVar.f32485f = i27;
                        qq qqVar = qsVar.f32480a;
                        if (qqVar != null) {
                            qqVar.post(qsVar.new AnonymousClass1());
                        }
                        ViewGroup viewGroupAc = qsVar.f32484e.ac();
                        if (viewGroupAc != null) {
                            qsVar.f32486g = viewGroupAc.getMeasuredHeight();
                        }
                        M m16 = qsVar.f32484e.e_;
                        if (m16 != 0 && ((VectorMap) m16).f33928o.f31961w != null && ((VectorMap) m16).f33928o.f31961w.f33840q != null) {
                            qsVar.f32486g = (((int) ((VectorMap) m16).f33928o.f31961w.f33840q.f30906b) - i27) * 2;
                            qsVar.f();
                        }
                    }
                    this.f32819ah = (this.P - layoutParams.bottomMargin) - i17;
                    this.f32818ag = (this.f32825d - layoutParams.rightMargin) - i16;
                    break;
                case 4:
                    layoutParams.gravity = 51;
                    int[] iArr3 = this.K;
                    int i28 = iArr3[eu.a.TOP.f30851e];
                    layoutParams.topMargin = i28;
                    int i29 = iArr3[eu.a.LEFT.f30851e];
                    layoutParams.leftMargin = i29;
                    this.f32819ah = i28;
                    this.f32818ag = i29;
                    break;
                case 5:
                    layoutParams.gravity = 49;
                    int i36 = this.K[eu.a.TOP.f30851e];
                    layoutParams.topMargin = i36;
                    this.f32819ah = i36;
                    this.f32818ag = (this.f32825d - i16) / 2;
                    break;
                case 6:
                    layoutParams.gravity = 53;
                    int[] iArr4 = this.K;
                    int i37 = iArr4[eu.a.TOP.f30851e];
                    layoutParams.topMargin = i37;
                    int i38 = iArr4[eu.a.RIGHT.f30851e];
                    layoutParams.rightMargin = i38;
                    this.f32819ah = i37;
                    this.f32818ag = (this.f32825d - i38) - i16;
                    break;
                default:
                    LogUtil.d("Unknown position:" + this.G);
                    break;
            }
        }
        return layoutParams;
    }

    @Override // com.tencent.mapsdk.internal.es, com.tencent.mapsdk.internal.eu
    public final Rect a() {
        Rect rect = new Rect();
        LinearLayout linearLayout = this.f32815ab;
        if (linearLayout != null) {
            rect.left = linearLayout.getLeft();
            rect.bottom = this.f32815ab.getBottom();
            rect.right = this.f32815ab.getRight();
            rect.top = this.f32815ab.getTop();
        }
        return rect;
    }

    private void a(eu.a aVar, float f16) {
        if (f16 < 0.0f) {
            f16 = 0.0f;
        }
        if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        this.f32824c[aVar.f30851e] = f16;
        h();
    }

    private float a(eu.a aVar) {
        return this.f32824c[aVar.f30851e];
    }

    public final void a(eu.a aVar, int i16) {
        this.I[aVar.f30851e] = i16;
    }

    private void a(int i16, double d16) {
        String str;
        this.f32831k = i16;
        this.f32832l = d16;
        int width = this.f32814a.getWidth();
        if (width <= 0) {
            width = 1000;
        }
        int iCeil = (int) Math.ceil(width / 4.0f);
        int iCeil2 = (int) (Math.ceil((this.f32825d * 3.0f) / 8.0f) - (this.f32830j * 6.0f));
        float[] fArr = f32812f;
        int length = fArr.length;
        int i17 = this.f32831k - this.f32836p;
        if (i17 < 0) {
            i17 = 0;
        }
        if (i17 >= length) {
            i17 = length - 1;
        }
        float f16 = fArr[i17];
        if (this.f32827g != f16) {
            this.f32827g = f16;
            ko.a(new AnonymousClass5());
        }
        float f17 = iCeil;
        double d17 = this.f32832l;
        if (d17 != 0.0d) {
            f17 = (float) (f16 / d17);
        }
        int iRound = Math.round(f17);
        this.f32829i = iRound;
        if (iRound > iCeil2) {
            this.f32829i = iCeil2;
        } else if (iRound < iCeil) {
            this.f32829i = iCeil;
        }
        if (f16 >= 1000.0f) {
            f16 /= 1000.0f;
            str = "\u516c\u91cc";
        } else {
            str = "\u7c73";
        }
        this.f32828h = ((int) f16) + str;
        f();
    }

    private void a(float f16) {
        if (this.f32827g != f16) {
            this.f32827g = f16;
            ko.a(new AnonymousClass5());
        }
    }

    @Deprecated
    private void a(int i16) {
        this.f32826e = i16;
        this.f32837q = Float.MIN_VALUE;
        h();
    }

    private void a(c cVar) {
        List<c> list = this.f32838r;
        if (list == null || cVar == null) {
            return;
        }
        list.add(cVar);
    }

    public static /* synthetic */ String a(sj sjVar, String str) {
        return sjVar.a(str) + ".tmp";
    }
}
