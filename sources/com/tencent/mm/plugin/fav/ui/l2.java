package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes13.dex */
public class l2 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ FavFilterUI f95561a;

    public l2(FavFilterUI favFilterUI) {
        this.f95561a = favFilterUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        this.f95561a.f94792p.notifyDataSetChanged();
    }
}
