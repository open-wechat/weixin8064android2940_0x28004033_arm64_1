package kc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ v[] f288314d;

    static {
        v[] vVarArr = {new v("WalletAreaChangeInvokeSceneUnknown", 0, 0), new v("WalletAreaChangeInvokeSceneCashierAppPay", 1, 1), new v("WalletAreaChangeInvokeSceneCashierJsapiPay", 2, 2), new v("WalletAreaChangeInvokeSceneOfflinePay", 3, 3), new v("WalletAreaChangeInvokeSceneCashierTinyAppPay", 4, 4), new v("WalletAreaChangeInvokeSceneCashierNativePay", 5, 5), new v("WalletAreaChangeInvokeSceneCashierH5Pay", 6, 6)};
        f288314d = vVarArr;
        wh5.b.a(vVarArr);
    }

    public v(String str, int i16, int i17) {
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f288314d.clone();
    }
}
