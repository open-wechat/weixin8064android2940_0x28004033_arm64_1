package com.tencent.mm.plugin.sight.decode.model;

import com.tencent.mm.plugin.sight.decode.ui.SightPlayImageView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f152673d;

    public f(h hVar) {
        this.f152673d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        oq3.g gVar = (oq3.g) this.f152673d.f152677f;
        SightPlayImageView sightPlayImageView = (SightPlayImageView) gVar.I.get();
        if (sightPlayImageView != null) {
            sightPlayImageView.setImageBitmap(null);
        } else {
            m2.e("MicroMsg.SightPlayImageView", "onGetFrameBmp, imageView is null, do clear", null);
            gVar.c();
        }
    }
}
