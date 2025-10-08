package hd3;

import com.tencent.mm.autogen.events.SnsPostSuccessEvent;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsPostSuccessEvent f260691d;

    /* renamed from: e */
    public final /* synthetic */ o f260692e;

    public l(o oVar, SnsPostSuccessEvent snsPostSuccessEvent) {
        this.f260692e = oVar;
        this.f260691d = snsPostSuccessEvent;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        g gVar = new g();
        gVar.f260685a = this.f260691d.f52170g.f213450a;
        this.f260692e.r(gVar);
    }
}
