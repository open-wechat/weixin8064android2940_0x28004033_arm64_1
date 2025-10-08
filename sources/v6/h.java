package v6;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.drawable.Drawable;
import android.os.Build;
import coil.memory.MemoryCache$Key;
import java.util.List;
import kotlinx.coroutines.o0;
import ph5.p0;
import pl5.h0;

/* loaded from: classes12.dex */
public final class h {
    public final b A;
    public final Integer B;
    public final Drawable C;
    public final Integer D;
    public final Drawable E;
    public final Integer F;
    public final Drawable G;
    public androidx.lifecycle.o H;
    public w6.h I;

    /* renamed from: J */
    public w6.g f379153J;

    /* renamed from: a */
    public final Context f379154a;

    /* renamed from: b */
    public c f379155b;

    /* renamed from: c */
    public Object f379156c;

    /* renamed from: d */
    public x6.b f379157d;

    /* renamed from: e */
    public final i f379158e;

    /* renamed from: f */
    public final MemoryCache$Key f379159f;

    /* renamed from: g */
    public final MemoryCache$Key f379160g;

    /* renamed from: h */
    public final ColorSpace f379161h;

    /* renamed from: i */
    public final oh5.l f379162i;

    /* renamed from: j */
    public final o6.g f379163j;

    /* renamed from: k */
    public final List f379164k;

    /* renamed from: l */
    public final h0 f379165l;

    /* renamed from: m */
    public final o f379166m;

    /* renamed from: n */
    public final androidx.lifecycle.o f379167n;

    /* renamed from: o */
    public w6.h f379168o;

    /* renamed from: p */
    public w6.g f379169p;

    /* renamed from: q */
    public final o0 f379170q;

    /* renamed from: r */
    public y6.e f379171r;

    /* renamed from: s */
    public w6.d f379172s;

    /* renamed from: t */
    public final Bitmap.Config f379173t;

    /* renamed from: u */
    public final Boolean f379174u;

    /* renamed from: v */
    public final Boolean f379175v;

    /* renamed from: w */
    public final boolean f379176w;

    /* renamed from: x */
    public final boolean f379177x;

    /* renamed from: y */
    public final b f379178y;

    /* renamed from: z */
    public final b f379179z;

    public h(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f379154a = context;
        this.f379155b = c.f379123m;
        this.f379156c = null;
        this.f379157d = null;
        this.f379158e = null;
        this.f379159f = null;
        this.f379160g = null;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f379161h = null;
        }
        this.f379162i = null;
        this.f379163j = null;
        this.f379164k = p0.f327427d;
        this.f379165l = null;
        this.f379166m = null;
        this.f379167n = null;
        this.f379168o = null;
        this.f379169p = null;
        this.f379170q = null;
        this.f379171r = null;
        this.f379172s = null;
        this.f379173t = null;
        this.f379174u = null;
        this.f379175v = null;
        this.f379176w = true;
        this.f379177x = true;
        this.f379178y = null;
        this.f379179z = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = null;
        this.E = null;
        this.F = null;
        this.G = null;
        this.H = null;
        this.I = null;
        this.f379153J = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final v6.j a() {
        /*
            Method dump skipped, instructions count: 530
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v6.h.a():v6.j");
    }

    public h(j request, Context context) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(context, "context");
        this.f379154a = context;
        this.f379155b = request.H;
        this.f379156c = request.f379181b;
        this.f379157d = request.f379182c;
        this.f379158e = request.f379183d;
        this.f379159f = request.f379184e;
        this.f379160g = request.f379185f;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f379161h = request.f379186g;
        }
        this.f379162i = request.f379187h;
        this.f379163j = request.f379188i;
        this.f379164k = request.f379189j;
        this.f379165l = request.f379190k.e();
        p pVar = request.f379191l;
        pVar.getClass();
        this.f379166m = new o(pVar);
        d dVar = request.G;
        this.f379167n = dVar.f379136a;
        this.f379168o = dVar.f379137b;
        this.f379169p = dVar.f379138c;
        this.f379170q = dVar.f379139d;
        this.f379171r = dVar.f379140e;
        this.f379172s = dVar.f379141f;
        this.f379173t = dVar.f379142g;
        this.f379174u = dVar.f379143h;
        this.f379175v = dVar.f379144i;
        this.f379176w = request.f379202w;
        this.f379177x = request.f379199t;
        this.f379178y = dVar.f379145j;
        this.f379179z = dVar.f379146k;
        this.A = dVar.f379147l;
        this.B = request.A;
        this.C = request.B;
        this.D = request.C;
        this.E = request.D;
        this.F = request.E;
        this.G = request.F;
        if (request.f379180a == context) {
            this.H = request.f379192m;
            this.I = request.f379193n;
            this.f379153J = request.f379194o;
        } else {
            this.H = null;
            this.I = null;
            this.f379153J = null;
        }
    }
}
