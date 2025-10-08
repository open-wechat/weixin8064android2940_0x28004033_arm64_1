package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes2.dex */
public final class i9 extends h42.d {

    /* renamed from: g */
    public final /* synthetic */ FinderMediaPreviewUI f121682g;

    public i9(FinderMediaPreviewUI finderMediaPreviewUI) {
        this.f121682g = finderMediaPreviewUI;
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        return event instanceof g42.f;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        g42.f fVar = ev5 instanceof g42.f ? (g42.f) ev5 : null;
        if (fVar == null) {
            return;
        }
        int i16 = FinderMediaPreviewUI.A;
        FinderMediaPreviewUI finderMediaPreviewUI = this.f121682g;
        finderMediaPreviewUI.U6().post(new h9(fVar, finderMediaPreviewUI));
    }
}
