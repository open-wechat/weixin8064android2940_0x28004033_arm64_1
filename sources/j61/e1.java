package j61;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.appbrand.page.p5;

/* loaded from: classes8.dex */
public class e1 extends qe1.z {

    /* renamed from: a */
    public final /* synthetic */ p5 f277494a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f277495b;

    /* renamed from: c */
    public final /* synthetic */ int f277496c;

    /* renamed from: d */
    public final /* synthetic */ f1 f277497d;

    public e1(f1 f1Var, p5 p5Var, com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, int i16) {
        this.f277497d = f1Var;
        this.f277494a = p5Var;
        this.f277495b = c0Var;
        this.f277496c = i16;
    }

    @Override // qe1.z
    public void a(Bitmap bitmap, qe1.y yVar) {
        super.a(bitmap, yVar);
        p5 p5Var = this.f277494a;
        if (p5Var.isRunning()) {
            rd1.b bVar = p5Var.H;
            d1 d1Var = new d1(this);
            bVar.getClass();
            bVar.post(new rd1.d(bVar, bitmap, d1Var));
        }
        this.f277495b.a(this.f277496c, this.f277497d.o("ok"));
    }
}
