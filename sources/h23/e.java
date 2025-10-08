package h23;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.os.Looper;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.model.r4;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.f0;
import ph5.c0;

/* loaded from: classes10.dex */
public final class e {

    /* renamed from: q, reason: collision with root package name */
    public static final a f258459q = new a(null);

    /* renamed from: r, reason: collision with root package name */
    public static Typeface f258460r;

    /* renamed from: s, reason: collision with root package name */
    public static final List f258461s;

    /* renamed from: t, reason: collision with root package name */
    public static final List f258462t;

    /* renamed from: a, reason: collision with root package name */
    public final Context f258463a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f258464b;

    /* renamed from: c, reason: collision with root package name */
    public final int f258465c;

    /* renamed from: d, reason: collision with root package name */
    public final s f258466d;

    /* renamed from: e, reason: collision with root package name */
    public int f258467e;

    /* renamed from: f, reason: collision with root package name */
    public List f258468f;

    /* renamed from: g, reason: collision with root package name */
    public int f258469g;

    /* renamed from: h, reason: collision with root package name */
    public e4 f258470h;

    /* renamed from: i, reason: collision with root package name */
    public long f258471i;

    /* renamed from: j, reason: collision with root package name */
    public long f258472j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f258473k;

    /* renamed from: l, reason: collision with root package name */
    public String f258474l;

    /* renamed from: m, reason: collision with root package name */
    public String f258475m;

    /* renamed from: n, reason: collision with root package name */
    public int f258476n;

    /* renamed from: o, reason: collision with root package name */
    public int f258477o;

    /* renamed from: p, reason: collision with root package name */
    public int f258478p;

    static {
        PointF pointF = new PointF(320.0f, 560.0f);
        f258461s = c0.i(new PointF(30.0f / pointF.x, 110.0f / pointF.y), new PointF(235.0f / pointF.x, 65.0f / pointF.y), new PointF(95.0f / pointF.x, 68.0f / pointF.y), new PointF(293.0f / pointF.x, 120.0f / pointF.y), new PointF(70.0f / pointF.x, 270.0f / pointF.y), new PointF(300.0f / pointF.x, 345.0f / pointF.y), new PointF(22.0f / pointF.x, 337.0f / pointF.y), new PointF(255.0f / pointF.x, 305.0f / pointF.y), new PointF(41.0f / pointF.x, 464.0f / pointF.y), new PointF(287.0f / pointF.x, 470.0f / pointF.y));
        f258462t = c0.i(new b(56.0f, 0.35f, 3.0f), new b(32.0f, 0.3f, 1.0f), new b(24.0f, 0.3f, 1.0f), new b(60.0f, 0.35f, 3.0f), new b(48.0f, 0.2f, 2.0f), new b(36.0f, 0.35f, 1.0f), new b(32.0f, 0.35f, 1.0f), new b(40.0f, 0.2f, 2.0f), new b(28.0f, 0.3f, 1.0f), new b(24.0f, 0.3f, 1.0f));
    }

    public e(Context context, FrameLayout layout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(layout, "layout");
        this.f258463a = context;
        this.f258464b = layout;
        this.f258465c = 800;
        this.f258466d = new s(context, layout);
        this.f258474l = "";
        this.f258475m = "";
        this.f258478p = 88;
    }

    public final void a() {
        m2.j("MicroMsg.LuckyMoneyKeywordTextHelper", hashCode() + " pauseAllKeywordText", null);
        this.f258468f = null;
        this.f258469g = 0;
        this.f258472j = 0L;
        e4 e4Var = this.f258470h;
        if (e4Var != null) {
            kotlin.jvm.internal.o.d(e4Var);
            if (e4Var.e()) {
                return;
            }
            e4 e4Var2 = this.f258470h;
            if (e4Var2 != null) {
                e4Var2.d();
            }
            this.f258470h = null;
        }
    }

