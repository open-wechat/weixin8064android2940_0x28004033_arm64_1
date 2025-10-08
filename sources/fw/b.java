package fw;

import bw.h1;
import bw.q1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.c4;
import d30.a0;
import kotlin.Result;
import kotlinx.coroutines.q;

/* loaded from: classes7.dex */
public final class b implements a0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f233901d;

    public b(q qVar) {
        this.f233901d = qVar;
    }

    @Override // d30.a0
    public void f(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, String str2, n1 n1Var) {
        c4 c4Var = (c4) obj;
        if (c4Var != null) {
            c4Var.dismiss();
        }
        boolean z16 = i18 == 0 && i19 == 0;
        q qVar = this.f233901d;
        if (z16) {
            m2.j("MicroMsg.DownloadHelper", "[+] onImgTaskEnd called and download successfully, img_local_id:" + j16 + ", msg_local_id:" + j17, null);
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(new q1(h1.OK, null)));
            return;
        }
        m2.e("MicroMsg.DownloadHelper", "[-] onImgTaskEnd called with download failure, " + i18 + ',' + i19 + ", img_local_id:" + j16 + ", msg_local_id:" + j17, null);
        Result.Companion companion2 = Result.INSTANCE;
        qVar.resumeWith(Result.m311constructorimpl(new q1(h1.IMG_DOWNLOAD_FAILURE, null)));
    }

    @Override // d30.a0
    public void p(long j16, long j17, String str, int i16, int i17, Object obj) {
        m2.j("MicroMsg.DownloadHelper", "[+] onImgTaskCanceled called, img_local_id:" + j16 + ", msg_local_id:" + j17, null);
        try {
            q qVar = this.f233901d;
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(new q1(h1.CANCELLED, null)));
        } catch (Throwable th6) {
            m2.n("MicroMsg.DownloadHelper", th6, "[-] fail to resume cont.", new Object[0]);
        }
    }

    @Override // d30.a0
    public void q(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, n1 n1Var) {
    }
}
