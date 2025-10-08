package w63;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f389187d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f389188e;

    public a(b bVar, g gVar) {
        this.f389188e = bVar;
        this.f389187d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f389188e.f389192a;
        dVar.getClass();
        g gVar = this.f389187d;
        m2.j("MicroMsg.ForwardMgr", "receive buf bufIndex: %d receiveIndex: %d", Integer.valueOf(gVar.f389244c), Integer.valueOf(dVar.f389226c));
        int i16 = dVar.f389226c;
        if (i16 != gVar.f389244c) {
            dVar.f389227d.add(gVar);
            dVar.a();
        } else {
            dVar.f389226c = i16 + 1;
            ((a1) dVar.f389229f).a(gVar.f389243b);
            dVar.a();
        }
    }
}
