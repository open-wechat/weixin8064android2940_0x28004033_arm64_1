package com.tencent.mm.xcompat.recyclerview.widget;

/* loaded from: classes14.dex */
public class c2 extends k1 {

    /* renamed from: a */
    public boolean f201109a = false;

    /* renamed from: b */
    public final /* synthetic */ d2 f201110b;

    public c2(d2 d2Var) {
        this.f201110b = d2Var;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.k1
    public void a(RecyclerView recyclerView, int i16) {
        if (i16 == 0 && this.f201109a) {
            this.f201109a = false;
            this.f201110b.c();
        }
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.k1
    public void b(RecyclerView recyclerView, int i16, int i17) {
        if (i16 == 0 && i17 == 0) {
            return;
        }
        this.f201109a = true;
    }
}
