package n5;

import androidx.transition.Transition;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class a0 implements b1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f308741d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f308742e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f308743f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f308744g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f308745h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ArrayList f308746i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c0 f308747m;

    public a0(c0 c0Var, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
        this.f308747m = c0Var;
        this.f308741d = obj;
        this.f308742e = arrayList;
        this.f308743f = obj2;
        this.f308744g = arrayList2;
        this.f308745h = obj3;
        this.f308746i = arrayList3;
    }

    @Override // n5.b1
    public void a(Transition transition) {
    }

    @Override // n5.b1
    public void b(Transition transition) {
        c0 c0Var = this.f308747m;
        Object obj = this.f308741d;
        if (obj != null) {
            c0Var.o(obj, this.f308742e, null);
        }
        Object obj2 = this.f308743f;
        if (obj2 != null) {
            c0Var.o(obj2, this.f308744g, null);
        }
        Object obj3 = this.f308745h;
        if (obj3 != null) {
            c0Var.o(obj3, this.f308746i, null);
        }
    }

    @Override // n5.b1
    public void c(Transition transition) {
    }

    @Override // n5.b1
    public void d(Transition transition) {
    }
}
