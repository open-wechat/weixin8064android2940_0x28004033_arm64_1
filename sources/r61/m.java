package r61;

import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public final class m {

    /* renamed from: a */
    public String f342784a;

    /* renamed from: b */
    public String f342785b;

    /* renamed from: c */
    public int f342786c;

    /* renamed from: d */
    public int f342787d;

    /* renamed from: e */
    public int f342788e;

    /* renamed from: f */
    public int f342789f;

    /* renamed from: g */
    public int f342790g;

    /* renamed from: h */
    public k f342791h;

    /* renamed from: i */
    public long f342792i;

    /* renamed from: j */
    public int f342793j;

    /* renamed from: k */
    public l f342794k;

    public final void a() {
        String str;
        LinkedList linkedList = new LinkedList();
        String str2 = this.f342784a;
        if (str2 == null) {
            kotlin.jvm.internal.o.o("instanceId");
            throw null;
        }
        linkedList.add(str2);
        String str3 = this.f342785b;
        if (str3 == null) {
            kotlin.jvm.internal.o.o("appId");
            throw null;
        }
        linkedList.add(str3);
        linkedList.add(String.valueOf(this.f342786c));
        linkedList.add(String.valueOf(this.f342787d));
        linkedList.add(String.valueOf(this.f342788e));
        linkedList.add(String.valueOf(this.f342789f));
        linkedList.add(String.valueOf(this.f342790g));
        k kVar = this.f342791h;
        if (kVar == null) {
            kotlin.jvm.internal.o.o(DownloadInfo.PRIORITY);
            throw null;
        }
        int iOrdinal = kVar.ordinal();
        if (iOrdinal == 0) {
            str = "2";
        } else if (iOrdinal == 1) {
            str = "3";
        } else {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            str = "1";
        }
        linkedList.add(str);
        linkedList.add(String.valueOf(this.f342792i));
        linkedList.add(String.valueOf(this.f342793j));
        l lVar = this.f342794k;
        if (lVar == null) {
            kotlin.jvm.internal.o.o("action");
            throw null;
        }
        linkedList.add(String.valueOf(lVar.f342783d));
        String strH = ym5.l.h(linkedList, ",");
        com.tencent.mm.plugin.appbrand.profile.c cVar = (com.tencent.mm.plugin.appbrand.profile.c) uc.f.d(com.tencent.mm.plugin.appbrand.profile.c.class, true);
        if (cVar != null) {
            ((q91.d) cVar).b(26761, strH);
        }
    }

    public final void b(com.tencent.mm.plugin.appbrand.y yVar) {
        AppBrandRuntime runtime;
        AppBrandInitConfig appBrandInitConfigA0 = (yVar == null || (runtime = yVar.getRuntime()) == null) ? null : runtime.a0();
        AppBrandInitConfigLU appBrandInitConfigLU = appBrandInitConfigA0 instanceof AppBrandInitConfigLU ? (AppBrandInitConfigLU) appBrandInitConfigA0 : null;
        String str = appBrandInitConfigLU != null ? appBrandInitConfigLU.f28808w : null;
        if (str == null) {
            str = "";
        }
        this.f342784a = str;
        String appId = yVar != null ? yVar.getAppId() : null;
        this.f342785b = appId != null ? appId : "";
        this.f342786c = appBrandInitConfigLU != null ? appBrandInitConfigLU.L : 0;
        this.f342787d = (appBrandInitConfigLU != null ? appBrandInitConfigLU.f72851g : -1) + 1;
        this.f342788e = (appBrandInitConfigLU != null ? appBrandInitConfigLU.f28816z : -1000) + 1000;
    }
}
