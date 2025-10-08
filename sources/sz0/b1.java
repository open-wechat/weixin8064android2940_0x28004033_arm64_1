package sz0;

import java.util.ArrayList;

/* loaded from: classes13.dex */
public class b1 implements tw4.d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f359710a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f1 f359711b;

    public b1(f1 f1Var, ArrayList arrayList) {
        this.f359711b = f1Var;
        this.f359710a = arrayList;
    }

    @Override // tw4.d1
    public void a(int i16, int i17) {
        if (i17 != -1) {
            this.f359711b.a(((rz0.r0) this.f359710a.get(i17)).field_googlegmail);
        }
    }
}
