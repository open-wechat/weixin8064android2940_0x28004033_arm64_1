package s;

import java.nio.channels.SocketChannel;

/* loaded from: classes11.dex */
public class a extends mb5.b {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f351230b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(bVar);
        this.f351230b = bVar;
    }

    @Override // mb5.b
    public boolean a() {
        SocketChannel socketChannel = this.f351230b.f351231i;
        return socketChannel != null ? socketChannel.isConnected() && super.a() : super.a();
    }

    @Override // mb5.b
    public boolean b() {
        b bVar = this.f351230b;
        if (bVar.f351231i == null) {
            return super.b();
        }
        g.b.b(bVar.f351237o.i() + ", channel isConnected:" + bVar.f351231i.isConnected() + ", writable:" + super.b(), new Object[0]);
        return bVar.f351231i.isConnected() && super.b();
    }
}
