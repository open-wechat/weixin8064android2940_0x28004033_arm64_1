package com.tencent.mm.ui.chatting.presenter;

import com.tencent.mm.R;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.gallery.MediaHistoryGalleryUI;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class t1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f190010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f190011e;

    public t1(u1 u1Var, List list) {
        this.f190011e = u1Var;
        this.f190010d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        u1 u1Var = this.f190011e;
        u1Var.getClass();
        ArrayList arrayList = new ArrayList();
        List<i8> list = this.f190010d;
        for (i8 i8Var : list) {
            if (!com.tencent.mm.ui.chatting.gallery.n0.N(i8Var) && !com.tencent.mm.ui.chatting.gallery.n0.G(i8Var)) {
                if (!(i8Var == null ? false : i8Var.P2())) {
                    arrayList.add(i8Var);
                }
            }
        }
        if (arrayList.size() != list.size()) {
            tw4.e1.n(u1Var.f190017f, R.string.fjf, R.string.f46545yv, new s1(this, arrayList), null);
            return;
        }
        MediaHistoryGalleryUI mediaHistoryGalleryUI = (MediaHistoryGalleryUI) u1Var.f190015d;
        mediaHistoryGalleryUI.f188768r = true;
        mediaHistoryGalleryUI.N6(true, mediaHistoryGalleryUI.getString(R.string.f48146g01));
        ot4.d.b(new y0(u1Var, arrayList), "handleSave");
    }
}
