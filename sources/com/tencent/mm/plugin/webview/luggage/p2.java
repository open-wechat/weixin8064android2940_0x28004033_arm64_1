package com.tencent.mm.plugin.webview.luggage;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.ipcinvoker.type.IPCString;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class p2 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f172563d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f172564e;

    public p2(q2 q2Var, ImageView imageView, ImageView imageView2) {
        this.f172563d = imageView;
        this.f172564e = imageView2;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        String str = ((IPCString) obj).f64406d;
        HashMap map = com.tencent.mm.plugin.webview.ui.tools.z0.f177500a;
        final Bitmap bitmapO0 = com.tencent.mm.sdk.platformtools.x.o0(vk4.z.f384099a.a(str), true, r5.getWidth() * 0.1f);
        rd5.u0 u0Var = rd5.t0.f344539d;
        final ImageView imageView = this.f172563d;
        final ImageView imageView2 = this.f172564e;
        ((rd5.t0) u0Var).B(new Runnable() { // from class: com.tencent.mm.plugin.webview.luggage.p2$$a
            @Override // java.lang.Runnable
            public final void run() {
                imageView.setVisibility(8);
                ImageView imageView3 = imageView2;
                imageView3.setImageBitmap(bitmapO0);
                imageView3.setScaleType(ImageView.ScaleType.FIT_XY);
            }
        });
    }
}
