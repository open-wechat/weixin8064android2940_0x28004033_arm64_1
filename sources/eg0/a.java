package eg0;

import com.tencent.mm.sdk.platformtools.m2;
import gl.d9;
import kotlin.jvm.internal.o;
import tr.e;
import wf0.c;
import wf0.f;

/* loaded from: classes6.dex */
public final class a implements pf0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f221185a;

    public a(e eVar) {
        this.f221185a = eVar;
    }

    @Override // pf0.a
    public void a(of0.b bVar) {
        e eVar;
        if (bVar == null || (eVar = this.f221185a) == null) {
            return;
        }
        String strC = ((yf0.e) bVar).c();
        o.f(strC, "getUid(...)");
        eVar.start(strC);
    }

    @Override // pf0.a
    public void b(of0.b bVar, long j16, boolean z16, float f16) {
        e eVar = this.f221185a;
        if (bVar == null) {
            m2.e("MicroMsg.LiveHomeReddotPredict", "item null", null);
            if (eVar != null) {
                eVar.a("", 2, 0.0f);
                return;
            }
            return;
        }
        if (eVar != null) {
            String strC = ((yf0.e) bVar).c();
            o.f(strC, "getUid(...)");
            eVar.a(strC, z16 ? 1 : 0, f16);
        }
        if (c.f391537c == null) {
            c.b();
        }
        f fVar = c.f391537c;
        String strC2 = ((yf0.e) bVar).c();
        String ret = String.valueOf(z16 ? 1 : 0);
        fVar.getClass();
        o.g(ret, "ret");
        if (strC2 == null) {
            return;
        }
        d9 d9Var = new d9();
        d9Var.field_score = f16;
        d9Var.field_uid = strC2;
        d9Var.field_biz = "LiveHomeRedDot";
        d9Var.field_ret = ret;
        d9Var.field_save_time = System.currentTimeMillis();
        fVar.insert(d9Var);
    }
}
