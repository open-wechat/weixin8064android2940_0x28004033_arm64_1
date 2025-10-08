package com.tencent.mm.ui.contact;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ContactSayHiImagePreviewUI f193729d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(ContactSayHiImagePreviewUI contactSayHiImagePreviewUI) {
        super(0);
        this.f193729d = contactSayHiImagePreviewUI;
    }

    @Override // di5.a
    public Object invoke() {
        ContactSayHiImagePreviewUI contactSayHiImagePreviewUI = this.f193729d;
        View viewFindViewById = contactSayHiImagePreviewUI.findViewById(R.id.shs);
        viewFindViewById.setOnClickListener(new c3(contactSayHiImagePreviewUI));
        return viewFindViewById;
    }
}
