package com.tencent.mm.ui.chatting.gallery;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class v1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ DoFavoriteEvent f189418d;

    /* renamed from: e */
    public final /* synthetic */ List f189419e;

    /* renamed from: f */
    public final /* synthetic */ ImageGalleryGridUI f189420f;

    public v1(ImageGalleryGridUI imageGalleryGridUI, DoFavoriteEvent doFavoriteEvent, List list) {
        this.f189420f = imageGalleryGridUI;
        this.f189418d = doFavoriteEvent;
        this.f189419e = list;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        DoFavoriteEvent doFavoriteEvent = this.f189418d;
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        int i17 = d4Var.f212559c;
        ImageGalleryGridUI imageGalleryGridUI = this.f189420f;
        if (i17 == 14 && d4Var.f212557a.f410838f.size() == 0) {
            imageGalleryGridUI.R6();
            return;
        }
        int i18 = ImageGalleryGridUI.F;
        imageGalleryGridUI.L6(doFavoriteEvent);
        Iterator it = this.f189419e.iterator();
        while (it.hasNext()) {
            com.tencent.mm.ui.chatting.e.c(com.tencent.mm.ui.chatting.c.Fav, com.tencent.mm.ui.chatting.d.Samll, (com.tencent.mm.storage.i8) it.next(), 0);
        }
    }
}
