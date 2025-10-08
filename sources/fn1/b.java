package fn1;

import cn1.j;
import cn1.k;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import hn1.d;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import rd5.t0;
import vh5.l;

/* loaded from: classes13.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f231939d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f231940e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f231941f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f231942g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a f231943h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, int i16, c cVar, a aVar, Continuation continuation) {
        super(2, continuation);
        this.f231940e = str;
        this.f231941f = i16;
        this.f231942g = cVar;
        this.f231943h = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f231940e, this.f231941f, this.f231942g, this.f231943h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IOException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f231939d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("ScreenRecord.Main", "thread try connect to server " + this.f231940e + ':' + this.f231941f, null);
            gn1.b bVar = this.f231942g.f231944a;
            String str = this.f231940e;
            int i17 = this.f231941f;
            this.f231939d = 1;
            bVar.getClass();
            Object objG = kotlinx.coroutines.l.g(p1.f293214a, new gn1.a(bVar, str, i17, null), this);
            if (objG != aVar) {
                objG = f0Var;
            }
            if (objG == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        StringBuilder sb6 = new StringBuilder("Socket:");
        sb6.append(this.f231942g.f231944a.f254663b);
        sb6.append("status:");
        Socket socket = this.f231942g.f231944a.f254663b;
        o.d(socket);
        sb6.append(socket.isConnected());
        m2.j("ScreenRecord.Main", sb6.toString(), null);
        Socket socket2 = this.f231942g.f231944a.f254663b;
        if (socket2 != null) {
            o.d(socket2);
            if (socket2.isConnected()) {
                c cVar = this.f231942g;
                Socket socket3 = cVar.f231944a.f254663b;
                o.d(socket3);
                hn1.c cVar2 = (hn1.c) cVar.f231945b;
                cVar2.getClass();
                InputStream inputStream = socket3.getInputStream();
                o.f(inputStream, "getInputStream(...)");
                Reader inputStreamReader = new InputStreamReader(inputStream, wk5.c.f393260a);
                cVar2.f263423c = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                cVar2.f263422b = true;
                kotlinx.coroutines.l.d(h2.f293122d, null, null, new hn1.a(cVar2, null), 3, null);
                in1.a aVar2 = (in1.a) cVar.f231946c;
                aVar2.getClass();
                aVar2.f271227b = socket3.getOutputStream();
                aVar2.f271228c = socket3;
                aVar2.f271226a = true;
                c cVar3 = this.f231942g;
                d dVar = cVar3.f231945b;
                List handlers = cVar3.f231949f;
                hn1.c cVar4 = (hn1.c) dVar;
                cVar4.getClass();
                o.g(handlers, "handlers");
                ((ArrayList) cVar4.f263421a).addAll(handlers);
            }
        }
        a aVar3 = this.f231943h;
        gn1.c errCode = this.f231942g.f231944a.f254662a;
        cn1.l lVar = (cn1.l) aVar3;
        lVar.getClass();
        o.g(errCode, "errCode");
        m2.j("MicroMsg.ScreenCastManager", "realExecuteTcpConnect " + lVar.f25395a.f292775d + " result=" + errCode, null);
        cn1.o oVar = lVar.f25396b;
        if (!oVar.f25420t) {
            m2.j("MicroMsg.ScreenCastManager", "realExecuteTcpConnect canceled baceuse tcpAllowConnectingFlag is false", null);
            c cVar5 = lVar.f25396b.f25417q;
            if (cVar5 != null) {
                cVar5.a();
            }
        } else if (errCode == gn1.c.f254666f) {
            oVar.f25418r = errCode;
            ((t0) t0.f344539d).B(new j(lVar.f25396b, errCode));
        } else if (lVar.f25395a.f292775d < lVar.f25397c.size() - 1) {
            kotlin.jvm.internal.f0 f0Var2 = lVar.f25395a;
            int i18 = f0Var2.f292775d + 1;
            f0Var2.f292775d = i18;
            cn1.o.c(lVar.f25396b, i18, (String) lVar.f25397c.get(i18), lVar.f25398d, lVar);
        } else {
            lVar.f25396b.f25418r = gn1.c.f254669i;
            ((t0) t0.f344539d).B(new k(lVar.f25396b));
        }
        return f0Var;
    }
}
