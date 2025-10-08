package p43;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.media.image.SwitchableImageContainer;
import com.tencent.mm.plugin.media.view.gesture.PreviewGestureContainer;
import com.tencent.mm.ui.base.MultiTouchImageView;
import d15.x;
import hl.w0;
import hl.x0;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class n extends l43.e implements j, j53.d, q43.k, o {

    /* renamed from: o, reason: collision with root package name */
    public final l43.p f324374o;

    /* renamed from: p, reason: collision with root package name */
    public x0 f324375p;

    /* renamed from: q, reason: collision with root package name */
    public w0 f324376q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f324377r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f324378s;

    /* renamed from: t, reason: collision with root package name */
    public q43.c f324379t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(l43.p apiCenter) {
        super(apiCenter, "MediaGallery.ImagePreviewLayer");
        kotlin.jvm.internal.o.g(apiCenter, "apiCenter");
        this.f324374o = apiCenter;
        this.f324377r = oh5.h.a(new k(this));
        this.f324378s = oh5.h.a(new m(this));
    }

    @Override // l43.e, l43.l
    public void B() {
        l43.k kVar;
        String strF;
        z43.a aVar;
        this.f295707n = true;
        L();
        z43.a aVar2 = (z43.a) D(z43.a.class);
        if (aVar2 != null) {
            aVar2.F1(new l(this));
        }
        l43.r rVar = this.f295706m;
        if (rVar == null || (kVar = rVar.f295711a) == null || (strF = kVar.f()) == null || !this.f295707n || (aVar = (z43.a) D(z43.a.class)) == null) {
            return;
        }
        aVar.w2(strF);
    }

    @Override // l43.e, l43.n
    public l43.p C() {
        return this.f324374o;
    }

    @Override // l43.e
    public View E(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e_2, (ViewGroup) null);
        this.f324375p = new x0(viewInflate);
        kotlin.jvm.internal.o.f(viewInflate, "getInflateRootView(...)");
        return viewInflate;
    }

    public final void M(String failMsg) {
        kotlin.jvm.internal.o.g(failMsg, "failMsg");
        x0 x0Var = this.f324375p;
        TextView textView = null;
        if (x0Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        if (x0Var.f263045f == null) {
            x0Var.f263045f = (ProgressBar) x0Var.f263040a.findViewById(R.id.h9c);
        }
        x0Var.f263045f.setVisibility(8);
        x0 x0Var2 = this.f324375p;
        if (x0Var2 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        x0Var2.a().setVisibility(8);
        w0 w0Var = this.f324376q;
        View view = w0Var != null ? w0Var.f263025a : null;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            View view2 = view;
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/media/image/ImagePreviewLayer", "onLoadFailed", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/media/image/ImagePreviewLayer", "onLoadFailed", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        w0 w0Var2 = this.f324376q;
        if (w0Var2 != null) {
            if (w0Var2.f263027c == null) {
                w0Var2.f263027c = (ImageView) w0Var2.f263025a.findViewById(R.id.d3c);
            }
            ImageView imageView = w0Var2.f263027c;
            if (imageView != null) {
                imageView.setImageResource(R.raw.image_download_fail_icon);
            }
        }
        w0 w0Var3 = this.f324376q;
        if (w0Var3 != null) {
            if (w0Var3.f263026b == null) {
                w0Var3.f263026b = (TextView) w0Var3.f263025a.findViewById(R.id.d3d);
            }
            textView = w0Var3.f263026b;
        }
        if (textView == null) {
            return;
        }
        textView.setText(failMsg);
    }

    public final void N(boolean z16) {
        float height;
        x0 x0Var = this.f324375p;
        Boolean boolValueOf = null;
        if (x0Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        MultiTouchImageView multiTouchImageViewB = x0Var.b();
        kotlin.jvm.internal.o.f(multiTouchImageViewB, "getNormalImage(...)");
        PreviewGestureContainer previewGestureContainer = (PreviewGestureContainer) ((oh5.n) this.f324377r).getValue();
        kotlin.jvm.internal.o.f(previewGestureContainer, "<get-gestureContainer>(...)");
        SwitchableImageContainer switchableImageContainer = (SwitchableImageContainer) ((oh5.n) this.f324378s).getValue();
        kotlin.jvm.internal.o.f(switchableImageContainer, "<get-switchableImage>(...)");
        int imageWidth = multiTouchImageViewB.getImageWidth();
        int imageHeight = multiTouchImageViewB.getImageHeight();
        MultiTouchImageView multiTouchImageView = switchableImageContainer.f139786d;
        if (multiTouchImageView != null && !Float.isNaN(multiTouchImageView.f186058q) && !Float.isInfinite(multiTouchImageView.f186058q)) {
            boolValueOf = Boolean.valueOf(multiTouchImageView.G);
        }
        boolean zBooleanValue = boolValueOf == null ? false : boolValueOf.booleanValue();
        float width = 1.0f;
        if (imageWidth <= 0 || imageHeight <= 0) {
            previewGestureContainer.setLongVertical(zBooleanValue);
            previewGestureContainer.M(switchableImageContainer, 1.0f, 1.0f, false);
            K("resetGesture default, isLongVerticalImage=" + zBooleanValue, new Object[0]);
            return;
        }
        float f16 = imageHeight / imageWidth;
        boolean z17 = f16 > 2.2f || zBooleanValue;
        K("resetGesture removeListener containerWH: " + switchableImageContainer.getWidth() + '-' + switchableImageContainer.getHeight() + ", contentWH: " + imageWidth + '-' + imageHeight + ", isScreenVertical: " + z16 + " imageRatio:" + f16 + " isLongVertical: " + z17, new Object[0]);
        if (z16 || z17) {
            height = switchableImageContainer.getHeight() / (switchableImageContainer.getWidth() * f16);
        } else {
            width = switchableImageContainer.getWidth() / (switchableImageContainer.getHeight() / f16);
            height = 1.0f;
        }
        previewGestureContainer.setLongVertical(z17);
        previewGestureContainer.M(switchableImageContainer, width, height, true);
    }

    public void O() {
        l43.k kVar;
        z43.b bVar;
        x0 x0Var = this.f324375p;
        if (x0Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        MultiTouchImageView multiTouchImageViewB = x0Var.b();
        kotlin.jvm.internal.o.f(multiTouchImageViewB, "getNormalImage(...)");
        l43.r rVar = this.f295706m;
        if (rVar == null || (kVar = rVar.f295711a) == null || (bVar = (z43.b) D(z43.b.class)) == null) {
            return;
        }
        Bitmap bitmapB = x.b(multiTouchImageViewB);
        z43.g gVar = (z43.g) bVar;
        z43.a aVar = (z43.a) gVar.J3(z43.a.class);
        if (aVar != null) {
            aVar.X1(kVar, bitmapB, gVar);
        }
    }

    @Override // l43.e, l43.l
    public void b(l43.r bindContext) {
        l43.k kVar;
        q43.e eVar;
        kotlin.jvm.internal.o.g(bindContext, "bindContext");
        super.b(bindContext);
        this.f295705i = bindContext.f295712b;
        l43.r rVar = this.f295706m;
        if (rVar == null || (kVar = rVar.f295711a) == null || (eVar = (q43.e) D(q43.e.class)) == null) {
            return;
        }
        eVar.G2(kVar, this);
    }

    @Override // q43.k
    public void c(q43.j state, q43.f param) {
        z43.a aVar;
        l43.k kVar;
        l43.k kVar2;
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(param, "param");
        l43.r rVar = this.f295706m;
        String id6 = null;
        String id7 = (rVar == null || (kVar2 = rVar.f295711a) == null) ? null : kVar2.getId();
        String str = param.f333064b;
        if (!kotlin.jvm.internal.o.b(str, id7)) {
            StringBuilder sb6 = new StringBuilder("onStateChanged apply abort. callback id: ");
            sb6.append(str);
            sb6.append(", bind id: ");
            l43.r rVar2 = this.f295706m;
            if (rVar2 != null && (kVar = rVar2.f295711a) != null) {
                id6 = kVar.getId();
            }
            sb6.append(id6);
            J(sb6.toString(), new Object[0]);
            return;
        }
        K("onImageStateChanged: id:" + str + " path:" + param.c() + ", state: " + state.name(), new Object[0]);
        int iOrdinal = state.ordinal();
        if (iOrdinal == 1) {
            x0 x0Var = this.f324375p;
            if (x0Var == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            if (x0Var.f263045f == null) {
                x0Var.f263045f = (ProgressBar) x0Var.f263040a.findViewById(R.id.h9c);
            }
            x0Var.f263045f.setVisibility(0);
            return;
        }
        if (iOrdinal == 2) {
            x0 x0Var2 = this.f324375p;
            if (x0Var2 == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            if (x0Var2.f263045f == null) {
                x0Var2.f263045f = (ProgressBar) x0Var2.f263040a.findViewById(R.id.h9c);
            }
            x0Var2.f263045f.setVisibility(0);
            return;
        }
        oh5.g gVar = this.f324378s;
        if (iOrdinal == 3) {
            x0 x0Var3 = this.f324375p;
            if (x0Var3 == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            if (x0Var3.f263045f == null) {
                x0Var3.f263045f = (ProgressBar) x0Var3.f263040a.findViewById(R.id.h9c);
            }
            x0Var3.f263045f.setVisibility(8);
            ((SwitchableImageContainer) ((oh5.n) gVar).getValue()).e(param);
            L();
            K("onImageParserSuccess, start preScan: " + param.c(), new Object[0]);
            String strC = param.c();
            if (this.f295707n && (aVar = (z43.a) D(z43.a.class)) != null) {
                aVar.w2(strC);
                return;
            }
            return;
        }
        if (iOrdinal == 4) {
            String string = F().getString(R.string.g09);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            M(string);
        } else {
            if (iOrdinal != 5) {
                String string2 = F().getString(R.string.fjg);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                M(string2);
                return;
            }
            x0 x0Var4 = this.f324375p;
            if (x0Var4 == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            if (x0Var4.f263045f == null) {
                x0Var4.f263045f = (ProgressBar) x0Var4.f263040a.findViewById(R.id.h9c);
            }
            x0Var4.f263045f.setVisibility(8);
            ((SwitchableImageContainer) ((oh5.n) gVar).getValue()).e(param);
            L();
        }
    }

    @Override // l43.e, l43.l
    public void h() {
        this.f295707n = false;
        L();
    }

    @Override // j53.d
    public void j(MotionEvent e16) {
        l43.k kVar;
        a53.m mVar;
        kotlin.jvm.internal.o.g(e16, "e");
        l43.r rVar = this.f295706m;
        if (rVar == null || (kVar = rVar.f295711a) == null || (mVar = (a53.m) D(a53.m.class)) == null) {
            return;
        }
        mVar.L(kVar, this.f324374o);
    }

    @Override // l43.l
    public j53.b k() {
        x0 x0Var = this.f324375p;
        if (x0Var != null) {
            return x0Var.a();
        }
        kotlin.jvm.internal.o.o("rootVB");
        throw null;
    }

    @Override // l43.e, p43.o
    public void q(int i16, int i17) {
        K("onImageParserSuccess, width: " + i16 + " height: " + i17, new Object[0]);
        L();
    }

    @Override // p43.o
    public void r(q43.f param) {
        kotlin.jvm.internal.o.g(param, "param");
        String string = F().getString(R.string.fjg);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        M(string);
    }

    @Override // l43.e, l43.l
    public void recycle() {
        super.recycle();
        q43.c cVar = this.f324379t;
        if (cVar != null) {
            cVar.recycle();
        }
    }

    @Override // l43.e, l43.l
    public void s(View parentView) {
        kotlin.jvm.internal.o.g(parentView, "parentView");
        super.s(parentView);
        if (this.f324376q == null) {
            x0 x0Var = this.f324375p;
            if (x0Var == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            if (x0Var.f263043d == null) {
                x0Var.f263043d = (ViewStub) x0Var.f263040a.findViewById(R.id.h9d);
            }
            this.f324376q = new w0(((ViewStub) x0Var.f263043d.findViewById(R.id.h9d)).inflate());
        }
        q43.d dVar = (q43.d) D(q43.d.class);
        this.f324379t = dVar != null ? dVar.create() : null;
        w0 w0Var = this.f324376q;
        View view = w0Var != null ? w0Var.f263025a : null;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/media/image/ImagePreviewLayer", "attach", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/media/image/ImagePreviewLayer", "attach", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        x0 x0Var2 = this.f324375p;
        if (x0Var2 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        if (x0Var2.f263041b == null) {
            x0Var2.f263041b = (SwitchableImageContainer) x0Var2.f263040a.findViewById(R.id.tyx);
        }
        SwitchableImageContainer switchableImageContainer = x0Var2.f263041b;
        switchableImageContainer.setInnerLoader(this.f324379t);
        switchableImageContainer.d();
        switchableImageContainer.setListener(this);
        x0 x0Var3 = this.f324375p;
        if (x0Var3 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        PreviewGestureContainer previewGestureContainerA = x0Var3.a();
        previewGestureContainerA.setEnableTouch(false);
        previewGestureContainerA.setHasBorder(false);
        previewGestureContainerA.setEnableOverScroll(false);
        previewGestureContainerA.setBackgroundColor(previewGestureContainerA.getContext().getResources().getColor(android.R.color.transparent));
        previewGestureContainerA.setGestureListener(this);
    }

    @Override // l43.e, h53.c
    public void u() {
        K("onVerticalUIApply", new Object[0]);
        N(true);
    }

    @Override // l43.e, h53.c
    public void v() {
        K("onHorizontalUIApply", new Object[0]);
        N(false);
    }

    @Override // j53.d
    public void x(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        l43.o oVar = (l43.o) f(l43.o.class);
        if (oVar != null) {
            oVar.i();
        }
    }
}
