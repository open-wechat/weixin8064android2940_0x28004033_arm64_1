package com.tencent.mm.ui.chatting.gallery;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class s5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189322d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f189323e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189324f;

    public s5(ImageGalleryUI imageGalleryUI, com.tencent.mm.storage.i8 i8Var, int i16) {
        this.f189324f = imageGalleryUI;
        this.f189322d = i8Var;
        this.f189323e = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$54", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v40.w wVar = (v40.w) bv4.n0.c(v40.w.class);
        v40.a[] aVarArr = v40.a.f378199d;
        com.tencent.mm.storage.i8 i8Var = this.f189322d;
        int iFa = ((u40.u) wVar).fa(i8Var, 2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "footer menuView clicked: talker:%s, msgId:%d, deviceFileStatus: %d", i8Var.V0(), Long.valueOf(i8Var.getMsgId()), Integer.valueOf(iFa));
        ImageGalleryUI imageGalleryUI = this.f189324f;
        if (iFa == 3) {
            ImageGalleryUI.R6(imageGalleryUI);
            imageGalleryUI.f188638g2.t();
            ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ia(imageGalleryUI, i8Var, 1, 1);
        } else {
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(imageGalleryUI);
            b4Var.f198353c = imageGalleryUI.getText(R.string.o27);
            b4Var.c();
            ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ia(imageGalleryUI, i8Var, 1, 1);
        }
        v40.v vVar = (v40.v) bv4.n0.c(v40.v.class);
        ImageGalleryUI imageGalleryUI2 = this.f189324f;
        ((u40.s) vVar).vb(imageGalleryUI2, this.f189322d, imageGalleryUI2.R3, this.f189323e, 1);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$54", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
