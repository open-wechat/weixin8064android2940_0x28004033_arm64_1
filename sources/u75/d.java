package u75;

import android.util.SparseArray;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class d implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f370905d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f370906e;

    public d(int i16, j jVar) {
        this.f370905d = i16;
        this.f370906e = jVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        a85.j jVar = (a85.j) obj;
        boolean z16 = jVar instanceof a85.e;
        int i16 = this.f370905d;
        if (z16) {
            StringBuilder sb6 = new StringBuilder("decoder ");
            sb6.append(i16);
            sb6.append(" error ");
            a85.e eVar = (a85.e) jVar;
            sb6.append(eVar.f1600a);
            n85.c.f309425a.e("MicroMsg.ILinkVoIP.DecoderManager", sb6.toString(), new Object[0]);
            j jVar2 = this.f370906e;
            c cVar = (c) jVar2.f371011m.get(i16);
            if (cVar != null) {
                cVar.a();
            }
            jVar2.f371011m.remove(i16);
            SparseArray sparseArray = jVar2.f371012n;
            if (sparseArray.indexOfKey(i16) < 0) {
                sparseArray.put(i16, new b(0, 1, null));
            }
            ((b) sparseArray.get(i16)).f370852a++;
            kotlinx.coroutines.u2.b(continuation.getContext(), new CancellationException("mid " + i16 + ' ' + eVar.f1600a));
        } else {
            n85.c.f309425a.w("MicroMsg.ILinkVoIP.DecoderManager", "decoder " + i16 + " state change " + jVar, new Object[0]);
        }
        return oh5.f0.f319900a;
    }
}
