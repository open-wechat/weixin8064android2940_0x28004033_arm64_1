package ti;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import com.tencent.matrix.lifecycle.owners.ProcessUIResumedStateOwner;
import com.tencent.matrix.trace.view.FloatFrameView;
import com.tencent.mm.R;
import java.util.Arrays;
import vi.j;

/* loaded from: classes11.dex */
public class i implements qi.e {

    /* renamed from: o, reason: collision with root package name */
    public static i f364657o;

    /* renamed from: a, reason: collision with root package name */
    public WindowManager f364660a;

    /* renamed from: b, reason: collision with root package name */
    public WindowManager.LayoutParams f364661b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f364662c;

    /* renamed from: d, reason: collision with root package name */
    public final FloatFrameView f364663d;

    /* renamed from: e, reason: collision with root package name */
    public View.OnClickListener f364664e;

    /* renamed from: f, reason: collision with root package name */
    public final DisplayMetrics f364665f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f364666g;

    /* renamed from: h, reason: collision with root package name */
    public final int f364667h;

    /* renamed from: i, reason: collision with root package name */
    public final int f364668i;

    /* renamed from: j, reason: collision with root package name */
    public final int f364669j;

    /* renamed from: k, reason: collision with root package name */
    public final int f364670k;

    /* renamed from: l, reason: collision with root package name */
    public final int f364671l;

    /* renamed from: m, reason: collision with root package name */
    public int f364672m;

    /* renamed from: n, reason: collision with root package name */
    public static final Handler f364656n = new Handler(Looper.getMainLooper());

    /* renamed from: p, reason: collision with root package name */
    public static final Object f364658p = new Object();

    /* renamed from: q, reason: collision with root package name */
    public static final int f364659q = Build.VERSION.SDK_INT;

    public i(Context context, FloatFrameView floatFrameView) throws Resources.NotFoundException {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.f364665f = displayMetrics;
        this.f364666g = true;
        a aVar = new a(this);
        this.f364663d = floatFrameView;
        int color = context.getResources().getColor(R.color.f36124vb);
        this.f364667h = color;
        this.f364668i = context.getResources().getColor(R.color.f36128vf);
        this.f364669j = context.getResources().getColor(R.color.f36127ve);
        this.f364670k = context.getResources().getColor(R.color.f36126vd);
        this.f364671l = context.getResources().getColor(R.color.f36125vc);
        this.f364672m = color;
        ProcessUIResumedStateOwner.INSTANCE.observeForever(aVar);
        floatFrameView.addOnAttachStateChangeListener(new b(this));
        this.f364660a = (WindowManager) context.getApplicationContext().getSystemService("window");
        try {
            DisplayMetrics displayMetrics2 = new DisplayMetrics();
            if (this.f364660a.getDefaultDisplay() != null) {
                this.f364660a.getDefaultDisplay().getMetrics(displayMetrics);
                this.f364660a.getDefaultDisplay().getMetrics(displayMetrics2);
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.f364661b = layoutParams;
            if (Build.VERSION.SDK_INT >= 26) {
                layoutParams.type = 2038;
            } else {
                layoutParams.type = 2002;
            }
            layoutParams.flags = 40;
            layoutParams.gravity = 8388659;
            layoutParams.x = displayMetrics2.widthPixels - (floatFrameView.getLayoutParams().width * 2);
            WindowManager.LayoutParams layoutParams2 = this.f364661b;
            layoutParams2.y = 0;
            layoutParams2.width = -2;
            layoutParams2.height = -2;
            layoutParams2.format = -2;
        } catch (Exception unused) {
        }
        floatFrameView.setOnTouchListener(new d(this, floatFrameView));
    }

    public static void e(i iVar, boolean z16) {
        Handler handler;
        iVar.getClass();
        j.c("Matrix.FrameDecorator", "[onForeground] isForeground:%s", Boolean.valueOf(z16));
        if (iVar.f364666g && (handler = f364656n) != null) {
            handler.post(new h(iVar, z16));
        }
    }

    @Override // qi.e
    public void a(String str, long[] jArr, int[] iArr, int[] iArr2, float f16, float f17, float f18) {
        String str2 = String.format("unknown delay: %.1fms", Double.valueOf(jArr[0] / 1000000.0d));
        String str3 = String.format("input handling: %.1fms", Double.valueOf(jArr[1] / 1000000.0d));
        String str4 = String.format("animation: %.1fms", Double.valueOf(jArr[2] / 1000000.0d));
        String str5 = String.format("layout measure: %.1fms", Double.valueOf(jArr[3] / 1000000.0d));
        String str6 = String.format("draw: %.1fms", Double.valueOf(jArr[4] / 1000000.0d));
        String str7 = String.format("sync: %.1fms", Double.valueOf(jArr[5] / 1000000.0d));
        String str8 = String.format("command issue: %.1fms", Double.valueOf(jArr[6] / 1000000.0d));
        String str9 = String.format("swap buffers: %.1fms", Double.valueOf(jArr[7] / 1000000.0d));
        String str10 = String.format("gpu: %.1fms", Double.valueOf(jArr[9] / 1000000.0d));
        String str11 = String.format("total: %.1fms", Double.valueOf(jArr[8] / 1000000.0d));
        if (f18 <= f17 - 42.0f) {
            this.f364672m = this.f364671l;
        } else if (f18 <= f17 - 24.0f) {
            this.f364672m = this.f364670k;
        } else if (f18 <= f17 - 9.0f) {
            this.f364672m = this.f364669j;
        } else if (f18 <= f17 - 3.0f) {
            this.f364672m = this.f364668i;
        } else {
            this.f364672m = this.f364667h;
        }
        f364656n.post(new com.tencent.matrix.trace.view.b(this, f18, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, Arrays.copyOf(iArr2, iArr2.length), Arrays.copyOf(iArr, iArr.length)));
    }

    @Override // qi.e
    public boolean b() {
        return false;
    }

    @Override // qi.e
    public int c() {
        return 200;
    }

    @Override // qi.e
    public int d() {
        return 0;
    }

    @Override // qi.e
    public String getName() {
        return null;
    }
}
