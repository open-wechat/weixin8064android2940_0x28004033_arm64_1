package xf4;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.NinePatchDrawable;
import android.os.SystemClock;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletScratchShakeView;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletSuccPageAwardWidget;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class x1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletSuccPageAwardWidget f423196d;

    public x1(WalletSuccPageAwardWidget walletSuccPageAwardWidget) {
        this.f423196d = walletSuccPageAwardWidget;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletSuccPageAwardWidget walletSuccPageAwardWidget = this.f423196d;
        if (walletSuccPageAwardWidget.f170705n.getHeight() != walletSuccPageAwardWidget.getHeight()) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) walletSuccPageAwardWidget.f170705n.getLayoutParams();
            layoutParams.width = walletSuccPageAwardWidget.f170702h.getWidth();
            layoutParams.height = walletSuccPageAwardWidget.f170702h.getHeight();
            walletSuccPageAwardWidget.f170705n.setLayoutParams(layoutParams);
        }
        int i16 = walletSuccPageAwardWidget.f170707p.f231575m;
        boolean z16 = i16 == 1 || i16 == 3;
        boolean z17 = i16 == 2 || i16 == 3;
        m2.j("MicroMsg.WalletSuccPageAwardWidget", "initScratchShakeView, canScratch: %s, canShrake: %s", Boolean.valueOf(z16), Boolean.valueOf(z17));
        int iB = is4.a.b(walletSuccPageAwardWidget.getContext(), 50);
        WalletScratchShakeView walletScratchShakeView = walletSuccPageAwardWidget.f170705n;
        float f16 = iB;
        int i17 = iB / 2;
        walletScratchShakeView.getClass();
        m2.j("MicroMsg.WalletScratchShakeView", "init canShake: %s, canScratch: %s", Boolean.valueOf(z17), Boolean.valueOf(z16));
        walletScratchShakeView.f170695f = z16;
        walletScratchShakeView.f170694e = z17;
        r1 r1Var = walletScratchShakeView.f170693d;
        if (r1Var != null) {
            walletScratchShakeView.removeView(r1Var);
            walletScratchShakeView.f170693d = null;
        }
        r1 r1Var2 = new r1(walletScratchShakeView, walletScratchShakeView.getContext());
        walletScratchShakeView.f170693d = r1Var2;
        walletScratchShakeView.addView(r1Var2, new ViewGroup.LayoutParams(-1, -1));
        r1 r1Var3 = walletScratchShakeView.f170693d;
        r1Var3.getClass();
        m2.j("MicroMsg.WalletScratchShakeView", "init inner view", null);
        Paint paint = new Paint();
        r1Var3.f423136f = paint;
        paint.setAntiAlias(true);
        r1Var3.f423136f.setDither(true);
        Resources resources = r1Var3.getResources();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(R.drawable.f38961ci0));
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/view/WalletScratchShakeView$WalletScratchShakeInnerView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(FI)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/wallet_core/ui/view/WalletScratchShakeView$WalletScratchShakeInnerView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(FI)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        int[] iArr = {30, bitmapDecodeResource.getWidth() / 3, bitmapDecodeResource.getWidth() - (bitmapDecodeResource.getWidth() / 3), bitmapDecodeResource.getWidth() - 30};
        int[] iArr2 = {0, bitmapDecodeResource.getHeight()};
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(92).order(ByteOrder.nativeOrder());
        byteBufferOrder.put((byte) 1);
        byteBufferOrder.put((byte) 4);
        byteBufferOrder.put((byte) 2);
        byteBufferOrder.put((byte) 9);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(iArr[0]);
        byteBufferOrder.putInt(iArr[1]);
        byteBufferOrder.putInt(iArr[2]);
        byteBufferOrder.putInt(iArr[3]);
        byteBufferOrder.putInt(iArr2[0]);
        byteBufferOrder.putInt(iArr2[1]);
        for (int i18 = 0; i18 < 9; i18++) {
            byteBufferOrder.putInt(1);
        }
        r1Var3.f423137g = new NinePatchDrawable(r1Var3.getResources(), new NinePatch(bitmapDecodeResource, byteBufferOrder.array(), "shake_bg"));
        Paint paint2 = new Paint();
        r1Var3.f423138h = paint2;
        paint2.setAntiAlias(true);
        r1Var3.f423138h.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        r1Var3.f423138h.setStyle(Paint.Style.STROKE);
        r1Var3.f423138h.setStrokeCap(Paint.Cap.ROUND);
        r1Var3.f423138h.setStrokeWidth(f16);
        Paint paint3 = new Paint();
        r1Var3.f423139i = paint3;
        paint3.setAntiAlias(true);
        r1Var3.f423139i.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        r1Var3.f423139i.setStyle(Paint.Style.FILL);
        r1Var3.f423139i.setStrokeCap(Paint.Cap.ROUND);
        r1Var3.f423140m = new Path();
        r1Var3.f423141n = new Path();
        r1Var3.f423150w = 0.0f;
        r1Var3.f423149v = 0.0f;
        r1Var3.f423144q = ViewConfiguration.get(r1Var3.getContext()).getScaledTouchSlop();
        r1Var3.f423146s = false;
        r1Var3.f423147t = false;
        if (r1Var3.C.f170694e) {
            wp4.d dVar = new wp4.d(r1Var3.getContext());
            r1Var3.f423148u = dVar;
            dVar.b(new m1(r1Var3));
            boolean z18 = x8.f182599a;
            r1Var3.f423152y = SystemClock.elapsedRealtime();
        }
        r1Var3.invalidate();
        walletScratchShakeView.setClipChildren(false);
        walletSuccPageAwardWidget.f170705n.setScratchShakeCallback(new v1(walletSuccPageAwardWidget));
    }
}
