package um;

import com.tencent.mm.autogen.mmdata.rpt.ChatBoxGroupActionStruct;
import nt0.s1;

/* loaded from: classes7.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f374172d;

    public d(h hVar) {
        this.f374172d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
        h hVar = this.f374172d;
        String strI3 = hVar.I3();
        ((hw.a) iVar).getClass();
        boolean zY = s1.y(strI3);
        ChatBoxGroupActionStruct chatBoxGroupActionStruct = new ChatBoxGroupActionStruct();
        chatBoxGroupActionStruct.f52879d = chatBoxGroupActionStruct.b("roomUsername", hVar.I3(), true);
        chatBoxGroupActionStruct.f52880e = 4;
        chatBoxGroupActionStruct.f52881f = zY ? 1L : 0L;
        chatBoxGroupActionStruct.k();
    }
}
