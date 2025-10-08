package k72;

import java.util.LinkedList;
import wq4.f12;

/* loaded from: classes3.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qb2.p f286790d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f12 f286791e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f286792f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(qb2.p pVar, f12 f12Var, di5.l lVar) {
        super(0);
        this.f286790d = pVar;
        this.f286791e = f12Var;
        this.f286792f = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        qb2.p pVar = this.f286790d;
        String str = pVar.f334757h;
        f12 f12Var = this.f286791e;
        pVar.n(str, f12Var);
        LinkedList list = f12Var.getList(1);
        this.f286792f.invoke(Integer.valueOf(list != null ? list.size() : 0));
        return oh5.f0.f319900a;
    }
}
