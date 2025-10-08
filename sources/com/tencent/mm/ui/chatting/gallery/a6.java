package com.tencent.mm.ui.chatting.gallery;

import android.view.MenuItem;
import com.tencent.mm.autogen.mmdata.rpt.SpamMediaToEmojiOPStruct;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class a6 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f188790d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f188791e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f188792f;

    public a6(ImageGalleryUI imageGalleryUI, com.tencent.mm.storage.i8 i8Var, int i16) {
        this.f188792f = imageGalleryUI;
        this.f188790d = i8Var;
        this.f188791e = i16;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        ImageGalleryUI imageGalleryUI = this.f188792f;
        if (imageGalleryUI.isDestroyed() || imageGalleryUI.isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "[bottomsheet][download_and_save] receive onMMMenuItemSelected but activity is invalid", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "[bottomsheet][download_and_save] menuItem id:%d", Integer.valueOf(menuItem.getItemId()));
        if (menuItem.getItemId() != 1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(imageGalleryUI.f188641h.w());
        j50.v vVar = (j50.v) bv4.n0.c(j50.v.class);
        com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) arrayList.get(0);
        ((i50.a) vVar).getClass();
        com.tencent.mm.modelstat.h hVar = com.tencent.mm.modelstat.h.f67379f;
        if (hVar.b()) {
            hVar.c(i8Var, com.tencent.mm.modelstat.g.imageSaveToLocal, 0);
        }
        n0.i(imageGalleryUI.getContext(), arrayList);
        com.tencent.mm.storage.i8 i8Var2 = this.f188790d;
        if (nt0.s9.L(i8Var2)) {
            SpamMediaToEmojiOPStruct spamMediaToEmojiOPStruct = new SpamMediaToEmojiOPStruct();
            spamMediaToEmojiOPStruct.f57932d = i8Var2.P0();
            spamMediaToEmojiOPStruct.f57933e = i8Var2.getType();
            spamMediaToEmojiOPStruct.f57934f = nt0.s9.l(i8Var2);
            spamMediaToEmojiOPStruct.f57935g = 7L;
            spamMediaToEmojiOPStruct.k();
        }
        imageGalleryUI.c7(7);
        imageGalleryUI.a7(7);
        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ra(this.f188792f, this.f188790d, this.f188791e, 1, false);
    }
}
