package i90;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class m0 {

    /* renamed from: e, reason: collision with root package name */
    public static final m0 f268528e;

    /* renamed from: f, reason: collision with root package name */
    public static final m0 f268529f;

    /* renamed from: g, reason: collision with root package name */
    public static final m0 f268530g;

    /* renamed from: h, reason: collision with root package name */
    public static final m0 f268531h;

    /* renamed from: i, reason: collision with root package name */
    public static final m0 f268532i;

    /* renamed from: m, reason: collision with root package name */
    public static final m0 f268533m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ m0[] f268534n;

    /* renamed from: d, reason: collision with root package name */
    public final String f268535d;

    static {
        String string = a3.f181960a.getString(R.string.n5h);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        m0 m0Var = new m0("CLOSE", 0, string, "\u5bf9\u8bdd-4_ys-snr15.wav");
        f268528e = m0Var;
        String string2 = a3.f181960a.getString(R.string.n5h);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        m0 m0Var2 = new m0("NONE", 1, string2, "\u5bf9\u8bdd-4_ys-snr15.wav");
        f268529f = m0Var2;
        String string3 = a3.f181960a.getString(R.string.n5j);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        m0 m0Var3 = new m0("STEEP_DECLINE", 2, string3, "\u5bf9\u8bdd-4_dj-snr15.wav");
        f268530g = m0Var3;
        String string4 = a3.f181960a.getString(R.string.n5g);
        kotlin.jvm.internal.o.f(string4, "getString(...)");
        m0 m0Var4 = new m0("GRADUAL_DECLINE", 3, string4, "gradual_decline_type.wav");
        f268531h = m0Var4;
        String string5 = a3.f181960a.getString(R.string.n5f);
        kotlin.jvm.internal.o.f(string5, "getString(...)");
        m0 m0Var5 = new m0("FLAT_DECLINE", 4, string5, "\u5bf9\u8bdd-4_px-snr15.wav");
        f268532i = m0Var5;
        String string6 = a3.f181960a.getString(R.string.n5i);
        kotlin.jvm.internal.o.f(string6, "getString(...)");
        m0 m0Var6 = new m0("RISING", 5, string6, "\u5bf9\u8bdd-4_ps-snr15.wav");
        f268533m = m0Var6;
        m0[] m0VarArr = {m0Var, m0Var2, m0Var3, m0Var4, m0Var5, m0Var6};
        f268534n = m0VarArr;
        wh5.b.a(m0VarArr);
    }

    public m0(String str, int i16, String str2, String str3) {
        this.f268535d = str3;
    }

    public static m0 valueOf(String str) {
        return (m0) Enum.valueOf(m0.class, str);
    }

    public static m0[] values() {
        return (m0[]) f268534n.clone();
    }
}
