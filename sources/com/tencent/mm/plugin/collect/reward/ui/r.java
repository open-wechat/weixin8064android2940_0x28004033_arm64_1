package com.tencent.mm.plugin.collect.reward.ui;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f90912d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f90913e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ QrRewardMainUI f90914f;

    public r(QrRewardMainUI qrRewardMainUI, ViewGroup viewGroup, ImageView imageView) {
        this.f90914f = qrRewardMainUI;
        this.f90912d = viewGroup;
        this.f90913e = imageView;
    }

    @Override // java.lang.Runnable
    public void run() {
        ViewGroup viewGroup = this.f90912d;
        viewGroup.getHeight();
        viewGroup.getWidth();
        QrRewardMainUI qrRewardMainUI = this.f90914f;
        int width = qrRewardMainUI.f90819m.getWidth();
        int height = qrRewardMainUI.f90819m.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/collect/reward/ui/QrRewardMainUI$16", "run", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/collect/reward/ui/QrRewardMainUI$16", "run", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        qrRewardMainUI.f90819m.draw(new Canvas(bitmapCreateBitmap));
        this.f90913e.setImageBitmap(bitmapCreateBitmap);
        int width2 = viewGroup.getWidth();
        int height2 = viewGroup.getHeight();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(config2);
        arrayList2.add(Integer.valueOf(height2));
        arrayList2.add(Integer.valueOf(width2));
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/collect/reward/ui/QrRewardMainUI$16", "run", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
        ie0.a.e(obj2, bitmapCreateBitmap2, "com/tencent/mm/plugin/collect/reward/ui/QrRewardMainUI$16", "run", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        viewGroup.draw(new Canvas(bitmapCreateBitmap2));
        try {
            StringBuilder sb6 = new StringBuilder();
            ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).getClass();
            sb6.append(mt4.c.d());
            sb6.append("mm_reward_qrcode_");
            sb6.append(System.currentTimeMillis());
            sb6.append(".png");
            String string = sb6.toString();
            com.tencent.mm.sdk.platformtools.x.z0(bitmapCreateBitmap2, 100, Bitmap.CompressFormat.PNG, string, false);
            co.a.makeText(qrRewardMainUI.getContext(), qrRewardMainUI.getString(R.string.f46985bm2, mt4.c.c(string)), 1).show();
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            AppCompatActivity context = qrRewardMainUI.getContext();
            ((i70.e) oVar).getClass();
            mt4.c.f(string, context);
        } catch (Exception e16) {
            m2.s("MicroMsg.QrRewardMainUI", "save fixed amount qrcode failed!" + e16.getMessage(), null);
        }
        qrRewardMainUI.f90828v.setVisibility(8);
        m2.j("MicroMsg.QrRewardMainUI", "bitmap recycle %s", bitmapCreateBitmap2.toString());
        bitmapCreateBitmap2.recycle();
    }
}
