package ba;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class g {

    /* renamed from: a */
    public float f13692a;

    /* renamed from: b */
    public float f13693b;

    /* renamed from: c */
    public float f13694c;

    /* renamed from: d */
    public float f13695d;

    /* renamed from: e */
    public final List f13696e;

    public g() {
        ArrayList arrayList = new ArrayList();
        this.f13696e = arrayList;
        this.f13692a = 0.0f;
        this.f13693b = 0.0f;
        this.f13694c = 0.0f;
        this.f13695d = 0.0f;
        arrayList.clear();
    }

    public void a(float f16, float f17, float f18, float f19, float f26, float f27) {
        d dVar = new d(f16, f17, f18, f19);
        dVar.f13687f = f26;
        dVar.f13688g = f27;
        ((ArrayList) this.f13696e).add(dVar);
        double d16 = f26 + f27;
        this.f13694c = ((f16 + f18) * 0.5f) + (((f18 - f16) / 2.0f) * ((float) Math.cos(Math.toRadians(d16))));
        this.f13695d = ((f17 + f19) * 0.5f) + (((f19 - f17) / 2.0f) * ((float) Math.sin(Math.toRadians(d16))));
    }

    public void b(float f16, float f17) {
        e eVar = new e();
        eVar.f13689b = f16;
        eVar.f13690c = f17;
        ((ArrayList) this.f13696e).add(eVar);
        this.f13694c = f16;
        this.f13695d = f17;
    }
}
