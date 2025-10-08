package com.tencent.mm.plugin.subapp.ui.gallery;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.MMGestureGallery;

/* loaded from: classes3.dex */
public class g implements ym3.e {

    /* renamed from: a */
    public final /* synthetic */ j f162481a;

    public g(j jVar) {
        this.f162481a = jVar;
    }

    @Override // ym3.e
    public void a(DialogInterface dialogInterface) {
        h hVar = this.f162481a.f162488g;
        if (hVar != null) {
            ((GestureGalleryUI) hVar).n7();
        }
    }

    @Override // ym3.e
    public void b(DialogInterface dialogInterface) {
        h hVar = this.f162481a.f162488g;
        if (hVar != null) {
            ((GestureGalleryUI) hVar).n7();
        }
    }

    @Override // ym3.e
    public void c(long j16) {
        h hVar = this.f162481a.f162488g;
        if (hVar != null) {
            GestureGalleryUI gestureGalleryUI = (GestureGalleryUI) hVar;
            gestureGalleryUI.f162336y1 = true;
            MMGestureGallery mMGestureGallery = gestureGalleryUI.f162287f;
            if (mMGestureGallery != null) {
                mMGestureGallery.f196841o = true;
            }
        }
    }

    @Override // ym3.e
    public void d(DialogInterface dialogInterface) {
        m2.j("MicroMsg.GestureGalleryTransLogic", "dealWithImageOcr onDialogShow", null);
        j jVar = this.f162481a;
        h hVar = jVar.f162488g;
        if (hVar != null) {
            ((GestureGalleryUI) hVar).U.setVisibility(4);
        }
        jVar.f162489h.setVisibility(8);
        jVar.f162490i.setVisibility(8);
        jVar.f162491j.setVisibility(8);
        jVar.g();
    }

    @Override // ym3.e
    public void onError(int i16, int i17) {
        j jVar = this.f162481a;
        h hVar = jVar.f162488g;
        if (hVar != null) {
            ((GestureGalleryUI) hVar).n7();
        }
        jVar.f162489h.setVisibility(8);
        jVar.f162490i.setVisibility(8);
        jVar.f162491j.setVisibility(8);
        jVar.g();
    }
}
