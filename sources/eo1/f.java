package eo1;

import com.tencent.mm.choosemsgfile.compat.MsgFile;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import gl.q;

/* loaded from: classes3.dex */
public class f implements ln.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f222464a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f222465b;

    public f(g gVar, q qVar) {
        this.f222465b = gVar;
        this.f222464a = qVar;
    }

    @Override // ln.l
    public void a(long j16, long j17, n1 n1Var) {
        this.f222465b.f222466a.b(j16, j17);
    }

    @Override // ln.l
    public void b(int i16, String str) {
        m2.j("MicroMsg.MsgFileWorker_File", "DownloadCallback errCode:%d, errMsg:%s", Integer.valueOf(i16), str);
        if (i16 == 0) {
            MsgFile msgFile = new MsgFile();
            msgFile.f61674d = this.f222465b.f222466a.f222458d.e();
            msgFile.f61675e = this.f222464a.field_fileFullPath;
            msgFile.f61676f = this.f222465b.f222466a.f222458d.d();
            msgFile.f61678h = "file";
            msgFile.f61679i = this.f222465b.f222466a.f222458d.c();
            msgFile.f61677g = this.f222465b.f222466a.f222458d.g() / 1000;
            this.f222465b.f222466a.c(msgFile);
            return;
        }
        if (i16 != 1) {
            m2.e("MicroMsg.MsgFileWorker_File", "download %s fail", this.f222465b.f222466a.f222458d);
            this.f222465b.f222466a.a();
            return;
        }
        h hVar = this.f222465b.f222466a;
        synchronized (hVar) {
            m2.j("MicroMsg.MsgFileWorker_Base", "callStop", null);
            a aVar = hVar.f222459e;
            if (aVar != null) {
                aVar.e();
                hVar.f222459e = null;
            }
        }
    }
}
