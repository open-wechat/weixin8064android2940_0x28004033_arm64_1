package nl;

import com.tenpay.android.wechat.PayuSecureEncrypt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class h0 {

    /* renamed from: h, reason: collision with root package name */
    public static final h0 f312547h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ h0[] f312548i;

    /* renamed from: d, reason: collision with root package name */
    public final String f312549d;

    /* renamed from: e, reason: collision with root package name */
    public final String f312550e;

    /* renamed from: f, reason: collision with root package name */
    public final String f312551f;

    /* renamed from: g, reason: collision with root package name */
    public final String f312552g;

    static {
        h0 h0Var = new h0("Control", 0, "0", "-1", "0", "2000", "0", "1", "0");
        f312547h = h0Var;
        h0[] h0VarArr = {h0Var, new h0("Experiment", 1, "0", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, "0", "0", "1", "1", "1")};
        f312548i = h0VarArr;
        wh5.b.a(h0VarArr);
    }

    public h0(String str, int i16, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.f312549d = str3;
        this.f312550e = str5;
        this.f312551f = str6;
        this.f312552g = str8;
    }

    public static h0 valueOf(String str) {
        return (h0) Enum.valueOf(h0.class, str);
    }

    public static h0[] values() {
        return (h0[]) f312548i.clone();
    }
}
