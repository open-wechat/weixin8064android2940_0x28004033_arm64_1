package go3;

import com.tencent.mm.autogen.events.PayAuthNativeEvent;
import dl.eo;

/* loaded from: classes9.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PayAuthNativeEvent f254970d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f254971e;

    public o0(p pVar, PayAuthNativeEvent payAuthNativeEvent) {
        this.f254971e = pVar;
        this.f254970d = payAuthNativeEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        p pVar = this.f254971e;
        if (pVar.f254999v != null) {
            eo eoVar = this.f254970d.f51957h;
            if (eoVar == null || eoVar.f212726a != 1) {
                pVar.p(false, null);
            }
        }
    }
}
