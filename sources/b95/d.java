package b95;

import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.u2;

/* loaded from: classes13.dex */
public final class d implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13561d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f13562e;

    public d(int i16, j jVar) {
        this.f13561d = i16;
        this.f13562e = jVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        d95.j jVar = (d95.j) obj;
        boolean z16 = jVar instanceof d95.e;
        int i16 = this.f13561d;
        if (z16) {
            StringBuilder sb6 = new StringBuilder("decoder ");
            sb6.append(i16);
            sb6.append(" error ");
            d95.e eVar = (d95.e) jVar;
            sb6.append(eVar.f209321a);
            m2.e("MicroMsg.ILinkVoIP.DecoderManager", sb6.toString(), null);
            j jVar2 = this.f13562e;
            c cVar = (c) jVar2.f13613m.get(i16);
            if (cVar != null) {
                cVar.a();
            }
            jVar2.f13613m.remove(i16);
            SparseArray sparseArray = jVar2.f13614n;
            if (sparseArray.indexOfKey(i16) < 0) {
                sparseArray.put(i16, new b(0, 1, null));
            }
            ((b) sparseArray.get(i16)).f13545a++;
            u2.b(continuation.getContext(), new CancellationException("mid " + i16 + ' ' + eVar.f209321a));
        } else {
            m2.s("MicroMsg.ILinkVoIP.DecoderManager", "decoder " + i16 + " state change " + jVar, null);
        }
        return oh5.f0.f319900a;
    }
}
