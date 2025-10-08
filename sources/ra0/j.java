package ra0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class j implements e {

    /* renamed from: a */
    public final /* synthetic */ n f343692a;

    public j(n nVar) {
        this.f343692a = nVar;
    }

    public void a(int i16, String recordFilePath) {
        kotlin.jvm.internal.o.g(recordFilePath, "recordFilePath");
        n nVar = this.f343692a;
        q qVar = nVar.f343699e;
        q qVar2 = q.f343711f;
        if (qVar == qVar2) {
            return;
        }
        m2.j("MicroMsg.TingAudioRecorderService", "Finish Record", null);
        nVar.f343699e = qVar2;
        zs4.b.g(new k(nVar, i16, recordFilePath));
    }
}
