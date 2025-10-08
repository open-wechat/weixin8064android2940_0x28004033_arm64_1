package a01;

import com.tencent.mm.sdk.event.q;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.k;
import oh5.f0;
import zq.n;

/* loaded from: classes.dex */
public final class a implements k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f33d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f34e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f35f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f36g;

    public a(int i16, String str, String str2, String str3) {
        this.f33d = i16;
        this.f34e = str;
        this.f35f = str2;
        this.f36g = str3;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        zt0.a aVar = (zt0.a) obj;
        if (aVar.f9202a == au0.f.f9194e) {
            m2.j("MicroMsg.Account.AccountComplianceReceiver", "onSceneEnd " + aVar.f9203b + ' ' + aVar.f9204c + ' ' + aVar.f9205d, null);
            zz0.c cVar = new zz0.c(zz0.b.f448310e, this.f33d, this.f34e, this.f35f, this.f36g);
            ((zz0.a) q.f181913a.a(zz0.a.class)).B3(cVar);
            Iterator it = ((zq.e) ((zq.c) zq.g.f(zz0.h.class)).all()).iterator();
            while (it.hasNext()) {
                zq.q qVar = (zq.q) it.next();
                if (zq.g.d(zq.g.f446839c, qVar)) {
                    zz0.h iStaticAccountPolicyAgree = (zz0.h) ((n) qVar.get());
                    o.g(iStaticAccountPolicyAgree, "iStaticAccountPolicyAgree");
                    ((b01.i) iStaticAccountPolicyAgree).onChanged(cVar);
                }
            }
        }
        return f0.f319900a;
    }
}
