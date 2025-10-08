package com.tencent.mm.ui.chatting.presenter;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.gallery.MediaHistoryGalleryUI;
import java.util.List;

/* loaded from: classes3.dex */
public class s1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ List f190005d;

    /* renamed from: e */
    public final /* synthetic */ t1 f190006e;

    public s1(t1 t1Var, List list) {
        this.f190006e = t1Var;
        this.f190005d = list;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        List list = this.f190005d;
        int size = list.size();
        t1 t1Var = this.f190006e;
        if (size == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryGalleryPresenter", "handleSave size = 0", null);
            MediaHistoryGalleryUI mediaHistoryGalleryUI = (MediaHistoryGalleryUI) t1Var.f190011e.f190015d;
            mediaHistoryGalleryUI.O6();
            mediaHistoryGalleryUI.f188768r = false;
            mediaHistoryGalleryUI.N6(false, "");
            return;
        }
        u1 u1Var = t1Var.f190011e;
        MediaHistoryGalleryUI mediaHistoryGalleryUI2 = (MediaHistoryGalleryUI) u1Var.f190015d;
        mediaHistoryGalleryUI2.f188768r = true;
        mediaHistoryGalleryUI2.N6(true, mediaHistoryGalleryUI2.getString(R.string.g01));
        ot4.d.b(new y0(u1Var, list), "handleSave");
    }
}
