package com.tencent.mm.ui.contact;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class b3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ContactSayHiImagePreviewUI f193682d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(ContactSayHiImagePreviewUI contactSayHiImagePreviewUI) {
        super(0);
        this.f193682d = contactSayHiImagePreviewUI;
    }

    @Override // di5.a
    public Object invoke() {
        ContactSayHiImagePreviewUI contactSayHiImagePreviewUI = this.f193682d;
        View viewFindViewById = contactSayHiImagePreviewUI.findViewById(R.id.b0c);
        viewFindViewById.setOnClickListener(new a3(contactSayHiImagePreviewUI));
        return viewFindViewById;
    }
}
