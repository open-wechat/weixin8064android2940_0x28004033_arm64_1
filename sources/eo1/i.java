package eo1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class i implements ln.l {

    /* renamed from: a */
    public final /* synthetic */ k f222471a;

    public i(k kVar) {
        this.f222471a = kVar;
    }

    @Override // ln.l
    public void a(long j16, long j17, n1 n1Var) {
        this.f222471a.b(j16, j17);
    }

    @Override // ln.l
    public void b(int i16, String str) {
        m2.j("MicroMsg.MsgFileWorker_Image", "DownloadCallback errCode:%d, errMsg:%s", Integer.valueOf(i16), str);
        k kVar = this.f222471a;
        if (i16 != 0) {
            m2.e("MicroMsg.MsgFileWorker_Image", "download fail", null);
            kVar.a();
        } else if (!(kVar.f222458d instanceof fo1.b)) {
            kVar.a();
        } else {
            m2.e("MicroMsg.MsgFileWorker_Image", "mMsgItem isn't AppMsgImageMsgItem, err", null);
            kVar.j((fo1.b) kVar.f222458d);
        }
    }
}
