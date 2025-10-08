package fk2;

import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public final class l3 extends h42.d {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m3 f230458g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ al2 f230459h;

    public l3(m3 m3Var, al2 al2Var) {
        this.f230458g = m3Var;
        this.f230459h = al2Var;
    }

    @Override // h42.d
    public boolean l0() {
        return false;
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        int i16;
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        return (event instanceof h42.s) && ((i16 = ((h42.s) event).f258965d) == 0 || i16 == 5 || i16 == 4);
    }

    @Override // h42.d
    public void n0(h42.a ev5) throws JSONException {
        kotlin.jvm.internal.o.g(ev5, "ev");
        if (ev5 instanceof h42.s) {
            m3 m3Var = this.f230458g;
            h42.s sVar = (h42.s) ev5;
            if (m3Var.f230474a != sVar.f258972k) {
                p5 p5Var = p5.f230556a;
                lf0.g gVar = new lf0.g();
                al2 al2Var = this.f230459h;
                p5Var.d(al2Var, "forward", false, gVar);
                p5Var.d(al2Var, "tridot", false, new lf0.g());
                m3Var.f230474a = sVar.f258972k;
            }
        }
    }
}
