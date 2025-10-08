package com.tencent.mm.ui.chatting;

import android.graphics.Bitmap;
import java.util.Locale;

/* loaded from: classes7.dex */
public class v3 implements wt0.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rn0.q0 f190249d;

    public v3(rn0.q0 q0Var) {
        this.f190249d = q0Var;
    }

    @Override // wt0.u
    public void b() {
    }

    @Override // wt0.u
    public void d() {
    }

    @Override // wt0.i0
    public String key() {
        return String.format(Locale.ENGLISH, "CHATTING_ITEM_APPMSG_APPBRAND_COVER[%d %d]", 112, 90);
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        String str = this.f190249d.f347525w;
    }
}