    public final void b() {
        try {
            if (f258460r == null) {
                String str = r4.e() + "/WXfzysc.ttf";
                if (!w6.k(str)) {
                    r4.p();
                }
                if (w6.k(str)) {
                    f258460r = Typeface.createFromFile(str);
                } else {
                    f258460r = null;
                    m2.s("MicroMsg.LuckyMoneyKeywordTextHelper", "ttf not exits:" + str, null);
                }
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.LuckyMoneyKeywordTextHelper", th6, "", new Object[0]);
        }
        s sVar = this.f258466d;
        sVar.f258520g = 1.0f;
        sVar.f258519f = 6.0f;
        sVar.f258517d = 3000L;
        sVar.f258523j = sVar.f258514a.getResources().getColor(R.color.f36200p3);
        sVar.f258521h = false;
        sVar.f258527n = true;
        sVar.f258524k = f258460r;
        sVar.f258522i = new DecelerateInterpolator(1.5f);
    }

    public final void c(List keywords) {
        kotlin.jvm.internal.o.g(keywords, "keywords");
        try {
            m2.j("MicroMsg.LuckyMoneyKeywordTextHelper", hashCode() + " shootAllKeywordText:" + keywords.size(), null);
            this.f258469g = 0;
            this.f258468f = keywords;
            boolean z16 = x8.f182599a;
            this.f258472j = System.currentTimeMillis();
            e();
        } catch (Throwable th6) {
            m2.n("MicroMsg.LuckyMoneyKeywordTextHelper", th6, "", new Object[0]);
        }
    }

    public final void d(String text) {
        k walletText;
        kotlin.jvm.internal.o.g(text, "text");
        boolean z16 = x8.f182599a;
        this.f258471i = System.currentTimeMillis();
        FrameLayout frameLayout = this.f258464b;
        PointF pointF = new PointF(frameLayout.getWidth() / 2, frameLayout.getHeight() - is4.a.b(this.f258463a, this.f258478p));
        s sVar = this.f258466d;
        sVar.getClass();
        sVar.f258518e = pointF;
        m2.j("MicroMsg.LuckyMoneyKeywordTextHelper", hashCode() + " shootKeywordText:" + text + " startPos:" + sVar.f258518e + " posSize:" + this.f258467e, null);
        int i16 = this.f258467e;
        List list = f258461s;
        if (i16 < list.size()) {
            PointF pointF2 = (PointF) list.get(this.f258467e);
            b bVar = (b) f258462t.get(this.f258467e);
            PointF pointF3 = new PointF(pointF2.x * frameLayout.getWidth(), pointF2.y * frameLayout.getHeight());
            this.f258467e++;
            sVar.c(new k(text, pointF3, bVar.f258452a, bVar.f258453b, bVar.f258454c));
            return;
        }
        Iterator it = ((ArrayList) sVar.f258516c).iterator();
        while (true) {
            if (!it.hasNext()) {
                walletText = null;
                break;
            }
            walletText = (k) it.next();
            int i17 = walletText.f258494g;
            if (i17 != 4 && i17 != 5) {
                break;
            }
        }
        if ((walletText != null ? walletText.f258492e : null) == null) {
            m2.e("MicroMsg.LuckyMoneyKeywordTextHelper", "first text is null", null);
            return;
        }
        sVar.getClass();
        kotlin.jvm.internal.o.g(walletText, "walletText");
        if (walletText.f258492e != null) {
            m2.j("MicroMsg.WalletTextAnimator", sVar.hashCode() + " popText:" + walletText.f258488a + " withAnimation:true", null);
            walletText.f258494g = 4;
            TextView textView = walletText.f258492e;
            kotlin.jvm.internal.o.d(textView);
            textView.animate().alpha(0.0f).setDuration(500L).setListener(new l(sVar, walletText));
        } else {
            sVar.b(walletText);
        }
        TextView textView2 = walletText.f258492e;
        kotlin.jvm.internal.o.d(textView2);
        float x16 = textView2.getX();
        kotlin.jvm.internal.o.d(walletText.f258492e);
        float width = x16 + (r4.getWidth() / 2);
        TextView textView3 = walletText.f258492e;
        kotlin.jvm.internal.o.d(textView3);
        float y16 = textView3.getY();
        kotlin.jvm.internal.o.d(walletText.f258492e);
        sVar.c(new k(text, new PointF(width, y16 + (r5.getHeight() / 2)), walletText.f258490c, walletText.f258491d, walletText.f258493f));
    }

    public final void e() {
        try {
            List list = this.f258468f;
            if (list != null) {
                kotlin.jvm.internal.o.d(list);
                if (list.size() > this.f258469g) {
                    m2.j("MicroMsg.LuckyMoneyKeywordTextHelper", hashCode() + " shootNextKeywordText:" + this.f258469g, null);
                    if (this.f258470h == null) {
                        f0 f0Var = new f0();
                        f0Var.f292775d = this.f258469g;
                        this.f258470h = new e4(Looper.getMainLooper(), (d4) new d(this, f0Var), false);
                    }
                    e4 e4Var = this.f258470h;
                    kotlin.jvm.internal.o.d(e4Var);
                    if (e4Var.e()) {
                        List list2 = this.f258468f;
                        kotlin.jvm.internal.o.d(list2);
                        String timeMs = ((gw0.c) list2.get(this.f258469g)).f256472b;
                        kotlin.jvm.internal.o.f(timeMs, "timeMs");
                        long j16 = Long.parseLong(timeMs);
                        if (this.f258469g > 0) {
                            List list3 = this.f258468f;
                            kotlin.jvm.internal.o.d(list3);
                            String timeMs2 = ((gw0.c) list3.get(this.f258469g - 1)).f256472b;
                            kotlin.jvm.internal.o.f(timeMs2, "timeMs");
                            j16 -= Long.parseLong(timeMs2);
                        }
                        e4 e4Var2 = this.f258470h;
                        if (e4Var2 != null) {
                            e4Var2.c(j16, j16);
                        }
                    }
                }
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.LuckyMoneyKeywordTextHelper", th6, "", new Object[0]);
        }
    }

    public final void f(boolean z16) {
        e4 e4Var;
        m2.j("MicroMsg.LuckyMoneyKeywordTextHelper", hashCode() + " stopAll withAnimation:" + z16, null);
        this.f258473k = false;
        this.f258466d.d(z16);
        this.f258468f = null;
        this.f258469g = 0;
        this.f258467e = 0;
        this.f258472j = 0L;
        e4 e4Var2 = this.f258470h;
        if (e4Var2 != null) {
            kotlin.jvm.internal.o.d(e4Var2);
            if (!e4Var2.e() && (e4Var = this.f258470h) != null) {
                e4Var.d();
            }
        }
        this.f258470h = null;
    }
}
