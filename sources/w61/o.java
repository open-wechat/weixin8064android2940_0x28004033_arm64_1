package w61;

import com.tenpay.ndk.WxSmCryptoUtil;
import com.tenpay.tsm.TSMTypes;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class o {

    /* renamed from: g, reason: collision with root package name */
    public static final n f389139g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ o[] f389140h;

    /* renamed from: d, reason: collision with root package name */
    public final int f389141d;

    /* renamed from: e, reason: collision with root package name */
    public final WxSmCryptoUtil.SM2SignMode f389142e;

    /* renamed from: f, reason: collision with root package name */
    public final TSMTypes.SM2SignFormat f389143f;

    static {
        o[] oVarArr = {new o("SignMode_RS_ASN1", 0, 0, WxSmCryptoUtil.SM2SignMode.SM2SignMode_RS_ASN1, TSMTypes.SM2SignFormat.kSM2SignRSASN1Encode), new o("SignMode_RS", 1, 1, WxSmCryptoUtil.SM2SignMode.SM2SignMode_RS, TSMTypes.SM2SignFormat.kSM2SignRSRaw)};
        f389140h = oVarArr;
        wh5.b.a(oVarArr);
        f389139g = new n(null);
    }

    public o(String str, int i16, int i17, WxSmCryptoUtil.SM2SignMode sM2SignMode, TSMTypes.SM2SignFormat sM2SignFormat) {
        this.f389141d = i17;
        this.f389142e = sM2SignMode;
        this.f389143f = sM2SignFormat;
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f389140h.clone();
    }
}
