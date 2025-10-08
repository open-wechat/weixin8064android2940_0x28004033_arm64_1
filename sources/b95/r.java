package b95;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class r implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13624d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f13625e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f13626f;

    public r(int i16, boolean z16, v vVar) {
        this.f13624d = i16;
        this.f13625e = z16;
        this.f13626f = vVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws IOException {
        d95.j jVar = (d95.j) obj;
        boolean z16 = jVar instanceof d95.e;
        v vVar = this.f13626f;
        int i16 = this.f13624d;
        if (z16) {
            m2.e("MicroMsg.ILinkVoIP.EncoderManager", "on codec " + i16 + " state error " + ((d95.e) jVar).f209321a, null);
            if (this.f13625e) {
                vVar.f13646r[i16].f13617b++;
            } else {
                vVar.f13646r[i16].f13616a++;
            }
            vVar.f13646r[i16].f13618c = false;
            vVar.i(i16);
            vVar.f13646r[i16].f13620e = true;
        } else if (kotlin.jvm.internal.o.b(jVar, d95.i.f209325a)) {
            m2.j("MicroMsg.ILinkVoIP.EncoderManager", "configHWEncoder: on codec " + i16 + " state working", null);
            vVar.f13646r[i16].f13618c = true;
        } else if (jVar instanceof d95.h) {
            m2.s("MicroMsg.ILinkVoIP.EncoderManager", "on codec " + i16 + " state reset", null);
            k kVar = vVar.f13646r[i16];
            kVar.f13618c = false;
            kVar.f13619d = true;
        } else {
            vVar.f13646r[i16].f13618c = false;
        }
        return oh5.f0.f319900a;
    }
}
