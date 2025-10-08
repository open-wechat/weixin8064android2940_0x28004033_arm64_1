package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import java.util.Locale;

/* loaded from: classes7.dex */
public class ch implements wt0.u {

    /* renamed from: d */
    public final /* synthetic */ kh f190721d;

    public ch(eh ehVar, kh khVar) {
        this.f190721d = khVar;
    }

    @Override // wt0.u
    public void b() {
    }

    @Override // wt0.u
    public void d() {
    }

    @Override // wt0.i0
    public String key() {
        return String.format(Locale.ENGLISH, "CHATTING_ITEM_APPMSG_APPBRAND_COVER[%d %d]", 240, 192);
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        kh khVar = this.f190721d;
        if (bitmap == null || bitmap.isRecycled()) {
            khVar.f191665p.setVisibility(4);
            khVar.f191666q.setVisibility(0);
        } else {
            khVar.f191665p.setImageBitmap(bitmap);
            khVar.f191665p.setVisibility(0);
            khVar.f191666q.setVisibility(4);
        }
    }
}
