package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import java.util.Collections;
import wq4.zc2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class r2 {

    /* renamed from: a */
    public static final r2 f104677a = new r2();

    /* renamed from: b */
    public static Bitmap f104678b;

    /* renamed from: c */
    public static Bitmap f104679c;

    public final to a(Context context, BaseFinderFeed baseFinderFeed) {
        View viewInflate;
        zc2 zc2Var;
        if (context == null || baseFinderFeed == null) {
            return null;
        }
        zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        if ((object_extend == null || (zc2Var = (zc2) object_extend.getCustom(4)) == null) ? false : zc2Var.getBoolean(9)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLivingTag", "getAdsTagSpan ignoreAdsTag true", null);
            return null;
        }
        if (!j42.i0.z(baseFinderFeed.getFeedObject().getFeedObject(), false, 1, null)) {
            return null;
        }
        if (f104679c == null && (viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.dr5, (ViewGroup) null)) != null) {
            viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            viewInflate.layout(0, 0, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight());
            int measuredWidth = viewInflate.getMeasuredWidth();
            int measuredHeight = viewInflate.getMeasuredHeight();
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(measuredHeight));
            arrayList.add(Integer.valueOf(measuredWidth));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderFeedLivingTag", "getAdsTagSpan", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)Lcom/tencent/mm/plugin/finder/feed/ui/VerticalAlignImageSpan;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/feed/ui/FinderFeedLivingTag", "getAdsTagSpan", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)Lcom/tencent/mm/plugin/finder/feed/ui/VerticalAlignImageSpan;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            f104679c = bitmapCreateBitmap;
            Bitmap bitmap = f104679c;
            kotlin.jvm.internal.o.d(bitmap);
            Canvas canvas = new Canvas(bitmap);
            canvas.drawColor(0);
            viewInflate.draw(canvas);
        }
        Bitmap bitmap2 = f104679c;
        if (bitmap2 != null) {
            return new to(context, bitmap2);
        }
        return null;
    }

    public final to b(Context context, BaseFinderFeed baseFinderFeed) {
        if (context == null || baseFinderFeed == null || !md2.j4.f304079a.C(baseFinderFeed)) {
            return null;
        }
        Bitmap bitmap = f104678b;
        if (bitmap != null) {
            return new to(context, bitmap);
        }
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.dcy, (ViewGroup) null);
        if (viewInflate == null) {
            return null;
        }
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        viewInflate.layout(0, 0, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight());
        int measuredWidth = viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(measuredHeight));
        arrayList.add(Integer.valueOf(measuredWidth));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderFeedLivingTag", "getLivingTagSpan", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)Lcom/tencent/mm/plugin/finder/feed/ui/VerticalAlignImageSpan;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/feed/ui/FinderFeedLivingTag", "getLivingTagSpan", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)Lcom/tencent/mm/plugin/finder/feed/ui/VerticalAlignImageSpan;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        f104678b = bitmapCreateBitmap;
        if (bitmapCreateBitmap == null) {
            return null;
        }
        viewInflate.draw(new Canvas(bitmapCreateBitmap));
        return new to(context, bitmapCreateBitmap);
    }
}
