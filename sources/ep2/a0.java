package ep2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.webview.RelativeInterceptScrollLayout;
import com.tencent.mm.plugin.finder.webview.ad.CenterScrollFrameLayout;
import com.tencent.mm.plugin.finder.webview.ad.ExpandableScrollFrameLayout;
import com.tencent.mm.plugin.finder.webview.ad.ScrollFrameLayout;
import com.tencent.mm.plugin.finder.webview.n0;
import com.tencent.mm.plugin.scanner.MultiCodeMaskView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final n0 f222937a;

    /* renamed from: b, reason: collision with root package name */
    public FrameLayout f222938b;

    /* renamed from: c, reason: collision with root package name */
    public RelativeInterceptScrollLayout f222939c;

    /* renamed from: d, reason: collision with root package name */
    public MMWebView f222940d;

    /* renamed from: e, reason: collision with root package name */
    public MMProcessBar f222941e;

    /* renamed from: f, reason: collision with root package name */
    public View f222942f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f222943g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f222944h;

    /* renamed from: i, reason: collision with root package name */
    public MultiCodeMaskView f222945i;

    /* renamed from: j, reason: collision with root package name */
    public final Context f222946j;

    /* renamed from: k, reason: collision with root package name */
    public View.OnClickListener f222947k;

    /* renamed from: l, reason: collision with root package name */
    public final ScrollFrameLayout f222948l;

    /* renamed from: m, reason: collision with root package name */
    public di5.l f222949m;

    /* renamed from: n, reason: collision with root package name */
    public final u f222950n;

    public a0(n0 dialogWrapper) {
        kotlin.jvm.internal.o.g(dialogWrapper, "dialogWrapper");
        this.f222937a = dialogWrapper;
        Context context = dialogWrapper.a().context();
        this.f222946j = context;
        ScrollFrameLayout scrollFrameLayoutI = dialogWrapper.a().i();
        this.f222948l = scrollFrameLayoutI;
        View viewFindViewById = scrollFrameLayoutI.findViewById(R.id.bzg);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f222938b = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = scrollFrameLayoutI.findViewById(R.id.f43828pi0);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f222939c = (RelativeInterceptScrollLayout) viewFindViewById2;
        this.f222941e = (MMProcessBar) scrollFrameLayoutI.findViewById(R.id.f41487g53);
        View viewFindViewById3 = scrollFrameLayoutI.findViewById(R.id.f41488g54);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f222942f = viewFindViewById3;
        View viewFindViewById4 = scrollFrameLayoutI.findViewById(R.id.jun);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f222945i = (MultiCodeMaskView) viewFindViewById4;
        this.f222943g = (ImageView) scrollFrameLayoutI.findViewById(R.id.f40424bz0);
        this.f222944h = (ImageView) scrollFrameLayoutI.findViewById(R.id.bzj);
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
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/webview/ad/ScrollWebViewDialogHelper", "setBlur", "(FF)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/webview/ad/ScrollWebViewDialogHelper", "setBlur", "(FF)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.eraseColor(Color.parseColor("#CCFDFDFD"));
        dVar.b(bitmapCreateBitmap);
        dVar.f316905b = dimensionPixelSize;
        dVar.f316906c = dimensionPixelSize2;
        ra5.b bVarB = dVar.f316908e.f316957b.b();
        bVarB.d(40.0f);
        bVarB.e(5.0f);
        dVar.a(new y(this));
        ImageView imageView = this.f222944h;
        if (imageView != null) {
            imageView.setImageDrawable(new ColorDrawable(context.getResources().getColor(R.color.f35337h)));
        }
        FrameLayout frameLayout = this.f222938b;
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("mCloseView");
            throw null;
        }
        frameLayout.setOnClickListener(new v(this));
        View view = this.f222942f;
        if (view == null) {
            kotlin.jvm.internal.o.o("mRetryContainer");
            throw null;
        }
        view.setOnClickListener(new w(this));
        FrameLayout frameLayout2 = this.f222938b;
        if (frameLayout2 == null) {
            kotlin.jvm.internal.o.o("mCloseView");
            throw null;
        }
        frameLayout2.setOnLongClickListener(new x(this));
        ScrollFrameLayout scrollFrameLayoutI2 = dialogWrapper.a().i();
        if ((scrollFrameLayoutI2 instanceof ExpandableScrollFrameLayout) || (scrollFrameLayoutI2 instanceof CenterScrollFrameLayout)) {
            scrollFrameLayoutI2.setDialog(dialogWrapper.a());
        }
        a();
        this.f222950n = new u(this);
    }

    public void a() {
        m2.j("Finder.DialogScrollViewHelper", "showProgress", null);
        RelativeInterceptScrollLayout relativeInterceptScrollLayout = this.f222939c;
        if (relativeInterceptScrollLayout == null) {
            kotlin.jvm.internal.o.o("mWebViewContainer");
            throw null;
        }
        relativeInterceptScrollLayout.setVisibility(4);
        View view = this.f222942f;
        if (view == null) {
            kotlin.jvm.internal.o.o("mRetryContainer");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/webview/ad/ScrollWebViewDialogHelper", "showProgress", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/webview/ad/ScrollWebViewDialogHelper", "showProgress", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        MMProcessBar mMProcessBar = this.f222941e;
        if (mMProcessBar != null) {
            mMProcessBar.setVisibility(0);
        }
        MMProcessBar mMProcessBar2 = this.f222941e;
        if (mMProcessBar2 != null) {
            mMProcessBar2.d();
        }
        this.f222948l.setForceHandleEvent(true);
    }
}
