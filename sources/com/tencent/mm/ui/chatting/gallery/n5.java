package com.tencent.mm.ui.chatting.gallery;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.NotifyDealQBarStrResultEvent;
import dl.kl;

/* loaded from: classes3.dex */
public class n5 implements zx4.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189193a;

    public n5(ImageGalleryUI imageGalleryUI) {
        this.f189193a = imageGalleryUI;
    }

    @Override // zx4.v
    public void a(NotifyDealQBarStrResultEvent notifyDealQBarStrResultEvent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "handleCode callback notifyEvent: %d", Integer.valueOf(notifyDealQBarStrResultEvent.f51885g.f213423c));
        int i16 = ImageGalleryUI.f188615m4;
        ImageGalleryUI imageGalleryUI = this.f189193a;
        imageGalleryUI.getClass();
        kl klVar = notifyDealQBarStrResultEvent.f51885g;
        if (klVar.f213422b != imageGalleryUI || !klVar.f213421a.equals(imageGalleryUI.f188652k2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "handleCode callback not the same", null);
            return;
        }
        int i17 = klVar.f213423c;
        zx4.h hVar = imageGalleryUI.U2;
        if (i17 == 0 || i17 == 1 || i17 == 2) {
            hVar.a(2);
            if (imageGalleryUI.f188655l1 == null) {
                imageGalleryUI.f188655l1 = imageGalleryUI.findViewById(R.id.f43001ma3);
            }
            imageGalleryUI.W8(imageGalleryUI.f188655l1, 8);
            imageGalleryUI.f188652k2 = null;
            return;
        }
        if (i17 != 3) {
            return;
        }
        Bundle bundle = klVar.f213424d;
        hVar.a(bundle != null ? bundle.getBoolean("key_scan_qr_code_result", true) : true ? 1 : 2);
        imageGalleryUI.f188652k2 = null;
        imageGalleryUI.finishAfterNewActivityStarted();
    }
}
