package bi2;

import androidx.recyclerview.widget.c2;
import java.util.ArrayList;
import oh5.f0;
import ph5.n0;
import sf2.j5;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f16318d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f16319e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j5 f16320f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c2 f16321g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f16322h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(x xVar, int i16, j5 j5Var, c2 c2Var, int i17) {
        super(0);
        this.f16318d = xVar;
        this.f16319e = i16;
        this.f16320f = j5Var;
        this.f16321g = c2Var;
        this.f16322h = i17;
    }

    @Override // di5.a
    public Object invoke() {
        x xVar = this.f16318d;
        ArrayList arrayList = xVar.f16367q;
        int i16 = this.f16319e;
        if (kotlin.jvm.internal.o.b((j5) n0.Y(arrayList, i16), this.f16320f)) {
            xVar.f16367q.remove(i16);
            this.f16321g.notifyItemRemoved(this.f16322h);
        }
        return f0.f319900a;
    }
}
