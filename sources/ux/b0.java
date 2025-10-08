package ux;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes7.dex */
public final class b0 implements t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f376514a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f376515b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f376516c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f376517d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f376518e;

    public b0(int i16, int i17, boolean z16, o0 o0Var, ImageView imageView) {
        this.f376514a = i16;
        this.f376515b = i17;
        this.f376516c = z16;
        this.f376517d = o0Var;
        this.f376518e = imageView;
    }

    public void a(Bitmap bitmap, String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (bitmap == null || bitmap.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "loadGiftMsgBubbleCover, bitmap is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "loadGiftMsgBubbleCover, create bubble, url:" + url + ", viewHeight:" + this.f376514a + ", viewWitdh:" + this.f376515b + ", isSender:" + this.f376516c, null);
        ((rd5.t0) rd5.t0.f344539d).h(new a0(this.f376517d, bitmap, this.f376515b, this.f376514a, this.f376516c, url, this.f376518e), "MicroMsg.EcsGiftMsgService");
    }
}
