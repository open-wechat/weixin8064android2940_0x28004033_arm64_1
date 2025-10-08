package ud2;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public final class w {

    /* renamed from: i, reason: collision with root package name */
    public static final int f372360i = s65.x.a(a3.f181960a, 16.0f);

    /* renamed from: j, reason: collision with root package name */
    public static final int f372361j = s65.x.a(a3.f181960a, 10.0f);

    /* renamed from: k, reason: collision with root package name */
    public static final float f372362k = a3.f181960a.getResources().getDimension(R.dimen.f36464bn);

    /* renamed from: l, reason: collision with root package name */
    public static final float f372363l = -1.0f;

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f372364a;

    /* renamed from: b, reason: collision with root package name */
    public final float f372365b;

    /* renamed from: c, reason: collision with root package name */
    public final float f372366c;

    /* renamed from: d, reason: collision with root package name */
    public final int f372367d;

    /* renamed from: e, reason: collision with root package name */
    public final int f372368e;

    /* renamed from: f, reason: collision with root package name */
    public final int f372369f;

    /* renamed from: g, reason: collision with root package name */
    public final int f372370g;

    /* renamed from: h, reason: collision with root package name */
    public final float f372371h;

    public w(CharSequence text, float f16, float f17, int i16, int i17, int i18, int i19, float f18, int i26, kotlin.jvm.internal.i iVar) {
        f18 = (i26 & 128) != 0 ? f372363l : f18;
        kotlin.jvm.internal.o.g(text, "text");
        this.f372364a = text;
        this.f372365b = f16;
        this.f372366c = f17;
        this.f372367d = i16;
        this.f372368e = i17;
        this.f372369f = i18;
        this.f372370g = i19;
        this.f372371h = f18;
    }

    public String toString() {
        return "text:" + ((Object) this.f372364a) + ",leftPading:" + this.f372365b + ",rightPading:" + this.f372366c + ",bgColor:" + this.f372367d + ",bgHeight:" + this.f372368e + ",textColor:" + this.f372369f + ",textSize:" + this.f372370g + ",radius:" + this.f372371h;
    }
}
