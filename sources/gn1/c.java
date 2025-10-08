package gn1;

import com.google.android.gms.iid.InstanceID;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f254664d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f254665e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f254666f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f254667g;

    /* renamed from: h, reason: collision with root package name */
    public static final c f254668h;

    /* renamed from: i, reason: collision with root package name */
    public static final c f254669i;

    /* renamed from: m, reason: collision with root package name */
    public static final c f254670m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ c[] f254671n;

    static {
        c cVar = new c("DISCONNECTED", 0);
        f254664d = cVar;
        c cVar2 = new c(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_CONNECTING, 1);
        f254665e = cVar2;
        c cVar3 = new c("CONNECTED", 2);
        f254666f = cVar3;
        c cVar4 = new c(InstanceID.ERROR_TIMEOUT, 3);
        f254667g = cVar4;
        c cVar5 = new c("ERROR", 4);
        f254668h = cVar5;
        c cVar6 = new c("INIT_MEDIACODEC_FAILED", 5);
        f254669i = cVar6;
        c cVar7 = new c("REMOTE_SERVICE_REMOVED", 6);
        f254670m = cVar7;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7};
        f254671n = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f254671n.clone();
    }
}
