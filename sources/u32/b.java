package u32;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class b extends Enum {

    /* renamed from: g */
    public static final a f369284g;

    /* renamed from: h */
    public static final /* synthetic */ b[] f369285h;

    /* renamed from: i */
    public static final /* synthetic */ wh5.a f369286i;

    /* renamed from: d */
    public final float f369287d;

    /* renamed from: e */
    public final int f369288e;

    /* renamed from: f */
    public final int f369289f;

    static {
        b[] bVarArr = {new b("RATIO_4_3", 0, 1.3333334f, R.dimen.c2, R.dimen.bu), new b("RATIO_3_4", 1, 0.75f, R.dimen.bu, R.dimen.c2), new b("RATIO_1_1", 2, 1.0f, R.dimen.bu, R.dimen.bu), new b("RATIO_16_9", 3, 1.7777778f, R.dimen.c2, R.dimen.dr), new b("RATIO_9_16", 4, 0.5625f, R.dimen.dr, R.dimen.c2)};
        f369285h = bVarArr;
        f369286i = wh5.b.a(bVarArr);
        f369284g = new a(null);
    }

    public b(String str, int i16, float f16, int i17, int i18) {
        super(str, i16);
        this.f369287d = f16;
        this.f369288e = i17;
        this.f369289f = i18;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f369285h.clone();
    }
}
