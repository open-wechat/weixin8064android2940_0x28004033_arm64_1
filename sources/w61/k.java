package w61;

import com.tenpay.ndk.WxSmCryptoUtil;
import com.tenpay.tsm.TSMTypes;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class k {

    /* renamed from: g, reason: collision with root package name */
    public static final j f389130g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ k[] f389131h;

    /* renamed from: d, reason: collision with root package name */
    public final int f389132d;

    /* renamed from: e, reason: collision with root package name */
    public final WxSmCryptoUtil.SM2CipherMode f389133e;

    /* renamed from: f, reason: collision with root package name */
    public final TSMTypes.SM2CipherFormat f389134f;

    static {
        k[] kVarArr = {new k("CipherMode_C1C3C2_ASN1", 0, 0, WxSmCryptoUtil.SM2CipherMode.SM2CipherMode_C1C3C2_ASN1, TSMTypes.SM2CipherFormat.kSM2CipherC1C3C2ASN1Encode), new k("CipherMode_C1C3C2", 1, 1, WxSmCryptoUtil.SM2CipherMode.SM2CipherMode_C1C3C2, TSMTypes.SM2CipherFormat.kSM2CipherC1C3C2Raw), new k("CipherMode_C1C2C3_ASN1", 2, 2, WxSmCryptoUtil.SM2CipherMode.SM2CipherMode_C1C2C3_ASN1, TSMTypes.SM2CipherFormat.kSM2CipherC1C2C3ASN1Encode), new k("CipherMode_C1C2C3", 3, 3, WxSmCryptoUtil.SM2CipherMode.SM2CipherMode_C1C2C3, TSMTypes.SM2CipherFormat.kSM2CipherC1C2C3Raw), new k("CipherMode_04C1C3C2", 4, 4, WxSmCryptoUtil.SM2CipherMode.SM2CipherMode_04C1C3C2, TSMTypes.SM2CipherFormat.kSM2Cipher04C1C3C2Raw), new k("CipherMode_04C1C2C3", 5, 5, WxSmCryptoUtil.SM2CipherMode.SM2CipherMode_04C1C2C3, TSMTypes.SM2CipherFormat.kSM2Cipher04C1C2C3Raw)};
        f389131h = kVarArr;
        wh5.b.a(kVarArr);
        f389130g = new j(null);
    }

    public k(String str, int i16, int i17, WxSmCryptoUtil.SM2CipherMode sM2CipherMode, TSMTypes.SM2CipherFormat sM2CipherFormat) {
        this.f389132d = i17;
        this.f389133e = sM2CipherMode;
        this.f389134f = sM2CipherFormat;
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f389131h.clone();
    }
}
