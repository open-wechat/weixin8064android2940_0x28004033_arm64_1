package h45;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes11.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f259075d;

    public f(j jVar) {
        this.f259075d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException {
        c cVar = c.Finished;
        j jVar = this.f259075d;
        nn5.i iVar = jVar.f259081b;
        c cVar2 = c.Failed;
        if (iVar != null) {
            nn5.c cVar3 = new nn5.c(nn5.j.GET, "https://api.twitter.com/1.1/account/verify_credentials.json");
            on5.b bVar = jVar.f259080a;
            nn5.i iVar2 = jVar.f259081b;
            on5.a aVar = (on5.a) bVar;
            aVar.getClass();
            String str = "signing request: " + cVar3.b();
            nn5.a aVar2 = aVar.f321154a;
            aVar2.a(str);
            if (!("".equals(iVar2.f312929d) && "".equals(iVar2.f312930e))) {
                cVar3.d("oauth_token", iVar2.f312929d);
            }
            aVar2.a("setting token to: " + iVar2);
            aVar.a(cVar3, iVar2);
            aVar.b(cVar3);
            try {
                if (cVar3.c().f312924a != 200) {
                    cVar = cVar2;
                }
                cVar2 = cVar;
            } catch (Exception e16) {
                m2.n("MicroMsg.Twitter", e16, "request error.", new Object[0]);
            }
        }
        jVar.f259088i.sendMessage(jVar.f259088i.obtainMessage(1010, cVar2));
    }
}
