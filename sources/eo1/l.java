package eo1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class l implements ln.n {

    /* renamed from: a */
    public final /* synthetic */ n f222475a;

    public l(n nVar) {
        this.f222475a = nVar;
    }

    public void a(int i16, String str, String str2) {
        m2.j("MicroMsg.MsgFileWorker_Video", "onDownloadCallback errCode:%d, errMsg:%s", Integer.valueOf(i16), str);
        n nVar = this.f222475a;
        if (i16 == 0) {
            nVar.j(nVar.f222478n, str2);
        } else {
            m2.e("MicroMsg.MsgFileWorker_Video", "download fail", null);
            nVar.a();
        }
    }
}
