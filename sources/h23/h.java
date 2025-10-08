package h23;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.os.Looper;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import ph5.p0;

/* loaded from: classes10.dex */
public final class h {

    /* renamed from: f */
    public static Typeface f258481f;

    /* renamed from: a */
    public final Context f258482a;

    /* renamed from: b */
    public final FrameLayout f258483b;

    /* renamed from: c */
    public final s f258484c;

    /* renamed from: d */
    public List f258485d;

    /* renamed from: e */
    public e4 f258486e;

    public h(Context context, FrameLayout layout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(layout, "layout");
        this.f258482a = context;
        this.f258483b = layout;
        this.f258484c = new s(context, layout);
        this.f258485d = p0.f327427d;
    }

    public final void a() {
        e4 e4Var;
        if (this.f258485d.isEmpty()) {
            m2.s("MicroMsg.LuckyMoneyWordCloudTextHelper", "textCloud is empty, would not start", null);
        }
        FrameLayout frameLayout = this.f258483b;
        float f16 = 2;
        PointF pointF = new PointF(frameLayout.getWidth() / f16, frameLayout.getHeight() / f16);
        s sVar = this.f258484c;
        sVar.getClass();
        sVar.f258518e = pointF;
        m2.j("MicroMsg.LuckyMoneyWordCloudTextHelper", hashCode() + " startTextCloud startPos:" + sVar.f258518e + ' ', null);
        if (this.f258486e == null) {
            this.f258486e = new e4(Looper.getMainLooper(), (d4) new g(this), true);
        }
        e4 e4Var2 = this.f258486e;
        kotlin.jvm.internal.o.d(e4Var2);
        if (!e4Var2.e() || (e4Var = this.f258486e) == null) {
            return;
        }
        e4Var.c(0L, 700L);
    }

    public final void b(boolean z16) {
        e4 e4Var;
        m2.j("MicroMsg.LuckyMoneyWordCloudTextHelper", hashCode() + " stopAll withAnimation:" + z16, null);
        this.f258484c.d(z16);
        e4 e4Var2 = this.f258486e;
        if (e4Var2 != null) {
            kotlin.jvm.internal.o.d(e4Var2);
            if (!e4Var2.e() && (e4Var = this.f258486e) != null) {
                e4Var.d();
            }
        }
        this.f258486e = null;
    }
}
