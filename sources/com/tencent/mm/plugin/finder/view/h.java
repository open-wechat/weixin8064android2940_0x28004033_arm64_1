package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.webview.RelativeInterceptScrollLayout;
import com.tencent.mm.plugin.finder.webview.ad.ScrollFrameLayout;
import com.tencent.mm.plugin.scanner.MultiCodeMaskView;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final ScrollFrameLayout f124275a;

    /* renamed from: b, reason: collision with root package name */
    public RelativeInterceptScrollLayout f124276b;

    /* renamed from: c, reason: collision with root package name */
    public MMWebView f124277c;

    /* renamed from: d, reason: collision with root package name */
    public MMProcessBar f124278d;

    /* renamed from: e, reason: collision with root package name */
    public View f124279e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f124280f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f124281g;

    /* renamed from: h, reason: collision with root package name */
    public MultiCodeMaskView f124282h;

    /* renamed from: i, reason: collision with root package name */
    public final Context f124283i;

    /* renamed from: j, reason: collision with root package name */
    public View.OnClickListener f124284j;

    /* renamed from: k, reason: collision with root package name */
    public final e f124285k;

    public h(ep2.m dialog, ScrollFrameLayout container) {
        kotlin.jvm.internal.o.g(dialog, "dialog");
        kotlin.jvm.internal.o.g(container, "container");
        this.f124275a = container;
        Context context = dialog.context();
        this.f124283i = context;
        View viewFindViewById = container.findViewById(R.id.f43828pi0);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f124276b = (RelativeInterceptScrollLayout) viewFindViewById;
        this.f124278d = (MMProcessBar) container.findViewById(R.id.f41487g53);
        View viewFindViewById2 = container.findViewById(R.id.f41488g54);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f124279e = viewFindViewById2;
        View viewFindViewById3 = container.findViewById(R.id.jun);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f124282h = (MultiCodeMaskView) viewFindViewById3;
        this.f124280f = (ImageView) container.findViewById(R.id.f40424bz0);
        this.f124281g = (ImageView) container.findViewById(R.id.bzj);
        o65.d dVar = new o65.d();
        Resources resources = context.getResources();
        int dimensionPixelSize = resources != null ? resources.getDimensionPixelSize(R.dimen.f36530db) : 0;
        Resources resources2 = context.getResources();
        int dimensionPixelSize2 = resources2 != null ? resources2.getDimensionPixelSize(R.dimen.f36506cn) : 0;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(dimensionPixelSize2));
        arrayList.add(Integer.valueOf(dimensionPixelSize));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/AnnounceWebViewDialogHelper", "setBlur", "(FF)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/view/AnnounceWebViewDialogHelper", "setBlur", "(FF)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.eraseColor(Color.parseColor("#CCFDFDFD"));
        dVar.b(bitmapCreateBitmap);
        dVar.f316905b = dimensionPixelSize;
        dVar.f316906c = dimensionPixelSize2;
        ra5.b bVarB = dVar.f316908e.f316957b.b();
        bVarB.d(40.0f);
        bVarB.e(5.0f);
        dVar.a(new g(this));
        ImageView imageView = this.f124281g;
        if (imageView != null) {
            imageView.setImageDrawable(new ColorDrawable(context.getResources().getColor(R.color.f35337h)));
        }
        View view = this.f124279e;
        if (view == null) {
            kotlin.jvm.internal.o.o("mRetryContainer");
            throw null;
        }
        view.setOnClickListener(new f(this));
        container.setDialog(dialog);
        a();
        this.f124285k = new e(this);
    }

    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AnnounceWebViewDialogHelper", "showProgress", null);
        RelativeInterceptScrollLayout relativeInterceptScrollLayout = this.f124276b;
        if (relativeInterceptScrollLayout == null) {
            kotlin.jvm.internal.o.o("mWebViewContainer");
            throw null;
        }
        relativeInterceptScrollLayout.setVisibility(4);
        View view = this.f124279e;
        if (view == null) {
            kotlin.jvm.internal.o.o("mRetryContainer");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/AnnounceWebViewDialogHelper", "showProgress", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/AnnounceWebViewDialogHelper", "showProgress", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        MMProcessBar mMProcessBar = this.f124278d;
        if (mMProcessBar != null) {
            mMProcessBar.setVisibility(0);
        }
        MMProcessBar mMProcessBar2 = this.f124278d;
        if (mMProcessBar2 != null) {
            mMProcessBar2.d();
        }
    }
}
