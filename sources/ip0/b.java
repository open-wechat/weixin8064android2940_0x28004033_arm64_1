package ip0;

import com.tencent.mm.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class b {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b[] f271794f;

    /* renamed from: d, reason: collision with root package name */
    public final int f271795d;

    /* renamed from: e, reason: collision with root package name */
    public final int f271796e;

    static {
        b[] bVarArr = {new b("BRIGHTNESS", 0, R.string.f48314ll2, R.drawable.cn_), new b("CONTRAST", 1, R.string.f48315ll3, R.drawable.cna), new b("SATURATION", 2, R.string.f48316ll4, R.drawable.f38653cm3), new b("TEMPERATURE", 3, R.string.ll6, R.drawable.cnb), new b("VIGNETTE", 4, R.string.ll7, R.drawable.f38655cm5), new b("SHARPNESS", 5, R.string.f48317ll5, R.drawable.f38654cm4)};
        f271794f = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16, int i17, int i18) {
        this.f271795d = i17;
        this.f271796e = i18;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f271794f.clone();
    }
}
