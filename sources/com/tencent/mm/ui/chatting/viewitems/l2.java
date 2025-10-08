package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import java.util.Locale;

/* loaded from: classes7.dex */
public class l2 implements wt0.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f191695d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f191696e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nx4.c f191697f;

    public l2(h2 h2Var, a2 a2Var, boolean z16, nx4.c cVar) {
        this.f191695d = a2Var;
        this.f191696e = z16;
        this.f191697f = cVar;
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
        a2 a2Var = this.f191695d;
        if (bitmap == null || bitmap.isRecycled()) {
            a2Var.E.setVisibility(4);
            a2Var.G.setVisibility(0);
            a2Var.n(a2Var.F);
            return;
        }
        a2Var.E.setImageBitmap(bitmap);
        a2Var.E.setVisibility(0);
        a2Var.G.setVisibility(4);
        if (!this.f191696e) {
            a2Var.n(a2Var.F);
        } else {
            a2Var.F.setImageDrawable(is4.a.i(this.f191697f.g(), R.raw.shortvideo_play_btn));
            a2Var.F.setVisibility(0);
        }
    }
}
