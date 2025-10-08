package gn1;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes13.dex */
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f254659d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f254660e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f254661f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, String str, int i16, Continuation continuation) {
        super(2, continuation);
        this.f254659d = bVar;
        this.f254660e = str;
        this.f254661f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f254659d, this.f254660e, this.f254661f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IOException {
        a aVar = (a) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        aVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IOException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        String str = this.f254660e;
        int i16 = this.f254661f;
        b bVar = this.f254659d;
        c cVar = bVar.f254662a;
        if (cVar == c.f254664d || cVar == c.f254668h || cVar == c.f254667g) {
            try {
                bVar.f254662a = c.f254665e;
                Socket socket = bVar.f254663b;
                o.d(socket);
                socket.connect(new InetSocketAddress(str, i16), 2000);
                bVar.f254662a = c.f254666f;
            } catch (SocketTimeoutException e16) {
                m2.e("client_connection", "connection timeout", e16);
                bVar.f254662a = c.f254667g;
                bVar.f254663b = new Socket();
            } catch (Exception e17) {
                m2.e("client_connection", "Fail connection", e17);
                bVar.f254662a = c.f254668h;
                bVar.f254663b = new Socket();
            }
        }
        return f0.f319900a;
    }
}
