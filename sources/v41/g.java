package v41;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import wk5.n0;

/* loaded from: classes8.dex */
public final class g implements g21.c {

    /* renamed from: d */
    public final ge.n f378225d;

    /* renamed from: e */
    public String f378226e;

    /* renamed from: f */
    public String f378227f;

    /* renamed from: g */
    public int f378228g;

    /* renamed from: h */
    public String f378229h;

    public g(ge.n runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f378225d = runtime;
        this.f378226e = "";
        this.f378227f = "";
        this.f378228g = -1;
        this.f378229h = "";
    }

    public final String a(String str) {
        String str2;
        try {
            int i16 = this.f378228g;
            if (i16 < 0) {
                return "";
            }
            if (i16 == 3 || i16 == 4) {
                str2 = (String) n0.b0(str, new String[]{","}, false, 0, 6, null).get(0);
            } else {
                List listB0 = n0.b0(str, new String[]{","}, false, 0, 6, null);
                String str3 = this.f378225d.a0().f28814y0;
                if (kotlin.jvm.internal.o.b(str3, listB0.get(0))) {
                    str2 = (String) listB0.get(1);
                } else {
                    if (!kotlin.jvm.internal.o.b(str3, listB0.get(1))) {
                        return "";
                    }
                    str2 = (String) listB0.get(0);
                }
            }
            return str2;
        } catch (Exception unused) {
            return "";
        }
    }

    public synchronized void b() {
        m2.j("MicroMsg.ChatToolService", "exitChatTool currentChatToolRoom:" + this.f378226e, null);
        if (x8.K0(this.f378226e)) {
            m2.s("MicroMsg.ChatToolService", "exitChatTool ignore.", null);
            return;
        }
        this.f378226e = "";
        e eVar = new e(this);
        ge.n nVar = this.f378225d;
        if (nVar.o0()) {
            eVar.run();
        } else {
            nVar.e1(eVar);
        }
    }

    public synchronized String c() {
        synchronized (this) {
        }
        return kotlin.jvm.internal.o.b("subpackage", this.f378229h) ? this.f378226e : "";
        return kotlin.jvm.internal.o.b("subpackage", this.f378229h) ? this.f378226e : "";
    }

    public synchronized String d() {
        return this.f378227f;
    }

    public synchronized boolean e(String chatToolMode, int i16, String chatToolRoom) {
        kotlin.jvm.internal.o.g(chatToolMode, "chatToolMode");
        kotlin.jvm.internal.o.g(chatToolRoom, "chatToolRoom");
        m2.j("MicroMsg.ChatToolService", "openChatTool chatToolMode:" + chatToolMode + " chatType:" + i16 + " userName:" + chatToolRoom + " runtime.service:" + this.f378225d.g0(), null);
        this.f378229h = chatToolMode;
        this.f378226e = chatToolRoom;
        this.f378228g = i16;
        String strA = a(chatToolRoom);
        this.f378227f = strA;
        if (x8.K0(strA)) {
            m2.s("MicroMsg.ChatToolService", "openChatTool fail, sendToUserName is null, chatToolRoom:".concat(chatToolRoom), null);
            b();
            return false;
        }
        f fVar = new f(this, i16);
        ge.n nVar = this.f378225d;
        if (nVar.o0()) {
            fVar.run();
        } else {
            nVar.e1(fVar);
        }
        return true;
    }
}
