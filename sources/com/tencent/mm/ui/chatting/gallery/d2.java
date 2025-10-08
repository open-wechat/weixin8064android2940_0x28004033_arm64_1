package com.tencent.mm.ui.chatting.gallery;

import android.view.View;
import com.tencent.mm.modelmulti.SourceImgInfo;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class d2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f188857d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SourceImgInfo f188858e;

    public d2(g0 g0Var, SourceImgInfo sourceImgInfo) {
        this.f188857d = g0Var;
        this.f188858e = sourceImgInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/ImageGalleryImgSourceHelper$resolveBottomSheet$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((xx4.e) this.f188857d).n(this.f188858e);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryImgSourceHelper$resolveBottomSheet$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
