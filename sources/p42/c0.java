package p42;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.tencent.mm.plugin.finder.extension.reddot.render.RenderView;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import wq4.o30;
import wq4.vc5;
import wq4.zc5;

/* loaded from: classes9.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f324218d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zc5 f324219e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RenderView f324220f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BitmapDrawable f324221g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WeakReference f324222h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f324223i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Bitmap f324224m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Rect f324225n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Rect f324226o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f324227p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(e0 e0Var, zc5 zc5Var, RenderView renderView, BitmapDrawable bitmapDrawable, WeakReference weakReference, long j16, Bitmap bitmap, Rect rect, Rect rect2, String str) {
        super(0);
        this.f324218d = e0Var;
        this.f324219e = zc5Var;
        this.f324220f = renderView;
        this.f324221g = bitmapDrawable;
        this.f324222h = weakReference;
        this.f324223i = j16;
        this.f324224m = bitmap;
        this.f324225n = rect;
        this.f324226o = rect2;
        this.f324227p = str;
    }

    @Override // di5.a
    public Object invoke() {
        o30 o30Var;
        vc5 vc5Var = this.f324219e.f415927f;
        int iC = this.f324218d.c((vc5Var == null || (o30Var = vc5Var.f412407d) == null) ? null : o30Var.f406217e, 0);
        RenderView renderView = this.f324220f;
        BitmapDrawable bitmapDrawable = this.f324221g;
        RenderView.d(renderView, bitmapDrawable, iC);
        WeakReference weakReference = this.f324222h;
        View view = (View) weakReference.get();
        if (view != null) {
            bitmapDrawable.setCallback(view);
        }
        bitmapDrawable.invalidateSelf();
        View view2 = (View) weakReference.get();
        if (view2 != null) {
            view2.invalidate();
        }
        m2.j(renderView.g(), "[asyncLoadIcon] token=" + this.f324223i + " resource=" + this.f324224m + " src=" + this.f324225n + " dst=" + this.f324226o + " drawable callback=" + bitmapDrawable.getCallback() + " TextView=" + weakReference.get() + "color=" + iC + " iconUrl=" + this.f324227p, null);
        return oh5.f0.f319900a;
    }
}
