package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.widget.ImageView;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public class ol implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f191995d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f191996e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f191997f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ImageView f191998g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f191999h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f192000i;

    public ol(ChattingItemDyeingTemplate chattingItemDyeingTemplate, Bitmap bitmap, int i16, int i17, ImageView imageView, String str) {
        this.f192000i = chattingItemDyeingTemplate;
        this.f191995d = bitmap;
        this.f191996e = i16;
        this.f191997f = i17;
        this.f191998g = imageView;
        this.f191999h = str;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapQ0;
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f192000i;
        Bitmap bitmap = this.f191995d;
        int i16 = this.f191996e;
        int i17 = this.f191997f;
        chattingItemDyeingTemplate.getClass();
        int iCeil = (int) Math.ceil(bitmap.getWidth() * (i16 / bitmap.getHeight()));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "[createBackgroundBitmap] finalBitmapWidth: %s, finalBitmapHeight: %s, srcBitmapWidth: %s, srcBitmapHeight: %s", Integer.valueOf(iCeil), Integer.valueOf(i16), Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
        if (iCeil <= 0 || i16 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "[createBackgroundBitmap] error", null);
            bitmapQ0 = null;
        } else {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iCeil, i16, true);
            int i18 = iCeil - i17;
            if (i18 < 0) {
                i18 = 0;
            }
            bitmapQ0 = com.tencent.mm.sdk.platformtools.x.q0(com.tencent.mm.sdk.platformtools.x.V(bitmapCreateScaledBitmap, new Rect(i18, 0, iCeil, i16), false), false, new float[]{0.0f, is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8), 0.0f, 0.0f}, false);
        }
        ((rd5.t0) rd5.t0.f344539d).B(new nl(this, bitmapQ0));
    }
}
