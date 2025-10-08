package h74;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.WeakPtr;

/* loaded from: classes15.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b94.y f259693d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f259694e;

    public g(b94.y yVar, o oVar) {
        this.f259693d = yVar;
        this.f259694e = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("removeListener ");
        b94.y yVar = this.f259693d;
        sb6.append(yVar);
        m2.j("MicroMsg.AudioRecorderImpl", sb6.toString(), null);
        this.f259694e.f259711n.remove(new WeakPtr(yVar));
    }
}
