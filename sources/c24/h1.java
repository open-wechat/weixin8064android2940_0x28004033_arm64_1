package c24;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f19159d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j1 f19160e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f19161f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f19162g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f19163h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ z14.f f19164i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(boolean z16, j1 j1Var, int i16, int i17, ArrayList arrayList, z14.f fVar) {
        super(0);
        this.f19159d = z16;
        this.f19160e = j1Var;
        this.f19161f = i16;
        this.f19162g = i17;
        this.f19163h = arrayList;
        this.f19164i = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f19159d) {
            j1 j1Var = this.f19160e;
            String str = j1Var.f19174h;
            StringBuilder sb6 = new StringBuilder("commentChanged, will update row:");
            int i16 = this.f19161f;
            sb6.append(i16);
            sb6.append(" col:");
            int i17 = this.f19162g;
            sb6.append(i17);
            m2.j(str, sb6.toString(), null);
            ArrayList arrayList = this.f19163h;
            arrayList.set(i17, this.f19164i);
            h hVar = j1Var.f19172f;
            ((j24.a1) hVar).h(i16, arrayList);
            ((j24.a1) hVar).e(i16, i17, 1);
            ((j24.a1) hVar).d();
        }
        return oh5.f0.f319900a;
    }
}
