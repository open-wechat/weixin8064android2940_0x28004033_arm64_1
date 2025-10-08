package l;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class x {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ x[] f294835e;

    /* renamed from: d, reason: collision with root package name */
    public final String f294836d;

    static {
        String string = a3.f181960a.getString(R.string.n5h);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        x xVar = new x("CLOSE", 0, string, "\u5bf9\u8bdd-5_ys-snr15.wav");
        String string2 = a3.f181960a.getString(R.string.n5h);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        x xVar2 = new x("NONE", 1, string2, "\u5bf9\u8bdd-5_ys-snr15.wav");
        String string3 = a3.f181960a.getString(R.string.n5j);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        x xVar3 = new x("STEEP_DECLINE", 2, string3, "\u5bf9\u8bdd-5_dj-snr15.wav");
        String string4 = a3.f181960a.getString(R.string.n5g);
        kotlin.jvm.internal.o.f(string4, "getString(...)");
        x xVar4 = new x("GRADUAL_DECLINE", 3, string4, "gradual_decline_type.wav");
        String string5 = a3.f181960a.getString(R.string.n5f);
        kotlin.jvm.internal.o.f(string5, "getString(...)");
        x xVar5 = new x("FLAT_DECLINE", 4, string5, "\u5bf9\u8bdd-5_px-snr15.wav");
        String string6 = a3.f181960a.getString(R.string.n5i);
        kotlin.jvm.internal.o.f(string6, "getString(...)");
        x[] xVarArr = {xVar, xVar2, xVar3, xVar4, xVar5, new x("RISING", 5, string6, "\u5bf9\u8bdd-5_ps-snr15.wav")};
        f294835e = xVarArr;
        wh5.b.a(xVarArr);
    }

    public x(String str, int i16, String str2, String str3) {
        this.f294836d = str3;
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) f294835e.clone();
    }
}
