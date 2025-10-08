package c24;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f19259d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f19260e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f19261f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f19262g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f19263h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ z14.f f19264i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(boolean z16, b0 b0Var, int i16, int i17, ArrayList arrayList, z14.f fVar) {
        super(0);
        this.f19259d = z16;
        this.f19260e = b0Var;
        this.f19261f = i16;
        this.f19262g = i17;
        this.f19263h = arrayList;
        this.f19264i = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f19259d) {
            b0 b0Var = this.f19260e;
            String str = b0Var.f19111h;
            StringBuilder sb6 = new StringBuilder("commentChanged, will update row:");
            int i16 = this.f19261f;
            sb6.append(i16);
            sb6.append(" col:");
            int i17 = this.f19262g;
            sb6.append(i17);
            m2.j(str, sb6.toString(), null);
            ArrayList arrayList = this.f19263h;
            arrayList.set(i17, this.f19264i);
            h hVar = b0Var.f19108e;
            ((j24.a1) hVar).h(i16, arrayList);
            ((j24.a1) hVar).e(i16, i17, 1);
            ((j24.a1) hVar).d();
        }
        return oh5.f0.f319900a;
    }
}
