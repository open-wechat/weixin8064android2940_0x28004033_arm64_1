package w61;

import com.tenpay.tsm.TSMTypes;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class m {

    /* renamed from: f, reason: collision with root package name */
    public static final l f389135f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ m[] f389136g;

    /* renamed from: d, reason: collision with root package name */
    public final int f389137d;

    /* renamed from: e, reason: collision with root package name */
    public final TSMTypes.TSMStorageSM2KeyFormat f389138e;

    static {
        m[] mVarArr = {new m("SM2KeyFormatHEX", 0, 0, TSMTypes.TSMStorageSM2KeyFormat.kTSMStorageSM2KeyFormatHEX), new m("SM2KeyFormatPEM", 1, 1, TSMTypes.TSMStorageSM2KeyFormat.kTSMStorageSM2KeyFormatPEM)};
        f389136g = mVarArr;
        wh5.b.a(mVarArr);
        f389135f = new l(null);
    }

    public m(String str, int i16, int i17, TSMTypes.TSMStorageSM2KeyFormat tSMStorageSM2KeyFormat) {
        this.f389137d = i17;
        this.f389138e = tSMStorageSM2KeyFormat;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f389136g.clone();
    }
}
