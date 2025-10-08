package xh1;

import android.graphics.Point;
import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.finder.viewmodel.component.og;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class g implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ View f423739d;

    /* renamed from: e */
    public final /* synthetic */ Point f423740e;

    /* renamed from: f */
    public final /* synthetic */ k f423741f;

    /* renamed from: g */
    public final /* synthetic */ Point f423742g;

    /* renamed from: h */
    public final /* synthetic */ boolean f423743h;

    /* renamed from: i */
    public final /* synthetic */ k75.a f423744i;

    /* renamed from: m */
    public final /* synthetic */ wt.y f423745m;

    /* renamed from: n */
    public final /* synthetic */ yh1.b f423746n;

    /* renamed from: o */
    public final /* synthetic */ int f423747o;

    public g(View view, Point point, k kVar, Point point2, boolean z16, k75.a aVar, wt.y yVar, yh1.b bVar, int i16) {
        this.f423739d = view;
        this.f423740e = point;
        this.f423741f = kVar;
        this.f423742g = point2;
        this.f423743h = z16;
        this.f423744i = aVar;
        this.f423745m = yVar;
        this.f423746n = bVar;
        this.f423747o = i16;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        View view = this.f423739d;
        if (view.getWidth() <= 0 || view.getHeight() <= 0) {
            return;
        }
        view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        Point point = this.f423742g;
        k kVar = this.f423741f;
        Point pointG = this.f423740e;
        if (pointG == null) {
            pointG = kVar.g(view, point, this.f423743h);
        }
        m2.j("MicroMsg.FloatBallPageAnimationHelper", "handlePageAnimation contentView.width: %s, floatBallPosition: %s", Integer.valueOf(view.getWidth()), pointG);
        if (pointG == null || pointG.x == -1 || pointG.y == -1) {
            m2.e("MicroMsg.FloatBallPageAnimationHelper", "handlePageAnimation floatBallPosition invalid", null);
            kVar.j(this.f423744i);
            return;
        }
        wt.y yVar = this.f423745m;
        yVar.f416983f = pointG;
        yVar.f416982e = point;
        yh1.b bVar = this.f423746n;
        yVar.f416989l = bVar != null ? bVar.a() : false;
        if (bVar != null) {
            yh1.a aVar = (yh1.a) bVar;
            aVar.getClass();
            if (aVar instanceof og) {
                View view2 = this.f423739d;
                view2.post(new e(this.f423741f, this.f423747o, view2, this.f423745m, this.f423744i));
                return;
            }
        }
        ah0.v.V(new f(this.f423741f, this.f423747o, this.f423739d, this.f423745m, this.f423744i));
    }
}
