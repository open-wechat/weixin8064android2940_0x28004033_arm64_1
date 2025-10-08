package dw;

import com.tencent.mm.sdk.platformtools.m2;
import gl.u1;
import java.util.HashMap;
import java.util.Map;
import lt4.d0;
import lt4.i0;

/* loaded from: classes7.dex */
public class c {

    /* renamed from: a */
    public final lt4.a f216544a;

    /* renamed from: b */
    public final Map f216545b = new HashMap(4);

    /* renamed from: c */
    public final /* synthetic */ a f216546c;

    public c(a aVar, lt4.a aVar2, b bVar) {
        this.f216546c = aVar;
        this.f216544a = aVar2;
        ((HashMap) a.f216535q).put(aVar2.f300442a, this);
    }

    public synchronized Object a(String str) {
        boolean z16;
        Object obj;
        if (((HashMap) this.f216545b).containsKey(str)) {
            z16 = true;
        } else {
            b(str);
            z16 = false;
        }
        obj = ((HashMap) this.f216545b).get(str);
        if (z16) {
            m2.j("MicroMsg.ChatBotConfigStorage", "[+] get '%s' from db cache, username: %s, value: %s", this.f216544a.f300442a, str, obj);
        }
        return obj;
    }

    public void b(String str) {
        i0 i0Var = u1.f252766p;
        lt4.a aVar = this.f216544a;
        d0 d0VarH = i0Var.h(aVar);
        d0VarH.f300465d = u1.f252767q.j(str);
        u1 u1Var = (u1) d0VarH.a().o(this.f216546c.f216536d, u1.class);
        if (u1Var == null) {
            m2.e("MicroMsg.ChatBotConfigStorage", "[-] fail to load '%s' from db.", null);
            return;
        }
        Object obj = u1Var.y0().get(aVar.f300442a);
        m2.j("MicroMsg.ChatBotConfigStorage", "[+] get '%s' from db, username: %s, value: %s", aVar.f300442a, str, obj);
        ((HashMap) this.f216545b).put(str, obj);
    }
}
