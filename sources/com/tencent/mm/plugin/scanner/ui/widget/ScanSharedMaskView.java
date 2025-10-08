package com.tencent.mm.plugin.scanner.ui.widget;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.scanner.api.BaseScanRequest;
import com.tencent.mm.plugin.scanner.model.y;
import com.tencent.mm.plugin.scanner.ui.BaseScanUI;
import com.tencent.mm.plugin.scanner.ui.ScannerFlashSwitcher;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import fo3.a2;
import fo3.t1;
import fo3.u1;
import fo3.v1;
import fo3.w1;
import go3.m3;
import go3.v2;
import go3.z2;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rd5.t0;
import rg0.j1;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010,\u001a\u00020+\u0012\b\u0010.\u001a\u0004\u0018\u00010-\u00a2\u0006\u0004\b/\u00100B#\b\u0016\u0012\u0006\u0010,\u001a\u00020+\u0012\b\u0010.\u001a\u0004\u0018\u00010-\u0012\u0006\u00101\u001a\u00020\u001b\u00a2\u0006\u0004\b/\u00102J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\u0012\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u000e\u001a\u00020\nH\u0016J\u0012\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0016J\u000e\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001bJ\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0007H\u0016J\u0010\u0010 \u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0012\u0010#\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016R\"\u0010*\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)\u00a8\u00063"}, d2 = {"Lcom/tencent/mm/plugin/scanner/ui/widget/ScanSharedMaskView;", "Landroid/widget/RelativeLayout;", "", "", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "Loh5/f0;", "setScanTitle", "", "show", "setShowTitle", "Landroid/widget/TextView;", "getScanTitleView", "tips", "setScanTips", "getScanTipsView", "toast", "setScanToast", "setShowToast", "setShowTips", "Lcom/tencent/mm/plugin/scanner/ui/ScannerFlashSwitcher;", "getFlashSwitcherView", "Landroid/view/View$OnClickListener;", "onClickListener", "setOnGalleryClickListener", "setOnFlashSwitcherClickListener", "Landroid/view/View;", "getGalleryButton", "", "bottomHeight", "setBottomExtraHeight", "needAnimate", "setAnimateBackgroundView", "setFlashStatus", "Lcom/tencent/mm/plugin/scanner/api/BaseScanRequest;", "request", "setScanRequest", ExifInterface.LONGITUDE_EAST, "I", "getGalleryIconBottomMarginDelta", "()I", "setGalleryIconBottomMarginDelta", "(I)V", "galleryIconBottomMarginDelta", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-scan_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class ScanSharedMaskView extends RelativeLayout {
    public static final /* synthetic */ int F = 0;
    public boolean A;
    public boolean B;
    public String C;
    public boolean D;

    /* renamed from: E, reason: from kotlin metadata */
    public int galleryIconBottomMarginDelta;

    /* renamed from: d, reason: collision with root package name */
    public RelativeLayout f150415d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f150416e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f150417f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f150418g;

    /* renamed from: h, reason: collision with root package name */
    public ScannerFlashSwitcher f150419h;

    /* renamed from: i, reason: collision with root package name */
    public View f150420i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f150421m;

    /* renamed from: n, reason: collision with root package name */
    public y f150422n;

    /* renamed from: o, reason: collision with root package name */
    public int f150423o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f150424p;

    /* renamed from: q, reason: collision with root package name */
    public TextureView f150425q;

    /* renamed from: r, reason: collision with root package name */
    public Bitmap f150426r;

    /* renamed from: s, reason: collision with root package name */
    public View.OnClickListener f150427s;

    /* renamed from: t, reason: collision with root package name */
    public View.OnClickListener f150428t;

    /* renamed from: u, reason: collision with root package name */
    public v2 f150429u;

    /* renamed from: v, reason: collision with root package name */
    public v2 f150430v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f150431w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f150432x;

    /* renamed from: y, reason: collision with root package name */
    public int f150433y;

    /* renamed from: z, reason: collision with root package name */
    public BaseScanRequest f150434z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScanSharedMaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public void a(boolean z16, AnimatorListenerAdapter animatorListenerAdapter) {
        Bitmap bitmap = this.f150426r;
        if (bitmap != null) {
            o.d(bitmap);
            if (!bitmap.isRecycled()) {
                ImageView imageView = this.f150421m;
                if (imageView == null) {
                    o.o("blurMaskView");
                    throw null;
                }
                imageView.setVisibility(0);
                float f16 = z16 ? 0.0f : 1.0f;
                float f17 = z16 ? 1.0f : 0.0f;
                ImageView imageView2 = this.f150421m;
                if (imageView2 == null) {
                    o.o("blurMaskView");
                    throw null;
                }
                imageView2.setAlpha(f16);
                ImageView imageView3 = this.f150421m;
                if (imageView3 != null) {
                    z2.a(imageView3, f16, f17, 150L, new t1(z16, this, animatorListenerAdapter));
                    return;
                } else {
                    o.o("blurMaskView");
                    throw null;
                }
            }
        }
        ImageView imageView4 = this.f150421m;
        if (imageView4 != null) {
            imageView4.setVisibility(8);
        } else {
            o.o("blurMaskView");
            throw null;
        }
    }

    public void b(boolean z16) {
        getAlpha();
        float alpha = getAlpha();
        if (z16 && alpha < 1.0f) {
            z2.a(this, alpha, 1.0f, 200L, null);
        } else {
            if (z16 || alpha <= 0.0f) {
                return;
            }
            z2.a(this, alpha, 0.0f, 200L, null);
        }
    }

    public final void c(boolean z16) {
        BaseScanRequest baseScanRequest;
        TextView textView = this.f150417f;
        if (textView == null) {
            o.o("scanTips");
            throw null;
        }
        textView.getVisibility();
        if (!this.D) {
            TextView textView2 = this.f150417f;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            } else {
                o.o("scanTips");
                throw null;
            }
        }
        if (z16 && (baseScanRequest = this.f150434z) != null) {
            o.d(baseScanRequest);
            if (baseScanRequest.f149324e) {
                return;
            }
        }
        TextView textView3 = this.f150417f;
        if (textView3 == null) {
            o.o("scanTips");
            throw null;
        }
        if (textView3.getVisibility() == 0) {
            TextView textView4 = this.f150417f;
            if (textView4 == null) {
                o.o("scanTips");
                throw null;
            }
            if ((textView4.getAlpha() == 1.0f) && z16) {
                return;
            }
        }
        TextView textView5 = this.f150417f;
        if (textView5 == null) {
            o.o("scanTips");
            throw null;
        }
        if (textView5.getVisibility() == 0 || z16) {
            h(true);
            TextView textView6 = this.f150417f;
            if (textView6 != null) {
                z2.a(textView6, z16 ? 0.0f : 1.0f, z16 ? 1.0f : 0.0f, 200L, new u1(this, z16));
            } else {
                o.o("scanTips");
                throw null;
            }
        }
    }

    public final void d() {
        this.f150424p = j1.d().o() == 6 || j1.d().o() == 4;
    }

    public void e(boolean z16) {
        m2.j("MicroMsg.ScanSharedMaskView", "onFlashStatusChanged show: %b, isTitleShowing: %b", Boolean.valueOf(z16), Boolean.valueOf(this.f150431w));
        if (this.f150432x != z16) {
            this.f150432x = z16;
            if (this.f150431w) {
                return;
            }
            c(!z16);
        }
    }

    public final void f() {
        Bitmap bitmap = this.f150426r;
        if (bitmap != null) {
            o.d(bitmap);
            if (bitmap.isRecycled()) {
                return;
            }
            Bitmap bitmap2 = this.f150426r;
            o.d(bitmap2);
            bitmap2.recycle();
            this.f150426r = null;
        }
    }

    public final void g(boolean z16) {
        BaseScanRequest baseScanRequest;
        if (!z16 || (baseScanRequest = this.f150434z) == null) {
            View view = this.f150420i;
            if (view == null) {
                o.o("galleryButton");
                throw null;
            }
            i = z16 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(i));
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanSharedMaskView", "showGalleryButton", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/scanner/ui/widget/ScanSharedMaskView", "showGalleryButton", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f150420i;
        if (view2 == null) {
            o.o("galleryButton");
            throw null;
        }
        o.d(baseScanRequest);
        if (!baseScanRequest.f149326g && z16) {
            i = 0;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(Integer.valueOf(i));
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanSharedMaskView", "showGalleryButton", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/scanner/ui/widget/ScanSharedMaskView", "showGalleryButton", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public ScannerFlashSwitcher getFlashSwitcherView() {
        ScannerFlashSwitcher scannerFlashSwitcher = this.f150419h;
        if (scannerFlashSwitcher != null) {
            return scannerFlashSwitcher;
        }
        o.o("flashSwitcher");
        throw null;
    }

    public View getGalleryButton() {
        View view = this.f150420i;
        if (view != null) {
            return view;
        }
        o.o("galleryButton");
        throw null;
    }

    public final int getGalleryIconBottomMarginDelta() {
        return this.galleryIconBottomMarginDelta;
    }

    public TextView getScanTipsView() {
        TextView textView = this.f150417f;
        if (textView != null) {
            return textView;
        }
        o.o("scanTips");
        throw null;
    }

    public TextView getScanTitleView() {
        TextView textView = this.f150416e;
        if (textView != null) {
            return textView;
        }
        o.o("scanTitle");
        throw null;
    }

    public final void h(boolean z16) {
        BaseScanRequest baseScanRequest;
        if (!this.D) {
            TextView textView = this.f150417f;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            } else {
                o.o("scanTips");
                throw null;
            }
        }
        if (!z16 || (baseScanRequest = this.f150434z) == null) {
            TextView textView2 = this.f150417f;
            if (textView2 != null) {
                textView2.setVisibility(z16 ? 0 : 8);
                return;
            } else {
                o.o("scanTips");
                throw null;
            }
        }
        TextView textView3 = this.f150417f;
        if (textView3 == null) {
            o.o("scanTips");
            throw null;
        }
        o.d(baseScanRequest);
        if (!baseScanRequest.f149324e && z16) {
            i = 0;
        }
        textView3.setVisibility(i);
    }

    public final void i(int i16) {
        if (this.f150424p) {
            g(true);
            TextView textView = this.f150417f;
            if (textView != null) {
                textView.setText(this.C);
                return;
            } else {
                o.o("scanTips");
                throw null;
            }
        }
        boolean z16 = false;
        if (!(i16 == 12)) {
            if (!(i16 == 3)) {
                if (m3.a(i16)) {
                    y yVar = this.f150422n;
                    if (yVar != null && ((BaseScanUI) yVar).f149852x0) {
                        z16 = true;
                    }
                    if (z16) {
                        TextView textView2 = this.f150417f;
                        if (textView2 != null) {
                            textView2.setText(R.string.i_p);
                            return;
                        } else {
                            o.o("scanTips");
                            throw null;
                        }
                    }
                }
                g(true);
                return;
            }
        }
        TextView textView3 = this.f150417f;
        if (textView3 == null) {
            o.o("scanTips");
            throw null;
        }
        textView3.setText(R.string.i_p);
        g(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(int r9) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.widget.ScanSharedMaskView.j(int):void");
    }

    public void setAnimateBackgroundView(boolean z16) {
        if (z16 && this.f150425q != null) {
            ((t0) t0.f344539d).g(new a2(this));
            return;
        }
        m2.e("MicroMsg.ScanSharedMaskView", "updateBackgroundBlurView not need show blurMaskView", null);
        ImageView imageView = this.f150421m;
        if (imageView == null) {
            o.o("blurMaskView");
            throw null;
        }
        imageView.setVisibility(8);
        f();
    }

    public final void setBottomExtraHeight(int i16) {
        this.f150433y = i16;
    }

    public void setFlashStatus(boolean z16) {
        this.f150432x = z16;
    }

    public final void setGalleryIconBottomMarginDelta(int i16) {
        this.galleryIconBottomMarginDelta = i16;
    }

    public void setOnFlashSwitcherClickListener(View.OnClickListener onClickListener) {
        o.g(onClickListener, "onClickListener");
        this.f150428t = onClickListener;
    }

    public void setOnGalleryClickListener(View.OnClickListener onClickListener) {
        o.g(onClickListener, "onClickListener");
        this.f150427s = onClickListener;
        View view = this.f150420i;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        } else {
            o.o("galleryButton");
            throw null;
        }
    }

    public void setScanRequest(BaseScanRequest baseScanRequest) {
        this.f150434z = baseScanRequest;
    }

    public void setScanTips(String str) {
        this.C = str == null ? "" : str;
        TextView textView = this.f150417f;
        if (textView != null) {
            textView.setText(str);
        } else {
            o.o("scanTips");
            throw null;
        }
    }

    public void setScanTitle(String str) {
        TextView textView = this.f150416e;
        if (textView != null) {
            textView.setText(str);
        } else {
            o.o("scanTitle");
            throw null;
        }
    }

    public void setScanToast(String str) {
        TextView textView = this.f150418g;
        if (textView != null) {
            textView.setText(str);
        } else {
            o.o("scanToast");
            throw null;
        }
    }

    public void setShowTips(boolean z16) {
        this.D = z16;
        TextView textView = this.f150417f;
        if (textView != null) {
            textView.setVisibility(z16 ? 0 : 8);
        } else {
            o.o("scanTips");
            throw null;
        }
    }

    public void setShowTitle(boolean z16) {
        this.A = z16;
    }

    public void setShowToast(boolean z16) {
        this.B = z16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanSharedMaskView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f150424p = true;
        this.A = true;
        this.C = "";
        this.D = true;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bph, this);
        View viewFindViewById = viewInflate.findViewById(R.id.che);
        o.f(viewFindViewById, "findViewById(...)");
        this.f150415d = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.f43003ma5);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f150416e = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.f43002ma4);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f150417f = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.ma6);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f150418g = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.cqc);
        o.f(viewFindViewById5, "findViewById(...)");
        View viewFindViewById6 = viewInflate.findViewById(R.id.mac);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f150419h = (ScannerFlashSwitcher) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.f43076mj5);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f150420i = viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.aal);
        o.f(viewFindViewById8, "findViewById(...)");
        this.f150421m = (ImageView) viewFindViewById8;
        View view = this.f150420i;
        if (view == null) {
            o.o("galleryButton");
            throw null;
        }
        view.setOnClickListener(new v1(this));
        ScannerFlashSwitcher scannerFlashSwitcher = this.f150419h;
        if (scannerFlashSwitcher == null) {
            o.o("flashSwitcher");
            throw null;
        }
        scannerFlashSwitcher.setOnClickListener(new w1(this));
        TextView textView = this.f150416e;
        if (textView == null) {
            o.o("scanTitle");
            throw null;
        }
        oj.o0(textView.getPaint(), 0.8f);
        d();
    }
}
