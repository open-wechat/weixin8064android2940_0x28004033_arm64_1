package hf3;

import aw0.b3;
import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import jp1.s;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class j implements dm.m {

    /* renamed from: d */
    public final /* synthetic */ k f261275d;

    public j(k kVar) {
        this.f261275d = kVar;
    }

    @Override // dm.m
    public void e(String str, int i16, dm.g gVar) {
        k kVar = this.f261275d;
        if (i16 != 0) {
            if (((if3.i) ((q70.k) n0.c(q70.k.class))).f269771d != null) {
                String filename = kVar.f261276h.f214977v1;
                o.f(filename, "filename");
                long j16 = kVar.f261274g;
                b3.A(filename);
            }
            kVar.d(2, i16);
            return;
        }
        s sVar = (s) n0.c(s.class);
        long j17 = kVar.f261273f;
        String strF0 = kVar.f261272e.F0();
        o.f(strF0, "getFromUser(...)");
        ((bf3.e) sVar).ga(3L, j17, strF0, kVar.f261272e.D0(), kVar.f261272e.O0(), kVar.f261272e.E0(), kVar.f261272e.getCreateTime());
        if (((if3.i) ((q70.k) n0.c(q70.k.class))).f269771d != null) {
            String filename2 = kVar.f261276h.f214977v1;
            o.f(filename2, "filename");
            b3.O(filename2, (int) kVar.f261274g);
        }
        i.e(kVar, 1, 0, 2, null);
    }

    @Override // dm.m
    public void f(String str, long j16, long j17) {
        k kVar = this.f261275d;
        kVar.f261274g = j16;
        kVar.f();
        m2.j("MicroMsg.C2CVideoMsgTask", "c2c video pre download progress, msgId:" + kVar.f261272e.getMsgId() + ", msgSvrId:" + kVar.f261273f + "offset:" + kVar.f261274g + ", total:" + j17, null);
    }

    @Override // dm.m
    public void onDataAvailable(String str, long j16, long j17) {
    }

    @Override // dm.m
    public void onM3U8Ready(String str, String str2) {
    }

    @Override // dm.m
    public void onMoovReady(String str, long j16, long j17, CdnLogic.VideoInfo videoInfo) {
    }
}
