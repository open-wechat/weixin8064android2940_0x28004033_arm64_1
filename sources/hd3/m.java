package hd3;

import com.tencent.mm.autogen.events.SnsPostFailEvent;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.n8;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsPostFailEvent f260693d;

    /* renamed from: e */
    public final /* synthetic */ o f260694e;

    public m(o oVar, SnsPostFailEvent snsPostFailEvent) {
        this.f260694e = oVar;
        this.f260693d = snsPostFailEvent;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        n8.b().q().w(589825, Boolean.TRUE);
        g gVar = new g();
        SnsPostFailEvent snsPostFailEvent = this.f260693d;
        gVar.f260685a = snsPostFailEvent.f52168g.f213194a;
        this.f260694e.q(gVar);
        m2.j("MicroMsg.SendSnsFailNotification", "SnsPostFailEventListener receive id:%s", String.valueOf(snsPostFailEvent.f52168g.f213194a));
    }
}
