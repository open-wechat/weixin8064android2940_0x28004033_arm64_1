package hu0;

import java.util.HashMap;

/* loaded from: classes14.dex */
public class r2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f265070d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object[] f265071e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w2 f265072f;

    public r2(w2 w2Var, String str, Object[] objArr) {
        this.f265072f = w2Var;
        this.f265070d = str;
        this.f265071e = objArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        w2 w2Var = this.f265072f;
        HashMap map = (HashMap) w2Var.f265163f;
        String str = this.f265070d;
        dm.n nVar = (dm.n) map.remove(str);
        Object[] objArr = this.f265071e;
        if (nVar != null) {
            dm.g gVar = new dm.g();
            int iBa = ((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).Ba(nVar.field_mediaId, gVar);
            if (iBa == 0) {
                w2Var.p(objArr, gVar, nVar, false);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OnlineVideoService", "stop video stream download error. ret %d, mediaId %s", Integer.valueOf(iBa), nVar.field_mediaId);
            }
        } else {
            dm.n nVar2 = (dm.n) ((HashMap) w2Var.f265164g).remove(str);
            dm.g gVar2 = (dm.g) ((HashMap) w2Var.f265165h).remove(str);
            if (nVar2 != null && gVar2 != null) {
                w2Var.p(objArr, gVar2, nVar2, true);
            }
        }
        ((HashMap) w2Var.f265162e).remove(str);
    }
}
