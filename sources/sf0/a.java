package sf0;

import gl.d9;
import wf0.c;
import wf0.f;
import yf0.e;

/* loaded from: classes6.dex */
public class a implements pf0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pf0.a f355209a;

    public a(pf0.a aVar) {
        this.f355209a = aVar;
    }

    @Override // pf0.a
    public void a(of0.b bVar) {
        pf0.a aVar = this.f355209a;
        if (aVar != null) {
            aVar.a(bVar);
        }
    }

    @Override // pf0.a
    public void b(of0.b bVar, long j16, boolean z16, float f16) {
        pf0.a aVar = this.f355209a;
        if (aVar != null) {
            aVar.b(bVar, j16, z16, f16);
        }
        if (c.f391537c == null) {
            c.b();
        }
        f fVar = c.f391537c;
        String str = z16 ? "1" : "0";
        fVar.getClass();
        String strC = bVar != null ? ((e) bVar).c() : null;
        if (strC == null) {
            return;
        }
        d9 d9Var = new d9();
        d9Var.field_uid = strC;
        d9Var.field_biz = "MomentVideo";
        d9Var.field_ret = str;
        d9Var.field_save_time = System.currentTimeMillis();
        fVar.insert(d9Var);
    }
}
