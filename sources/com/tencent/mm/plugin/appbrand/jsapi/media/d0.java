package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.app.Activity;
import android.content.Intent;

/* loaded from: classes8.dex */
public final class d0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ r0 f76916a;

    public d0(r0 r0Var) {
        this.f76916a = r0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        e65.b bVarC = e65.u.c();
        r0 r0Var = this.f76916a;
        int i16 = r0Var.f77178d;
        i7[] i7VarArr = i7.f77030e;
        int i17 = 2;
        if (i16 != 2) {
            i17 = 1;
            if (i16 != 1) {
                i17 = 3;
            }
        }
        boolean z16 = r0Var.f77179e;
        int i18 = z16 ? 8 : 7;
        Intent intent = new Intent();
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = r0Var.f77175a;
        intent.setClassName(lVar.getF139119d(), "com.tencent.mm.plugin.gallery.ui.GalleryEntryUI");
        intent.putExtra("gallery_report_tag", 16);
        intent.putExtra("key_send_raw_image", z16);
        intent.putExtra("max_select_count", r0Var.f77181g);
        intent.putExtra("query_source_type", i18);
        intent.putExtra("query_media_type", i17);
        intent.putExtra("show_header_view", false);
        intent.putExtra("album_video_max_duration", 86400);
        intent.putExtra("album_business_tag", "album_business_bubble_media_by_jsapi_choosevideo");
        Activity activityA = mt4.a.a(lVar.getF139119d());
        if (activityA != null) {
            ue.h.a(activityA).j(intent, new c0(bVarC));
            return v.f77244a;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.ChooseMediaWorkFlow", "step:goAlbumUI context !is activity", null);
        w wVar = new w("fail:internal error invalid android context");
        bVarC.c(wVar);
        return wVar;
    }
}
