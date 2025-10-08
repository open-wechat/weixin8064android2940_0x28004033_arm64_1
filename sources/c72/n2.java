package c72;

import android.graphics.Bitmap;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.sticker.StickerEditorContainer;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import md2.k4;
import tw4.u7;
import wq4.e16;
import wq4.h16;
import wq4.ve0;

/* loaded from: classes13.dex */
public final class n2 implements Runnable {

    /* renamed from: d */
    public final String f20117d;

    /* renamed from: e */
    public final WeakReference f20118e;

    /* renamed from: f */
    public final WeakReference f20119f;

    public n2(String tag, WeakReference rController, WeakReference rlocationInfoWrapper) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(rController, "rController");
        kotlin.jvm.internal.o.g(rlocationInfoWrapper, "rlocationInfoWrapper");
        this.f20117d = tag;
        this.f20118e = rController;
        this.f20119f = rlocationInfoWrapper;
    }

    @Override // java.lang.Runnable
    public void run() {
        oh5.f0 f0Var;
        oh5.f0 f0Var2;
        oh5.f0 f0Var3;
        WeakReference weakReference = this.f20118e;
        Object obj = weakReference.get();
        WeakReference weakReference2 = this.f20119f;
        Object obj2 = weakReference2.get();
        if (obj == null || obj2 == null) {
            f0Var = null;
        } else {
            m2 m2Var = (m2) obj2;
            x xVar = (x) obj;
            com.tencent.mm.sdk.platformtools.m2.j(this.f20117d, "single click task run,controller:" + xVar.hashCode() + '!', null);
            Size placeHoldBitmapSize = m2Var.f20110b.f20154b;
            kotlin.jvm.internal.o.g(placeHoldBitmapSize, "placeHoldBitmapSize");
            boolean z16 = xVar.f20181t;
            oh5.f0 f0Var4 = oh5.f0.f319900a;
            String str = xVar.f20174m;
            if (z16) {
                u7.m(xVar.B3(), xVar.B3().getResources().getString(R.string.lju));
                com.tencent.mm.sdk.platformtools.m2.j(str, "showStickerOperation is linking!", null);
                f0Var2 = f0Var4;
            } else {
                StringBuilder sb6 = new StringBuilder("showStickerOperation stickerType:");
                int i16 = m2Var.f20109a;
                sb6.append(i16);
                sb6.append(",pictureFilePath:");
                sb6.append("");
                sb6.append(", placeHoldBitmapSize:");
                sb6.append(placeHoldBitmapSize);
                sb6.append('!');
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                if (kotlin.jvm.internal.o.b(xVar.f4(), Boolean.TRUE)) {
                    h0 h0VarT3 = xVar.T3();
                    h0VarT3.getClass();
                    x xVar2 = h0VarT3.f20063a;
                    xVar2.c4("launchStickerOperationContainer_" + i16);
                    e16 e16VarP3 = xVar2.P3(i16, 2, "");
                    Bitmap bitmap = ((h62.g) xVar2.business(h62.g.class)).f259261h;
                    LinkedList textItemRestoreDataList = e16VarP3.f397844h.f408220d;
                    kotlin.jvm.internal.o.f(textItemRestoreDataList, "textItemRestoreDataList");
                    ve0 ve0Var = (ve0) ph5.n0.X(textItemRestoreDataList);
                    String str2 = h0VarT3.f20064b;
                    if (ve0Var != null) {
                        if (ve0Var.f412442q == null) {
                            ve0Var.f412442q = new h16();
                        }
                        h16 h16Var = ve0Var.f412442q;
                        h16Var.f400457d = bitmap != null;
                        h16Var.f400459f = placeHoldBitmapSize.getHeight();
                        h16Var.f400458e = placeHoldBitmapSize.getWidth();
                        StringBuilder sb7 = new StringBuilder("launchStickerOperationContainer set genExtraConfig:");
                        h16 genExtraConfig = ve0Var.f412442q;
                        kotlin.jvm.internal.o.f(genExtraConfig, "genExtraConfig");
                        sb7.append(ah0.b0.g(genExtraConfig));
                        com.tencent.mm.sdk.platformtools.m2.j(str2, sb7.toString(), null);
                    }
                    StringBuilder sb8 = new StringBuilder("launchStickerOperationContainer stickerType:");
                    sb8.append(i16);
                    sb8.append(", containerMode:2,lastTextBitmap:");
                    sb8.append(bitmap);
                    sb8.append('(');
                    sb8.append(bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null);
                    sb8.append('*');
                    sb8.append(bitmap != null ? Integer.valueOf(bitmap.getHeight()) : null);
                    sb8.append("), ");
                    sb8.append(h62.g.f259258u.a(e16VarP3));
                    sb8.append('!');
                    com.tencent.mm.sdk.platformtools.m2.j(str2, sb8.toString(), null);
                    f0Var2 = f0Var4;
                    e80.a1 a1VarAa = ((d80.h2) ((e80.b1) bv4.n0.c(e80.b1.class))).aa(xVar2.B3(), e16VarP3, new e80.i1(new d0(h0VarT3), new e0(h0VarT3), new f0(h0VarT3), new g0(h0VarT3, i16)));
                    if (a1VarAa != null) {
                        h0VarT3.f20065c = a1VarAa;
                        StickerEditorContainer stickerEditorContainer = (StickerEditorContainer) a1VarAa;
                        h0VarT3.f20066d = stickerEditorContainer;
                        ViewGroup viewGroup = xVar2.f20184w;
                        if (viewGroup != null && viewGroup.indexOfChild(stickerEditorContainer) == -1) {
                            xVar2.S3();
                            View view = h0VarT3.f20066d;
                            if (view != null) {
                                k4.f304092a.Q2(view);
                            }
                            ViewGroup viewGroup2 = xVar2.f20184w;
                            if (viewGroup2 != null) {
                                viewGroup2.addView(h0VarT3.f20066d);
                            }
                            View view2 = h0VarT3.f20066d;
                            ViewGroup.LayoutParams layoutParams = view2 != null ? view2.getLayoutParams() : null;
                            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                            if (marginLayoutParams != null) {
                                marginLayoutParams.topMargin = xVar2.f20182u.f20153a.y;
                            }
                        }
                        h0VarT3.c("launchStickerOperationContainer", bitmap);
                        xVar2.R3(false);
                        xVar2.Q3(false);
                        f0Var3 = f0Var2;
                    } else {
                        f0Var3 = null;
                    }
                    if (f0Var3 == null) {
                        com.tencent.mm.sdk.platformtools.m2.e(str2, "launchStickerEditorContainer fail,sticker editor container is null!", null);
                        xVar2.a4("launchLiveStickerEditorContainer fail");
                    }
                    xVar.j4(true);
                } else {
                    f0Var2 = f0Var4;
                    com.tencent.mm.sdk.platformtools.m2.j(str, "showStickerOperation but prepare container fail!", null);
                    xVar.b4("showStickerOperation");
                }
            }
            f0Var = f0Var2;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Common", "single click task run fail,controller:" + weakReference.get() + ",locationInfoWrapper:" + weakReference2.get(), null);
        }
    }
}
