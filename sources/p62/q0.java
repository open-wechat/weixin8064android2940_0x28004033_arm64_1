package p62;

import java.util.LinkedList;
import wq4.bg1;

/* loaded from: classes3.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f325062d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f325063e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p1 f325064f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ bg1 f325065g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f325066h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(int i16, int i17, p1 p1Var, bg1 bg1Var, di5.l lVar) {
        super(0);
        this.f325062d = i16;
        this.f325063e = i17;
        this.f325064f = p1Var;
        this.f325065g = bg1Var;
        this.f325066h = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f325062d == 0 && this.f325063e == 0) {
            qb2.p pVarN3 = ((zd2.v0) this.f325064f.f325032e.a(zd2.v0.class)).N3();
            bg1 bg1Var = this.f325065g;
            pVarN3.m(bg1Var);
            LinkedList list = bg1Var.getList(1);
            this.f325066h.invoke(Integer.valueOf(list != null ? list.size() : 0));
        }
        return oh5.f0.f319900a;
    }
}
