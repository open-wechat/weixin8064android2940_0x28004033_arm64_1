package es0;

import com.tencent.mm.R;

/* loaded from: classes12.dex */
public final class a1 {

    /* renamed from: j, reason: collision with root package name */
    public static final a1 f223333j;

    /* renamed from: k, reason: collision with root package name */
    public static final a1 f223334k;

    /* renamed from: a, reason: collision with root package name */
    public final long f223335a;

    /* renamed from: b, reason: collision with root package name */
    public final long f223336b;

    /* renamed from: c, reason: collision with root package name */
    public final long f223337c;

    /* renamed from: d, reason: collision with root package name */
    public final long f223338d;

    /* renamed from: e, reason: collision with root package name */
    public final long f223339e;

    /* renamed from: f, reason: collision with root package name */
    public final long f223340f;

    /* renamed from: g, reason: collision with root package name */
    public final float f223341g;

    /* renamed from: h, reason: collision with root package name */
    public final float f223342h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f223343i;

    static {
        float f16 = 8;
        float f17 = 2 * f16;
        f223333j = new a1(ct0.a.c(R.color.f36244yg, null, 1, null), ct0.a.c(R.color.f36244yg, null, 1, null), ct0.a.c(R.color.f36244yg, null, 1, null), ct0.a.c(R.color.UN_BW_0_Alpha_0_3, null, 1, null), ct0.a.c(R.color.UN_BW_0_Alpha_0_9, null, 1, null), ct0.a.c(R.color.BW_100_Alpha_0_9, null, 1, null), R.raw.icons_filled_music, 3 * f16, f17, true, null);
        f223334k = new a1(ct0.a.c(R.color.BW_100_Alpha_0_0_5, null, 1, null), ct0.a.c(R.color.f35359a0, null, 1, null), ct0.a.c(R.color.f35358z, null, 1, null), ct0.a.c(R.color.BW_100_Alpha_0_5, null, 1, null), ct0.a.c(R.color.BW_100_Alpha_0_8, null, 1, null), ct0.a.c(R.color.BW_100_Alpha_0_8, null, 1, null), R.raw.icons_filled_music, f16 * 5, f17, false, null);
    }

    public a1(long j16, long j17, long j18, long j19, long j26, long j27, int i16, float f16, float f17, boolean z16, kotlin.jvm.internal.i iVar) {
        this.f223335a = j16;
        this.f223336b = j17;
        this.f223337c = j18;
        this.f223338d = j19;
        this.f223339e = j26;
        this.f223340f = j27;
        this.f223341g = f16;
        this.f223342h = f17;
        this.f223343i = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return a2.y.c(this.f223335a, a1Var.f223335a) && a2.y.c(this.f223336b, a1Var.f223336b) && a2.y.c(this.f223337c, a1Var.f223337c) && a2.y.c(this.f223338d, a1Var.f223338d) && a2.y.c(this.f223339e, a1Var.f223339e) && a2.y.c(this.f223340f, a1Var.f223340f) && i3.h.a(this.f223341g, a1Var.f223341g) && i3.h.a(this.f223342h, a1Var.f223342h) && this.f223343i == a1Var.f223343i;
    }

    public int hashCode() {
        int i16 = a2.y.f778k;
        return (((((((((((((((((Long.hashCode(this.f223335a) * 31) + Long.hashCode(this.f223336b)) * 31) + Long.hashCode(this.f223337c)) * 31) + Long.hashCode(this.f223338d)) * 31) + Long.hashCode(this.f223339e)) * 31) + Long.hashCode(this.f223340f)) * 31) + Integer.hashCode(R.raw.icons_filled_music)) * 31) + Float.hashCode(this.f223341g)) * 31) + Float.hashCode(this.f223342h)) * 31) + Boolean.hashCode(this.f223343i);
    }

    public String toString() {
        return "MusicSelectorTheme(selectorBgColor=" + ((Object) a2.y.i(this.f223335a)) + ", cardBgColor=" + ((Object) a2.y.i(this.f223336b)) + ", cardSelectedBgColor=" + ((Object) a2.y.i(this.f223337c)) + ", soundsAnimationColor=" + ((Object) a2.y.i(this.f223338d)) + ", textColor=" + ((Object) a2.y.i(this.f223339e)) + ", movieOptionColor=" + ((Object) a2.y.i(this.f223340f)) + ", musicIconRes=2131690912, cardEdgePadding=" + ((Object) i3.h.b(this.f223341g)) + ", cardDividerPadding=" + ((Object) i3.h.b(this.f223342h)) + ", showLrc=" + this.f223343i + ')';
    }
}
