package a81;

import com.tencent.mm.sdk.platformtools.m2;
import u51.o;

/* loaded from: classes8.dex */
public class a implements j {

    /* renamed from: a */
    public final /* synthetic */ String f1542a;

    /* renamed from: b */
    public final /* synthetic */ k f1543b;

    /* renamed from: c */
    public final /* synthetic */ h f1544c;

    /* renamed from: d */
    public final /* synthetic */ String f1545d;

    /* renamed from: e */
    public final /* synthetic */ c f1546e;

    public a(c cVar, String str, k kVar, h hVar, String str2) {
        this.f1546e = cVar;
        this.f1542a = str;
        this.f1543b = kVar;
        this.f1544c = hVar;
        this.f1545d = str2;
    }

    public void a(String str) {
        m2.e("MicroMsg.AppBrandNetworkWcWssSocket", "onSocketError url is %s ,error is %s,taskId=%s", this.f1545d, str, this.f1542a);
        c cVar = this.f1546e;
        k kVar = this.f1543b;
        cVar.i(kVar);
        cVar.h(kVar);
        ((o) this.f1544c).c("exception " + str);
    }
}
