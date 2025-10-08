package ux;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o0 f376503d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f376504e;

    /* renamed from: f */
    public final /* synthetic */ int f376505f;

    /* renamed from: g */
    public final /* synthetic */ int f376506g;

    /* renamed from: h */
    public final /* synthetic */ boolean f376507h;

    /* renamed from: i */
    public final /* synthetic */ String f376508i;

    /* renamed from: m */
    public final /* synthetic */ ImageView f376509m;

    public a0(o0 o0Var, Bitmap bitmap, int i16, int i17, boolean z16, String str, ImageView imageView) {
        this.f376503d = o0Var;
        this.f376504e = bitmap;
        this.f376505f = i16;
        this.f376506g = i17;
        this.f376507h = z16;
        this.f376508i = str;
        this.f376509m = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        o0 o0Var = this.f376503d;
        Bitmap bitmap = this.f376504e;
        int i16 = this.f376505f;
        int i17 = this.f376506g;
        boolean z16 = this.f376507h;
        o0Var.getClass();
        int iB = z16 ? i16 : i16 - is4.a.b(a3.f181960a, 6);
        int iCeil = (int) Math.ceil(bitmap.getWidth() * (i17 / bitmap.getHeight()));
        Bitmap bitmapN = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "createEcsGiftMsgBubble, width: " + i16 + ", height: " + i17 + ", wantedBitmapWidth:" + iCeil + ", srcBitMapWidth:" + bitmap.getWidth() + ", srcBitMapHeight:" + bitmap.getHeight(), null);
        if (iCeil <= 0 || i17 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "createEcsGiftMsgBubble, wantedBitmapWidth or height error", null);
        } else {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iCeil, i17, true);
            kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
            int i18 = iCeil - iB;
            if (i18 < 0) {
                i18 = 0;
            }
            bitmapN = com.tencent.mm.sdk.platformtools.x.n(com.tencent.mm.sdk.platformtools.x.V(bitmapCreateScaledBitmap, new Rect(i18, 0, iCeil, i17), false), z16 ? R.drawable.d5c : R.drawable.bzs);
        }
        ((rd5.t0) rd5.t0.f344539d).B(new z(bitmapN, this.f376508i, this.f376509m));
    }
}
