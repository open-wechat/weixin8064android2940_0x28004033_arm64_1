package fx4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import ln.n;
import t64.t;

/* loaded from: classes3.dex */
public class f implements t {

    /* renamed from: d */
    public final /* synthetic */ i8 f233998d;

    /* renamed from: e */
    public final /* synthetic */ n f233999e;

    public f(g gVar, i8 i8Var, n nVar) {
        this.f233998d = i8Var;
        this.f233999e = nVar;
    }

    @Override // t64.t
    public void a(Long l16, long j16, long j17, boolean z16) {
        n nVar;
        if (l16 == null || !z16) {
            m2.j("MicroMsg.ChooseMsgFileCompat", "onDownloadProgress, it's not origin video task, return", null);
            return;
        }
        if (com.tencent.mm.ui.chatting.gallery.k.f189055a.a(l16.longValue()) == null) {
            m2.j("MicroMsg.ChooseMsgFileCompat", "onFinishDownload, downloader is null, ignore it", null);
        } else if (l16.longValue() == this.f233998d.getMsgId() && j17 > 0 && (nVar = this.f233999e) != null) {
            ((eo1.l) nVar).f222475a.b((int) j16, (int) j17);
        }
    }

    @Override // t64.t
    public void b(Long l16, long j16, long j17, boolean z16) {
        if (l16 == null || !z16) {
            m2.j("MicroMsg.ChooseMsgFileCompat", "onDataAvailable, it's not origin video task, return", null);
        } else {
            m2.j("MicroMsg.ChooseMsgFileCompat", "onDataAvailable msgId:%d", l16);
        }
    }

    @Override // t64.t
    public void c(Long l16, int i16, boolean z16) {
        if (l16 == null || !z16) {
            m2.j("MicroMsg.ChooseMsgFileCompat", "onFinishDownload, it's not origin video task, return", null);
            return;
        }
        m2.j("MicroMsg.ChooseMsgFileCompat", "onFinishDownload msgId:%d", l16);
        t64.k kVarC = com.tencent.mm.ui.chatting.gallery.k.f189055a.c(l16.longValue());
        if (kVarC == null) {
            m2.j("MicroMsg.ChooseMsgFileCompat", "onFinishDownload, downloader is null, ignore it", null);
            return;
        }
        kVarC.f361790l = null;
        n nVar = this.f233999e;
        if (nVar != null) {
            ((eo1.l) nVar).a(i16, "", kVarC.n());
        }
    }

    @Override // t64.t
    public void d(Long l16, boolean z16) {
        if (l16 == null || !z16) {
            m2.j("MicroMsg.ChooseMsgFileCompat", "onStopDownload, it's not origin video task, return", null);
            return;
        }
        m2.j("MicroMsg.ChooseMsgFileCompat", "onStopDownload msgId:%d", l16);
        t64.k kVarC = com.tencent.mm.ui.chatting.gallery.k.f189055a.c(l16.longValue());
        if (kVarC == null) {
            m2.j("MicroMsg.ChooseMsgFileCompat", "onFinishDownload, downloader is null, ignore it", null);
        } else {
            kVarC.f361790l = null;
        }
    }

    @Override // t64.t
    public void e(Long l16, long j16, long j17, boolean z16) {
        if (l16 == null || !z16) {
            m2.j("MicroMsg.ChooseMsgFileCompat", "onMoovReady, it's not origin video task, return", null);
        } else {
            m2.j("MicroMsg.ChooseMsgFileCompat", "onMoovReady msgId:%d", l16);
        }
    }

    @Override // t64.t
    public void g(Long l16, boolean z16) {
        if (l16 == null || !z16) {
            m2.j("MicroMsg.ChooseMsgFileCompat", "onStartDownload, it's not origin video task, return", null);
        } else {
            m2.j("MicroMsg.ChooseMsgFileCompat", "onStartDownload msgId:%d", l16);
        }
    }
}
