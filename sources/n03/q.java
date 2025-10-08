package n03;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class q implements z51.a {

    /* renamed from: a */
    public final /* synthetic */ t f307942a;

    public q(t tVar) {
        this.f307942a = tVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:201:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x038f  */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28, types: [java.lang.Object] */
    @Override // z51.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(org.json.JSONObject r19, android.nfc.cardemulation.HostApduService r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 994
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n03.q.a(org.json.JSONObject, android.nfc.cardemulation.HostApduService):void");
    }

    @Override // z51.a
    public void b(JSONObject resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        l lVar = t.f307946r;
        StringBuilder sb6 = new StringBuilder("onServiceCallback=");
        sb6.append(resp);
        sb6.append(", nfcModuleCallback==null ");
        t tVar = this.f307942a;
        sb6.append(tVar.f307952e == null);
        m2.j("LiteAppNFCServiceMgr", sb6.toString(), null);
        if (b.a(resp)) {
            t.a(tVar);
        }
        i iVar = tVar.f307952e;
        if (iVar != null) {
            iVar.a(resp);
        }
    }
}
