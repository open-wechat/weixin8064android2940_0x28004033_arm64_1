package di1;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class o {

    /* renamed from: d, reason: collision with root package name */
    public static final o f211667d;

    /* renamed from: e, reason: collision with root package name */
    public static final o f211668e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ o[] f211669f;

    static {
        o oVar = new o(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f211667d = oVar;
        o oVar2 = new o(NetstatsParserPatterns.TYPE_FOREGROUND_PATTERN, 1);
        o oVar3 = new o("HEADER_OPEN", 2);
        f211668e = oVar3;
        o[] oVarArr = {oVar, oVar2, oVar3};
        f211669f = oVarArr;
        wh5.b.a(oVarArr);
    }

    public o(String str, int i16) {
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f211669f.clone();
    }
}
