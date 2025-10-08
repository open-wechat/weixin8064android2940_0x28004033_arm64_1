package ux;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f376682d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f376683e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f376684f;

    public z(Bitmap bitmap, String str, ImageView imageView) {
        this.f376682d = bitmap;
        this.f376683e = str;
        this.f376684f = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f376683e;
        Bitmap bitmap = this.f376682d;
        if (bitmap == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "loadGiftMsgBubbleCover, final bitmap is null, url:" + str, null);
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "loadGiftMsgBubbleCover, set bitmap, url:" + str, null);
        this.f376684f.setImageBitmap(bitmap);
    }
}
