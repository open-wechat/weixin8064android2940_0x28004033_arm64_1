package com.tencent.mm.plugin.sight.decode.model;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.plugin.sight.decode.ui.SightPlayImageView;
import com.tencent.mm.sdk.platformtools.m2;
import gb0.i1;
import hb0.k0;

/* loaded from: classes4.dex */
public class i implements Runnable {

    /* renamed from: d */
    public volatile boolean f152678d = false;

    /* renamed from: e */
    public h f152679e;

    /* renamed from: f */
    public final /* synthetic */ s f152680f;

    public i(s sVar) {
        this.f152680f = sVar;
        m2.j("MicroMsg.SightPlayController", "make sure drawJob alive", null);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f152678d) {
            m2.e("MicroMsg.SightPlayController", "#0x%x-#0x%x match stop draw", Integer.valueOf(this.f152680f.hashCode()), Integer.valueOf(hashCode()));
            return;
        }
        s sVar = this.f152680f;
        Bitmap bitmap = sVar.f152700h;
        oq3.g gVar = (oq3.g) sVar;
        SightPlayImageView sightPlayImageView = (SightPlayImageView) gVar.I.get();
        if (sightPlayImageView == null) {
            m2.e("MicroMsg.SightPlayImageView", "onGetFrameBmp, imageView is null, do clear", null);
            gVar.c();
        } else {
            sightPlayImageView.setImageBitmap(bitmap);
        }
        if (this.f152680f.f152703k == 0) {
            k0 k0Var = (k0) n0.c(k0.class);
            h hVar = this.f152679e;
            ((i1) k0Var).getClass();
            aw0.m2.Fa(hVar, 0L);
            return;
        }
        long jCurrentTimeMillis = r0.f152699g - (System.currentTimeMillis() - this.f152680f.f152703k);
        if (jCurrentTimeMillis > 0) {
            k0 k0Var2 = (k0) n0.c(k0.class);
            h hVar2 = this.f152679e;
            ((i1) k0Var2).getClass();
            aw0.m2.Fa(hVar2, jCurrentTimeMillis);
            return;
        }
        k0 k0Var3 = (k0) n0.c(k0.class);
        h hVar3 = this.f152679e;
        ((i1) k0Var3).getClass();
        aw0.m2.Fa(hVar3, 0L);
    }
}
