package u75;

import java.io.IOException;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class r implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f371140d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f371141e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f371142f;

    public r(int i16, boolean z16, v vVar) {
        this.f371140d = i16;
        this.f371141e = z16;
        this.f371142f = vVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws IOException {
        a85.j jVar = (a85.j) obj;
        boolean z16 = jVar instanceof a85.e;
        v vVar = this.f371142f;
        int i16 = this.f371140d;
        if (z16) {
            n85.c.f309425a.e("MicroMsg.ILinkVoIP.EncoderManager", "on codec " + i16 + " state error " + ((a85.e) jVar).f1600a, new Object[0]);
            if (this.f371141e) {
                vVar.f371224r[i16].f371027b++;
            } else {
                vVar.f371224r[i16].f371026a++;
            }
            vVar.f371224r[i16].f371028c = false;
            vVar.i(i16);
            vVar.f371224r[i16].f371030e = true;
        } else if (kotlin.jvm.internal.o.b(jVar, a85.i.f1604a)) {
            n85.c.f309425a.i("MicroMsg.ILinkVoIP.EncoderManager", "configHWEncoder: on codec " + i16 + " state working", new Object[0]);
            vVar.f371224r[i16].f371028c = true;
        } else if (jVar instanceof a85.h) {
            n85.c.f309425a.w("MicroMsg.ILinkVoIP.EncoderManager", "on codec " + i16 + " state reset", new Object[0]);
            k kVar = vVar.f371224r[i16];
            kVar.f371028c = false;
            kVar.f371029d = true;
        } else {
            vVar.f371224r[i16].f371028c = false;
        }
        return oh5.f0.f319900a;
    }
}
