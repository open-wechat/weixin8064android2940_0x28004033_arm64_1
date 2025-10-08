package tv2;

import aw0.m2;
import gb0.e1;
import hu0.w2;

/* loaded from: classes4.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f367213d;

    /* renamed from: e */
    public final /* synthetic */ String f367214e;

    /* renamed from: f */
    public final /* synthetic */ String f367215f;

    /* renamed from: g */
    public final /* synthetic */ g f367216g;

    public a(g gVar, String str, String str2, String str3) {
        this.f367216g = gVar;
        this.f367213d = str;
        this.f367214e = str2;
        this.f367215f = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
        w2 w2VarGa = m2.ga();
        f fVar = this.f367216g.f367247g;
        dm.n nVar = new dm.n();
        nVar.f214947d = "task_GameOnlineVideoProxy";
        nVar.field_mediaId = this.f367213d;
        nVar.D1 = this.f367214e;
        nVar.f214980y1 = 1;
        nVar.W = 3;
        nVar.Z = 4;
        nVar.field_fullpath = this.f367215f;
        nVar.T1 = fVar;
        w2VarGa.d(nVar, false);
    }
}
