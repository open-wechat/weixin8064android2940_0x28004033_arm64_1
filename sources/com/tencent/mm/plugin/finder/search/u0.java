package com.tencent.mm.plugin.finder.search;

/* loaded from: classes2.dex */
public final class u0 extends h42.d {

    /* renamed from: g */
    public final /* synthetic */ FinderFeedSearchUI f118453g;

    public u0(FinderFeedSearchUI finderFeedSearchUI) {
        this.f118453g = finderFeedSearchUI;
    }

    @Override // h42.d
    public void n0(h42.a event) {
        int i16;
        int i17;
        kotlin.jvm.internal.o.g(event, "event");
        if (!(event instanceof h42.s)) {
            return;
        }
        h42.s sVar = (h42.s) event;
        int i18 = sVar.f258965d;
        if ((i18 != 5 && i18 != 0 && i18 != 1) || (i16 = sVar.f258967f) > (i17 = sVar.f258969h)) {
            return;
        }
        while (true) {
            FinderFeedSearchUI finderFeedSearchUI = this.f118453g;
            if (i16 < finderFeedSearchUI.f118119z.size() && i16 >= 0) {
                finderFeedSearchUI.U6(((sf2.j5) finderFeedSearchUI.f118119z.get(i16)).getItemId(), i16, 2);
            }
            if (i16 == i17) {
                return;
            } else {
                i16++;
            }
        }
    }
}
