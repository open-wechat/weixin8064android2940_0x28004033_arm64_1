package vo;

import android.content.Context;
import android.util.DisplayMetrics;

/* loaded from: classes14.dex */
public class i {

    /* renamed from: q */
    public static boolean f385239q = true;

    /* renamed from: r */
    public static float f385240r = -1.0f;

    /* renamed from: a */
    public int f385241a;

    /* renamed from: b */
    public int f385242b;

    /* renamed from: c */
    public int f385243c;

    /* renamed from: d */
    public int f385244d;

    /* renamed from: e */
    public int f385245e;

    /* renamed from: f */
    public float f385246f;

    /* renamed from: g */
    public float f385247g;

    /* renamed from: h */
    public boolean f385248h;

    /* renamed from: i */
    public boolean f385249i;

    /* renamed from: j */
    public int f385250j;

    /* renamed from: k */
    public int f385251k;

    /* renamed from: l */
    public float f385252l;

    /* renamed from: m */
    public float f385253m;

    /* renamed from: n */
    public float f385254n;

    /* renamed from: o */
    public float f385255o;

    /* renamed from: p */
    public boolean f385256p = false;

    public i() {
        this.f385248h = true;
        Context context = to.c.f366055a;
        if (context == null) {
            throw new RuntimeException("Danmaku not init, please call DanmakuConfig.init()");
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i16 = displayMetrics.widthPixels;
        int i17 = displayMetrics.heightPixels;
        if (this.f385256p) {
            this.f385251k = Math.max(i16, i17);
            this.f385250j = Math.min(i16, i17);
        } else {
            this.f385251k = Math.min(i16, i17);
            this.f385250j = Math.max(i16, i17);
        }
        this.f385241a = 8000;
        this.f385242b = a(12);
        this.f385243c = 3;
        this.f385244d = a(1.5f);
        this.f385245e = a(1);
        this.f385246f = a(5.0f);
        this.f385247g = a(5.0f);
        this.f385248h = true;
        this.f385249i = true;
        this.f385252l = a(16.0f);
        this.f385253m = 0.0f;
        this.f385254n = a(5.0f);
        this.f385255o = a(4.0f);
    }

    public static int a(float f16) {
        if (f385240r < 0.0f) {
            f385240r = d.a().getResources().getDisplayMetrics().density;
        }
        return (int) ((f16 * f385240r) + 0.5f);
    }

    public void b(boolean z16) {
        if (this.f385256p != z16) {
            int i16 = this.f385250j;
            this.f385250j = this.f385251k;
            this.f385251k = i16;
        }
        this.f385256p = z16;
    }
}
