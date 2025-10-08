package hh2;

import androidx.recyclerview.widget.c2;
import java.util.ArrayList;
import oh5.f0;
import ph5.n0;
import sf2.j5;

/* loaded from: classes7.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f261655d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f261656e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j5 f261657f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c2 f261658g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f261659h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(z zVar, int i16, j5 j5Var, c2 c2Var, int i17) {
        super(0);
        this.f261655d = zVar;
        this.f261656e = i16;
        this.f261657f = j5Var;
        this.f261658g = c2Var;
        this.f261659h = i17;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f261655d;
        ArrayList arrayList = zVar.f261706p;
        int i16 = this.f261656e;
        if (kotlin.jvm.internal.o.b((j5) n0.Y(arrayList, i16), this.f261657f)) {
            zVar.f261706p.remove(i16);
            this.f261658g.notifyItemRemoved(this.f261659h);
        }
        return f0.f319900a;
    }
}
