package com.tencent.mm.ui.chatting.gallery;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerViewContainer;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.base.WxImageView;
import com.tencent.mm.ui.widget.MMPinProgressBtn;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class ga {
    public TextView A;
    public ImageView B;
    public final MultiTouchImageView C;
    public final WxImageView D;
    public final FrameLayout E;

    /* renamed from: J */
    public long f188950J;
    public String K;

    /* renamed from: a */
    public final View f188951a;

    /* renamed from: b */
    public final n0 f188952b;

    /* renamed from: c */
    public int f188953c;

    /* renamed from: e */
    public RelativeLayout f188955e;

    /* renamed from: f */
    public com.tencent.mm.pluginsdk.ui.tools.w3 f188956f;

    /* renamed from: g */
    public ImageView f188957g;

    /* renamed from: h */
    public ImageView f188958h;

    /* renamed from: i */
    public MMPinProgressBtn f188959i;

    /* renamed from: j */
    public View f188960j;

    /* renamed from: k */
    public TextView f188961k;

    /* renamed from: l */
    public RelativeLayout f188962l;

    /* renamed from: m */
    public RelativeLayout f188963m;

    /* renamed from: n */
    public ImageView f188964n;

    /* renamed from: o */
    public ImageView f188965o;

    /* renamed from: p */
    public com.tencent.mm.pluginsdk.ui.tools.w3 f188966p;

    /* renamed from: q */
    public MMPinProgressBtn f188967q;

    /* renamed from: r */
    public TextView f188968r;

    /* renamed from: s */
    public RelativeLayout f188969s;

    /* renamed from: t */
    public TextView f188970t;

    /* renamed from: u */
    public LinearLayout f188971u;

    /* renamed from: v */
    public TextView f188972v;

    /* renamed from: w */
    public TextView f188973w;

    /* renamed from: x */
    public ImageView f188974x;

    /* renamed from: y */
    public final ProgressBar f188975y;

    /* renamed from: z */
    public LinearLayout f188976z;

    /* renamed from: d */
    public final HashMap f188954d = new HashMap();
    public int F = 0;
    public int G = 0;
    public int H = 0;
    public String I = "";

    public ga(n0 n0Var, View view, com.tencent.mm.storage.i8 i8Var) {
        this.f188951a = view;
        this.f188952b = n0Var;
        this.C = (MultiTouchImageView) view.findViewById(R.id.h88);
        WxImageView wxImageView = (WxImageView) view.findViewById(R.id.pr8);
        this.D = wxImageView;
        this.f188975y = (ProgressBar) view.findViewById(R.id.h9c);
        this.E = (FrameLayout) view.findViewById(R.id.tgi);
        if (wxImageView != null) {
            wxImageView.setForceTileFlag(be0.d.Tile);
        }
    }

    public ga a() {
        if (this.f188971u == null) {
            LinearLayout linearLayout = (LinearLayout) ((ViewStub) this.f188951a.findViewById(R.id.h9f)).inflate();
            this.f188971u = linearLayout;
            this.f188972v = (TextView) this.f188971u.findViewById(R.id.d4a);
            this.f188973w = (TextView) this.f188971u.findViewById(R.id.d49);
            this.f188974x = (ImageView) this.f188971u.findViewById(R.id.d4b);
        }
        return this;
    }

    public ga b() {
        if (this.f188976z == null) {
            LinearLayout linearLayout = (LinearLayout) ((ViewStub) this.f188951a.findViewById(R.id.h9d)).inflate();
            this.f188976z = linearLayout;
            this.B = (ImageView) linearLayout.findViewById(R.id.d3c);
            this.A = (TextView) this.f188976z.findViewById(R.id.d3d);
        }
        return this;
    }

    public ga c() {
        if (this.f188955e == null) {
            View view = this.f188951a;
            this.f188955e = (RelativeLayout) ((ViewStub) view.findViewById(R.id.mwo)).inflate();
            this.f188956f = com.tencent.mm.pluginsdk.ui.tools.i8.a(view.getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(13);
            this.f188955e.addView((View) this.f188956f, layoutParams);
            View view2 = (View) this.f188956f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder", "getSightView", "()Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder", "getSightView", "()Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById = this.f188955e.findViewById(R.id.ob5);
            this.f188960j = viewFindViewById;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder", "getSightView", "()Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder", "getSightView", "()Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f188961k = (TextView) this.f188955e.findViewById(R.id.mva);
            MMPinProgressBtn mMPinProgressBtn = (MMPinProgressBtn) this.f188955e.findViewById(R.id.mwj);
            this.f188959i = mMPinProgressBtn;
            mMPinProgressBtn.setVisibility(8);
            this.f188957g = (ImageView) this.f188955e.findViewById(R.id.mwk);
            this.f188958h = (ImageView) this.f188955e.findViewById(R.id.p11);
            this.f188956f.setVideoCallback(new z9(this));
            this.f188961k.setOnClickListener(new ba(this));
        }
        return this;
    }

    public ga d() {
        if (this.f188962l == null) {
            WxImageView wxImageView = this.D;
            if (wxImageView != null) {
                wxImageView.setVisibility(8);
            }
            MultiTouchImageView multiTouchImageView = this.C;
            if (multiTouchImageView != null) {
                multiTouchImageView.setVisibility(8);
            }
            View view = this.f188951a;
            RelativeLayout relativeLayout = (RelativeLayout) ((ViewStub) view.findViewById(R.id.p06)).inflate();
            this.f188962l = relativeLayout;
            this.f188963m = (RelativeLayout) relativeLayout.findViewById(R.id.p0_);
            this.f188964n = (ImageView) this.f188962l.findViewById(R.id.oz7);
            ImageView imageView = (ImageView) this.f188962l.findViewById(R.id.p10);
            this.f188965o = imageView;
            imageView.setOnClickListener(new ca(this));
            Context context = view.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            this.f188966p = new ThumbPlayerViewContainer(context, null, 0, 6, null);
            this.f188968r = (TextView) view.findViewById(R.id.cra);
            this.f188966p.setPlayProgressCallback(true);
            this.f188963m.addView((View) this.f188966p, 1, new RelativeLayout.LayoutParams(-1, -1));
            MMPinProgressBtn mMPinProgressBtn = (MMPinProgressBtn) this.f188962l.findViewById(R.id.oyq);
            this.f188967q = mMPinProgressBtn;
            mMPinProgressBtn.setVisibility(8);
            View view2 = (View) this.f188966p;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder", "getVideoView", "()Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder", "getVideoView", "()Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f188969s = (RelativeLayout) view.findViewById(R.id.oyy);
            this.f188970t = (TextView) view.findViewById(R.id.oyz);
            this.f188966p.setVideoCallback(new fa(this));
        }
        return this;
    }

    public void e(int i16, i1 i1Var, com.tencent.mm.storage.i8 i8Var) {
        this.f188953c = i16;
        View view = this.f188951a;
        f(view, 0);
        int iOrdinal = i1Var.ordinal();
        ProgressBar progressBar = this.f188975y;
        WxImageView wxImageView = this.D;
        MultiTouchImageView multiTouchImageView = this.C;
        if (iOrdinal == 0) {
            f(view, 8);
            f(this.f188962l, 8);
            f(this.f188955e, 8);
        } else if (iOrdinal == 1) {
            f(this.f188962l, 8);
            f(this.f188955e, 8);
        } else if (iOrdinal == 2) {
            d();
            float f16 = !nt0.s9.L(i8Var) ? 1.0f : nt0.s9.f314457e;
            this.f188964n.setScaleX(f16);
            this.f188964n.setScaleY(f16);
            ((View) this.f188966p).setScaleX(f16);
            ((View) this.f188966p).setScaleY(f16);
            f(this.f188962l, 0);
            f(this.f188955e, 8);
            if (this.f188955e != null) {
                f(this.f188957g, 8);
            }
        } else if (iOrdinal == 3) {
            c();
            f(this.f188962l, 8);
            f(this.f188955e, 0);
        } else if (iOrdinal == 5) {
            f(this.f188962l, 8);
            f(this.f188955e, 8);
            f(multiTouchImageView, 8);
            f(wxImageView, 8);
            f(this.f188971u, 8);
            f(this.f188976z, 8);
            f(progressBar, 8);
        }
        f(multiTouchImageView, 8);
        f(wxImageView, 8);
        f(this.f188971u, 8);
        f(this.f188976z, 8);
        f(progressBar, 8);
    }

    public void f(View view, int i16) {
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder", "setVisibility", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder", "setVisibility", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void g(boolean z16, float f16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryViewHolder", "%d switch video model isVideoPlay[%b] alpha[%f]", Integer.valueOf(hashCode()), Boolean.valueOf(z16), Float.valueOf(f16));
        if (!z16) {
            d();
            f((View) this.f188966p, 8);
            d();
            f(this.f188964n, 0);
            d();
            f(this.f188965o, 0);
            ((gb0.c) bv4.n0.c(gb0.c.class)).getClass();
            d();
            f(this.f188965o, 8);
            return;
        }
        d();
        View view = (View) this.f188966p;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder", "switchVideoModel", "(ZF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder", "switchVideoModel", "(ZF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        f(view, 0);
        if (f16 >= 1.0d) {
            d();
            f(this.f188964n, 8);
            d();
            f(this.f188965o, 8);
        }
    }
}
