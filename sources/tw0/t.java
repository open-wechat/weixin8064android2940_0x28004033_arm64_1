package tw0;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestDialogUiData;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes13.dex */
public final class t extends b {

    /* renamed from: e, reason: collision with root package name */
    public mw0.j f367458e;

    /* renamed from: f, reason: collision with root package name */
    public final sw0.a f367459f;

    /* renamed from: g, reason: collision with root package name */
    public final List f367460g;

    /* renamed from: h, reason: collision with root package name */
    public final String f367461h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f367462i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f367463j;

    /* renamed from: k, reason: collision with root package name */
    public final byte[] f367464k;

    /* renamed from: l, reason: collision with root package name */
    public final SubscribeMsgRequestDialogUiData f367465l;

    /* renamed from: m, reason: collision with root package name */
    public final String f367466m;

    /* renamed from: n, reason: collision with root package name */
    public nw0.f f367467n;

    /* JADX WARN: Illegal instructions before constructor call */
    public t(mw0.m updateRequest, sw0.a aVar) {
        kotlin.jvm.internal.o.g(updateRequest, "updateRequest");
        String bizUsername = updateRequest.f307376a;
        kotlin.jvm.internal.o.g(bizUsername, "bizUsername");
        super(bizUsername);
        ArrayList arrayList = new ArrayList();
        this.f367460g = arrayList;
        this.f367461h = "";
        this.f367464k = new byte[]{0};
        this.f367466m = "";
        this.f367459f = aVar;
        this.f367461h = updateRequest.f307377b;
        arrayList.addAll(updateRequest.f307378c);
        this.f367458e = updateRequest.f307384i;
        this.f367462i = updateRequest.f307379d;
        this.f367464k = updateRequest.f307380e;
        this.f367465l = updateRequest.f307381f;
        this.f367466m = updateRequest.f307382g;
        this.f367463j = updateRequest.f307383h;
    }

    @Override // tw0.b
    public void a() {
        n1 n1Var;
        this.f367409d = true;
        Object[] objArr = new Object[1];
        nw0.f fVar = this.f367467n;
        objArr[0] = fVar != null ? Integer.valueOf(fVar.hashCode()) : null;
        m2.j("MicroMsg.UpdateSubscribeMsgListTask", "updateSubscribeMsgList cancel task: %s", objArr);
        this.f367458e = null;
        nw0.b bVar = nw0.b.f314845a;
        nw0.f fVar2 = this.f367467n;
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

    @Override // tw0.b
    public String b() {
        return (this.f367406a.length() > 0 ? this.f367406a : this.f367461h) + ",1";
    }

    @Override // tw0.m
    public void run() {
        nw0.f fVarC;
        m2.j("MicroMsg.UpdateSubscribeMsgListTask", "updateSubscribeMsgList %s, isOpened: %b", this.f367406a, Boolean.valueOf(this.f367462i));
        s sVar = new s(this);
        boolean z16 = this.f367463j;
        List templates = this.f367460g;
        nw0.c cVar = nw0.d.f314847a;
        if (z16) {
            fVarC = cVar.b(this.f367406a, this.f367461h, templates, this.f367466m, sVar, this.f367462i, this.f367464k, this.f367465l);
        } else {
            String username = this.f367406a;
            boolean z17 = this.f367462i;
            kotlin.jvm.internal.o.g(username, "username");
            String appId = this.f367461h;
            kotlin.jvm.internal.o.g(appId, "appId");
            kotlin.jvm.internal.o.g(templates, "templates");
            fVarC = cVar.c(username, appId, z17, sVar, templates, 1, new byte[0], (384 & 128) != 0 ? null : null, (384 & 256) != 0 ? "" : null);
        }
        this.f367467n = fVarC;
        c(fVarC);
    }
}
