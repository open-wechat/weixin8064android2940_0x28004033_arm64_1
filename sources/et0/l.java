package et0;

import com.tencent.mm.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class l {

    /* renamed from: g, reason: collision with root package name */
    public static final l f223749g;

    /* renamed from: h, reason: collision with root package name */
    public static final l f223750h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ l[] f223751i;

    /* renamed from: d, reason: collision with root package name */
    public final float f223752d;

    /* renamed from: e, reason: collision with root package name */
    public final int f223753e;

    /* renamed from: f, reason: collision with root package name */
    public final int f223754f;

    static {
        l lVar = new l("Large", 0, 76, R.raw.spinner_white_76_outer_holo, R.raw.spinner_76_outer_holo);
        l lVar2 = new l("Normal", 1, 48, R.raw.spinner_white_48_outer_holo, R.raw.spinner_48_outer_holo);
        f223749g = lVar2;
        l lVar3 = new l("Small", 2, 16, R.raw.spinner_white_16_outer_holo, R.raw.spinner_16_outer_holo);
        f223750h = lVar3;
        l[] lVarArr = {lVar, lVar2, lVar3};
        f223751i = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16, float f16, int i17, int i18) {
        this.f223752d = f16;
        this.f223753e = i17;
        this.f223754f = i18;
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f223751i.clone();
    }
}
