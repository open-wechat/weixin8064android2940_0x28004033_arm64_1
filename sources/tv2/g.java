package tv2;

import aw0.m2;
import com.tencent.mm.modelvideo.MMVideoView;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import gb0.e1;
import hu0.w2;

/* loaded from: classes4.dex */
public class g implements aw0.g0 {

    /* renamed from: d */
    public final MMVideoView f367244d;

    /* renamed from: e */
    public String f367245e;

    /* renamed from: f */
    public boolean f367246f;

    /* renamed from: g */
    public final f f367247g = new f(this, null);

    public g(MMVideoView mMVideoView) {
        this.f367244d = mMVideoView;
    }

    @Override // aw0.g0
    public void a(String str, int i16, int i17) {
        String str2 = this.f367245e;
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        if (str2.equals(str)) {
            ((e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
            m2.ga().n(str, i16, i17, 0);
        }
    }

    @Override // aw0.g0
    public void b(aw0.f0 f0Var) {
    }

    @Override // aw0.g0
    public void c(String str, String str2, String str3) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameOnlineVideoProxy", "%s start http stream[%s, %s, %s]", Integer.valueOf(hashCode()), str, str3, str2);
        this.f367245e = str;
        if (this.f367246f) {
            this.f367246f = false;
            x3.i(new a(this, str, str3, str2), 1000L);
            return;
        }
        ((e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
        w2 w2VarGa = m2.ga();
        dm.n nVar = new dm.n();
        nVar.f214947d = "task_GameOnlineVideoProxy";
        nVar.field_mediaId = str;
        nVar.D1 = str3;
        nVar.f214980y1 = 1;
        nVar.W = 3;
        nVar.Z = 4;
        nVar.field_fullpath = str2;
        nVar.T1 = this.f367247g;
        w2VarGa.d(nVar, false);
    }

    @Override // aw0.g0
    public void d(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameOnlineVideoProxy", "%s, stop stream[%s]", Integer.valueOf(hashCode()), str);
        String str2 = this.f367245e;
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        if (str2.equals(str)) {
            ((e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
            m2.ga().f(str, null);
        }
    }

    @Override // aw0.g0
    public boolean g(String str, int i16, int i17) {
        String str2 = this.f367245e;
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        if (!str2.equals(str)) {
            return false;
        }
        ((e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
        return m2.ga().m(str, i16, i17);
    }
}
