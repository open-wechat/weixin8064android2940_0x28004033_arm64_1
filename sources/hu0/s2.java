package hu0;

import java.util.HashMap;
import oe2.j4;
import oe2.k4;

/* loaded from: classes14.dex */
public class s2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f265082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object[] f265083e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hb0.j0 f265084f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w2 f265085g;

    public s2(w2 w2Var, String str, Object[] objArr, hb0.j0 j0Var) {
        this.f265085g = w2Var;
        this.f265082d = str;
        this.f265083e = objArr;
        this.f265084f = j0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        dm.g gVar;
        w2 w2Var = this.f265085g;
        HashMap map = (HashMap) w2Var.f265163f;
        String str = this.f265082d;
        dm.n nVar = (dm.n) map.remove(str);
        Object[] objArr = this.f265083e;
        if (nVar != null) {
            gVar = new dm.g();
            int iBa = ((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).Ba(nVar.field_mediaId, gVar);
            if (iBa == 0) {
                w2Var.p(objArr, gVar, nVar, false);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OnlineVideoService", "stop video stream download error. ret %d, mediaId %s", Integer.valueOf(iBa), nVar.field_mediaId);
            }
        } else {
            nVar = (dm.n) ((HashMap) w2Var.f265164g).remove(str);
            gVar = (dm.g) ((HashMap) w2Var.f265165h).remove(str);
            if (nVar != null && gVar != null) {
                w2Var.p(objArr, gVar, nVar, true);
            }
        }
        ((HashMap) w2Var.f265162e).remove(str);
        hb0.j0 j0Var = this.f265084f;
        if (j0Var != null) {
            k4 k4Var = (k4) j0Var;
            k4Var.f318981a.a(new j4(k4Var.f318982b, nVar, gVar));
        }
    }
}
