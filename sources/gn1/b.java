package gn1;

import com.tencent.mm.sdk.platformtools.m2;
import java.net.Socket;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public c f254662a;

    /* renamed from: b, reason: collision with root package name */
    public Socket f254663b;

    public b() {
        c cVar = c.f254664d;
        this.f254662a = cVar;
        m2.j("ScreenRecord.Main", "try socket init ", null);
        this.f254662a = cVar;
        Socket socket = new Socket();
        this.f254663b = socket;
        m2.j("ScreenRecord.Main", "socket:" + this.f254663b + ',' + socket, null);
    }
}
