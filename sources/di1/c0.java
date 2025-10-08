package di1;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class c0 {

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f211625d;

    /* renamed from: e, reason: collision with root package name */
    public static final c0 f211626e;

    /* renamed from: f, reason: collision with root package name */
    public static final c0 f211627f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ c0[] f211628g;

    static {
        c0 c0Var = new c0(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f211625d = c0Var;
        c0 c0Var2 = new c0(NetstatsParserPatterns.TYPE_FOREGROUND_PATTERN, 1);
        f211626e = c0Var2;
        c0 c0Var3 = new c0("HEADER_OPEN", 2);
        f211627f = c0Var3;
        c0[] c0VarArr = {c0Var, c0Var2, c0Var3};
        f211628g = c0VarArr;
        wh5.b.a(c0VarArr);
    }

    public c0(String str, int i16) {
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) f211628g.clone();
    }
}
