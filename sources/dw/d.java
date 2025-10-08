package dw;

import android.content.ContentValues;
import gl.u1;
import java.util.HashMap;
import java.util.Map;
import lt4.d0;

/* loaded from: classes7.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f216547a;

    /* renamed from: b, reason: collision with root package name */
    public final ContentValues f216548b = new ContentValues(8);

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f216549c;

    public d(a aVar, String str, b bVar) {
        this.f216549c = aVar;
        this.f216547a = str;
    }

    public boolean a() {
        u1 u1Var = new u1();
        u1Var.convertFrom(this.f216548b, true);
        u1Var.setUserName(this.f216547a);
        String str = this.f216547a;
        lt4.a aVar = u1.f252767q;
        d0 d0VarH = u1.f252766p.h(aVar);
        d0VarH.f300465d = aVar.j(str);
        d0VarH.f300464c = "MicroMsg.SDK.BaseChatBotConfig";
        d0VarH.c(1, 0);
        if (!(!d0VarH.a().h(this.f216549c.f216536d) ? super/*ht4.l0*/.insert(u1Var) : super/*ht4.l0*/.update(u1Var, new String[0]))) {
            return false;
        }
        for (Map.Entry<String, Object> entry : this.f216548b.valueSet()) {
            c cVar = (c) ((HashMap) a.f216535q).get(entry.getKey());
            if (cVar == null) {
                throw new NullPointerException("cannot find corresponding CachedValue of db column '" + entry.getKey() + '\"');
            }
            String str2 = this.f216547a;
            Object value = entry.getValue();
            synchronized (cVar) {
                ((HashMap) cVar.f216545b).put(str2, value);
            }
        }
        return true;
    }
}
