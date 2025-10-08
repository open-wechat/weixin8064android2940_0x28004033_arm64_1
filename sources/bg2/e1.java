package bg2;

import androidx.recyclerview.widget.c2;
import java.util.ArrayList;
import sf2.j5;

/* loaded from: classes2.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f15505d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j5 f15506e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c2 f15507f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f15508g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(ArrayList arrayList, j5 j5Var, c2 c2Var, int i16) {
        super(0);
        this.f15505d = arrayList;
        this.f15506e = j5Var;
        this.f15507f = c2Var;
        this.f15508g = i16;
    }

    @Override // di5.a
    public Object invoke() {
        this.f15505d.remove(this.f15506e);
        this.f15507f.notifyItemRemoved(this.f15508g);
        return oh5.f0.f319900a;
    }
}
