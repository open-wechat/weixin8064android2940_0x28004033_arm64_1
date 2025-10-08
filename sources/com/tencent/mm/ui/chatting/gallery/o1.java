package com.tencent.mm.ui.chatting.gallery;

import android.content.DialogInterface;
import java.util.List;

/* loaded from: classes7.dex */
public class o1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ List f189208d;

    /* renamed from: e */
    public final /* synthetic */ ImageGalleryGridUI f189209e;

    public o1(ImageGalleryGridUI imageGalleryGridUI, List list) {
        this.f189209e = imageGalleryGridUI;
        this.f189208d = list;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ImageGalleryGridUI imageGalleryGridUI = this.f189209e;
        n0.i(imageGalleryGridUI.getContext(), this.f189208d);
        imageGalleryGridUI.R6();
    }
}
