package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class n9 extends h42.d {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o9 f102698g;

    public n9(o9 o9Var) {
        this.f102698g = o9Var;
    }

    @Override // h42.d
    public boolean l0() {
        return false;
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        int i16;
        int i17;
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        return ((event instanceof h42.s) && ((i17 = ((h42.s) event).f258965d) == 0 || i17 == 5 || i17 == 4 || i17 == 7 || i17 == 10)) || ((event instanceof g42.f) && ((i16 = ((g42.f) event).f236016d) == 2 || i16 == 3));
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        h42.s sVar;
        int i16;
        kotlin.jvm.internal.o.g(ev5, "ev");
        o9 o9Var = this.f102698g;
        o9Var.getClass();
        if ((ev5 instanceof h42.s) && ((i16 = (sVar = (h42.s) ev5).f258965d) == 0 || i16 == 5 || i16 == 4 || i16 == 7 || i16 == 10)) {
            if (o9Var.f102772c != sVar.f258972k) {
                o9Var.f102775f = false;
                o9Var.a(sVar);
                o9Var.f102772c = sVar.f258972k;
                o9Var.f102773d = sVar.f258973l;
                o9Var.f102774e = sVar.f258975n;
                return;
            }
            return;
        }
        if (ev5 instanceof g42.f) {
            g42.f fVar = (g42.f) ev5;
            int i17 = fVar.f236016d;
            if (i17 == 2) {
                o9Var.d(fVar.f236022j);
                return;
            }
            if (i17 == 3) {
                int i18 = fVar.f236020h;
                int i19 = o9Var.f102777h;
                if (i18 == i19) {
                    o9Var.c(fVar.f236022j);
                } else {
                    if (o9Var.f102771b || i18 <= i19) {
                        return;
                    }
                    o9Var.c(fVar.f236022j);
                }
            }
        }
    }
}
