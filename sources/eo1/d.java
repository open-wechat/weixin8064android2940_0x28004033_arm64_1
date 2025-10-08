package eo1;

import com.tencent.mm.choosemsgfile.compat.MsgFile;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes3.dex */
public abstract class d implements Runnable, c65.a {

    /* renamed from: d, reason: collision with root package name */
    public final fo1.a f222458d;

    /* renamed from: e, reason: collision with root package name */
    public a f222459e;

    /* renamed from: f, reason: collision with root package name */
    public long f222460f;

    /* renamed from: g, reason: collision with root package name */
    public long f222461g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f222462h = false;

    /* renamed from: i, reason: collision with root package name */
    public final Runnable f222463i = new c(this);

    public d(fo1.a aVar, a aVar2, c65.b bVar) {
        this.f222458d = aVar;
        this.f222459e = aVar2;
        if (bVar != null) {
            bVar.keep(this);
        }
    }

    public synchronized void a() {
        m2.j("MicroMsg.MsgFileWorker_Base", "callFail", null);
        a aVar = this.f222459e;
        if (aVar != null) {
            aVar.c();
            this.f222459e = null;
        }
    }

    public synchronized void b(long j16, long j17) {
        a aVar;
        this.f222460f = j16;
        this.f222461g = j17;
        if (this.f222462h && (aVar = this.f222459e) != null) {
            aVar.a(j16, j17);
        }
    }

    public synchronized void c(MsgFile msgFile) {
        m2.j("MicroMsg.MsgFileWorker_Base", "onDownloadSuccess msgFile:%s", msgFile);
        a aVar = this.f222459e;
        if (aVar != null) {
            aVar.d(msgFile);
            this.f222459e = null;
        }
    }

    public abstract boolean d();

    @Override // c65.a
    public void dead() {
    }

    public abstract boolean e();

    public abstract void g();

    @Override // java.lang.Runnable
    public void run() {
        x3.i(this.f222463i, 2000L);
        g();
    }

    public String toString() {
        return "MsgFileWorker_Base{mMsgItem=" + this.f222458d + '}';
    }
}
