package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes2.dex */
public final class oh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h42.a f121890d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f121891e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oh(h42.a aVar, FinderShareFeedRelUI finderShareFeedRelUI) {
        super(0);
        this.f121890d = aVar;
        this.f121891e = finderShareFeedRelUI;
    }

    @Override // di5.a
    public Object invoke() {
        Boolean bool;
        g42.f fVar = (g42.f) this.f121890d;
        int i16 = fVar.f236016d;
        FinderShareFeedRelUI finderShareFeedRelUI = this.f121891e;
        if (i16 == 17) {
            finderShareFeedRelUI.f121138z1.put(Long.valueOf(fVar.f236022j), Boolean.TRUE);
        } else if (i16 == 4) {
            finderShareFeedRelUI.f121138z1.put(Long.valueOf(fVar.f236022j), Boolean.FALSE);
        } else if (i16 == 6 && (bool = (Boolean) finderShareFeedRelUI.f121138z1.remove(Long.valueOf(fVar.f236022j))) != null) {
            com.tencent.mm.plugin.finder.feed.v8 v8Var = finderShareFeedRelUI.B;
            if (v8Var == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            v8Var.getRecyclerView();
            finderShareFeedRelUI.B7(fVar.f236022j, bool.booleanValue());
        }
        return oh5.f0.f319900a;
    }
}
