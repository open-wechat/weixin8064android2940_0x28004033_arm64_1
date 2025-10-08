package x2;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* loaded from: classes12.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f419490a;

    /* renamed from: b, reason: collision with root package name */
    public final int f419491b;

    /* renamed from: c, reason: collision with root package name */
    public final int f419492c;

    /* renamed from: d, reason: collision with root package name */
    public final TextPaint f419493d;

    /* renamed from: e, reason: collision with root package name */
    public final int f419494e;

    /* renamed from: f, reason: collision with root package name */
    public final TextDirectionHeuristic f419495f;

    /* renamed from: g, reason: collision with root package name */
    public final Layout.Alignment f419496g;

    /* renamed from: h, reason: collision with root package name */
    public final int f419497h;

    /* renamed from: i, reason: collision with root package name */
    public final TextUtils.TruncateAt f419498i;

    /* renamed from: j, reason: collision with root package name */
    public final int f419499j;

    /* renamed from: k, reason: collision with root package name */
    public final float f419500k;

    /* renamed from: l, reason: collision with root package name */
    public final float f419501l;

    /* renamed from: m, reason: collision with root package name */
    public final int f419502m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f419503n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f419504o;

    /* renamed from: p, reason: collision with root package name */
    public final int f419505p;

    /* renamed from: q, reason: collision with root package name */
    public final int f419506q;

    /* renamed from: r, reason: collision with root package name */
    public final int[] f419507r;

    /* renamed from: s, reason: collision with root package name */
    public final int[] f419508s;

    public q(CharSequence text, int i16, int i17, TextPaint paint, int i18, TextDirectionHeuristic textDir, Layout.Alignment alignment, int i19, TextUtils.TruncateAt truncateAt, int i26, float f16, float f17, int i27, boolean z16, boolean z17, int i28, int i29, int[] iArr, int[] iArr2) {
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(paint, "paint");
        kotlin.jvm.internal.o.g(textDir, "textDir");
        kotlin.jvm.internal.o.g(alignment, "alignment");
        this.f419490a = text;
        this.f419491b = i16;
        this.f419492c = i17;
        this.f419493d = paint;
        this.f419494e = i18;
        this.f419495f = textDir;
        this.f419496g = alignment;
        this.f419497h = i19;
        this.f419498i = truncateAt;
        this.f419499j = i26;
        this.f419500k = f16;
        this.f419501l = f17;
        this.f419502m = i27;
        this.f419503n = z16;
        this.f419504o = z17;
        this.f419505p = i28;
        this.f419506q = i29;
        this.f419507r = iArr;
        this.f419508s = iArr2;
        if (!(i16 >= 0 && i16 <= i17)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(i17 >= 0 && i17 <= text.length())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(i19 >= 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(i18 >= 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(i26 >= 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(f16 >= 0.0f)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }
}
