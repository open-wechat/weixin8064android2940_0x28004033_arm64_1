package com.tencent.mm.modelimage;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i0 f66929d;

    public h0(i0 i0Var) {
        this.f66929d = i0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmap;
        View view;
        ImageView imageView;
        i0 i0Var = this.f66929d;
        o0 o0Var = i0Var.f66944m;
        String str = i0Var.f66939e;
        String str2 = i0Var.f66943i;
        boolean z16 = i0Var.f66941g;
        int i16 = i0Var.f66942h;
        o0Var.getClass();
        ((HashSet) o0Var.f67017i).remove(Integer.valueOf(str.hashCode()));
        Iterator it = ((ArrayList) o0Var.f67013e).iterator();
        while (it.hasNext()) {
            l0 l0Var = (l0) it.next();
            if (str.equals(l0Var.f66967b) && (bitmap = (Bitmap) ((mn0.h) o0Var.f67012d).i(str)) != null && !bitmap.isRecycled()) {
                ImageView imageView2 = (ImageView) ((WeakReference) ((HashMap) o0Var.f67014f).get(Integer.valueOf(l0Var.f66966a))).get();
                if (imageView2 != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "[checkrefresh] bitmap width %d,height %d", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
                    if (o0.f67010v == 1) {
                        try {
                            if (imageView2.getTag() == null || imageView2.getTag().toString().equals(str2)) {
                            }
                        } catch (Throwable th6) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "checkrefresh check diff error = " + th6.getMessage(), null);
                        }
                    }
                    k0.a(bitmap, imageView2);
                    imageView2.setLayoutParams(o0Var.f67021p);
                    boolean z17 = bitmap.getWidth() >= bitmap.getHeight() * 2;
                    boolean z18 = bitmap.getHeight() >= bitmap.getWidth() * 2;
                    if (z17 || z18) {
                        bitmap.getWidth();
                        bitmap.getHeight();
                        imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    }
                    Map map = o0Var.f67015g;
                    int i17 = l0Var.f66968c;
                    HashMap map2 = (HashMap) map;
                    if (map2.get(Integer.valueOf(i17)) != null && (imageView = (ImageView) ((WeakReference) map2.get(Integer.valueOf(i17))).get()) != null) {
                        imageView.setLayoutParams(new FrameLayout.LayoutParams(bitmap.getWidth(), bitmap.getHeight()));
                    }
                    Map map3 = o0Var.f67016h;
                    int i18 = l0Var.f66969d;
                    HashMap map4 = (HashMap) map3;
                    if (map4.get(Integer.valueOf(i18)) != null && (view = (View) ((WeakReference) map4.get(Integer.valueOf(i18))).get()) != null) {
                        view.setLayoutParams(new FrameLayout.LayoutParams(bitmap.getWidth(), bitmap.getHeight()));
                    }
                }
            }
        }
    }
}
