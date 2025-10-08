package wh0;

import android.content.Context;
import com.qcloud.qvb.XNet;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Random;
import kotlin.Result;
import kotlinx.coroutines.q;
import oh5.f0;
import rg0.j1;

/* loaded from: classes11.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f391960d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f391961e;

    public k(p pVar, q qVar) {
        this.f391960d = pVar;
        this.f391961e = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f391960d.f391992v) {
            p pVar = this.f391960d;
            Context context = pVar.S;
            String str = pVar.f391981k;
            String str2 = pVar.f391982l;
            String str3 = pVar.f391983m;
            pVar.getClass();
            Random random = new Random();
            StringBuffer stringBuffer = new StringBuffer();
            for (int i16 = 0; i16 < 15; i16++) {
                stringBuffer.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(random.nextInt(62)));
            }
            m2.e("MicroMsg.MMXp2pWrapper", "xp2p Wrapper randomString " + ((Object) stringBuffer), null);
            String string = stringBuffer.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            pVar.f391989s = string;
            try {
                XNet.create(context, str, str2, str3, string);
                XNet.setLoggerCallback(new c());
            } catch (Exception e16) {
                m2.n("MicroMsg.MMXp2pWrapper", e16, "", new Object[0]);
                p.X = false;
                m2.e("MicroMsg.MMXp2pWrapper", "xp2p Wrapper init P2P error ", null);
            }
            this.f391960d.f391992v = false;
            j1.n().a(this.f391960d.V);
            p.a(this.f391960d);
            m2.j("MicroMsg.MMXp2pWrapper", "xp2p Wrapper startP2pService end", null);
        } else {
            p pVar2 = this.f391960d;
            pVar2.R = false;
            pVar2.U.d();
            p.a(this.f391960d);
            m2.j("MicroMsg.MMXp2pWrapper", "xp2p Wrapper startP2pService stopTimer", null);
        }
        q qVar = this.f391961e;
        Result.Companion companion = Result.INSTANCE;
        qVar.resumeWith(Result.m311constructorimpl(f0.f319900a));
    }
}
