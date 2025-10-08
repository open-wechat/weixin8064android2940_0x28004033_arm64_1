package com.tencent.mm.ui.chatting.gallery;

import android.content.DialogInterface;
import java.util.Set;

/* loaded from: classes7.dex */
public class u1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Set f189373d;

    /* renamed from: e */
    public final /* synthetic */ ImageGalleryGridUI f189374e;

    public u1(ImageGalleryGridUI imageGalleryGridUI, Set set) {
        this.f189374e = imageGalleryGridUI;
        this.f189373d = set;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryGridUI", "delete message", null);
        Set set = this.f189373d;
        ImageGalleryGridUI imageGalleryGridUI = this.f189374e;
        com.tencent.mm.ui.chatting.e3.a(imageGalleryGridUI, set, imageGalleryGridUI);
        imageGalleryGridUI.R6();
    }
}
