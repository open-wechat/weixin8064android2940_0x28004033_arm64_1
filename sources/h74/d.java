package h74;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.WeakPtr;

/* loaded from: classes15.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b94.y f259687d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f259688e;

    public d(b94.y yVar, o oVar) {
        this.f259687d = yVar;
        this.f259688e = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("addListener ");
        b94.y yVar = this.f259687d;
        sb6.append(yVar);
        m2.j("MicroMsg.AudioRecorderImpl", sb6.toString(), null);
        WeakPtr weakPtr = new WeakPtr(yVar);
        o oVar = this.f259688e;
        oVar.f259711n.add(weakPtr);
        if (!oVar.f259709i || yVar == null) {
            return;
        }
        yVar.G();
    }
}
