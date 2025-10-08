package tw0;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes13.dex */
public final class i extends b {

    /* renamed from: e, reason: collision with root package name */
    public mw0.j f367426e;

    /* renamed from: f, reason: collision with root package name */
    public final String f367427f;

    /* renamed from: g, reason: collision with root package name */
    public final String f367428g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f367429h;

    /* renamed from: i, reason: collision with root package name */
    public final String f367430i;

    /* renamed from: j, reason: collision with root package name */
    public nw0.f f367431j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String username, String appId, String subscribeUrl, List templateIdList, String extInfo, sw0.a aVar, mw0.j jVar) {
        super(username);
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(subscribeUrl, "subscribeUrl");
        kotlin.jvm.internal.o.g(templateIdList, "templateIdList");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        this.f367427f = "";
        this.f367428g = "";
        ArrayList arrayList = new ArrayList();
        this.f367429h = arrayList;
        this.f367430i = "";
        if (!(username.length() > 0)) {
            username = appId.length() > 0 ? appId : "";
        }
        this.f367406a = username;
        this.f367428g = appId;
        this.f367426e = jVar;
        this.f367427f = subscribeUrl;
        arrayList.addAll(templateIdList);
        this.f367430i = extInfo;
    }

    @Override // tw0.b
    public void a() {
        n1 n1Var;
        this.f367409d = true;
        Object[] objArr = new Object[1];
        nw0.f fVar = this.f367431j;
        objArr[0] = fVar != null ? Integer.valueOf(fVar.hashCode()) : null;
        m2.j("MicroMsg.GetSubscribeMsgListForDialogTask", "getSubscribeMsgForDialogTask cancel task: %s", objArr);
        this.f367426e = null;
        nw0.b bVar = nw0.b.f314845a;
        nw0.f fVar2 = this.f367431j;
        if (fVar2 == null) {
            return;
        }
        WeakHashMap weakHashMap = nw0.b.f314846b;
        synchronized (weakHashMap) {
            n1Var = (n1) weakHashMap.remove(fVar2);
        }
        if (n1Var != null) {
            c3.b(n1Var);
        }
    }

    @Override // tw0.m
    public void run() {
        h hVar = new h(this);
        boolean z16 = this.f367428g.length() > 0;
        ArrayList arrayList = this.f367429h;
        nw0.c cVar = nw0.d.f314847a;
        nw0.f fVarA = z16 ? cVar.a("", this.f367428g, this.f367427f, arrayList, this.f367430i, hVar) : cVar.a(this.f367406a, "", this.f367427f, arrayList, this.f367430i, hVar);
        this.f367431j = fVarA;
        c(fVarA);
    }
}
