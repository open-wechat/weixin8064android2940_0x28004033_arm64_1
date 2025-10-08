package s42;

import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.alpha.view.FinderFeedEnableAlphaLinearLayout;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.List;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.o;
import o32.g;
import oh5.n;

/* loaded from: classes2.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f351766d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f351767e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f351768f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f351769g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c0 f351770h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f351771i;

    public c(e eVar, View view, View view2, List list, c0 c0Var, List list2) {
        this.f351766d = eVar;
        this.f351767e = view;
        this.f351768f = view2;
        this.f351769g = list;
        this.f351770h = c0Var;
        this.f351771i = list2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        e eVar = this.f351766d;
        View view = this.f351767e;
        Rect rectE3 = eVar.E3(view);
        if (o.b(view, this.f351768f)) {
            rectE3.top += (int) eVar.getContext().getResources().getDimension(R.dimen.f36506cn);
        }
        eVar.F3(rectE3, "enableAlphaViewList");
        List<Rect> list = this.f351769g;
        if (list != null) {
            for (Rect rect : list) {
                s0 s0Var = eVar.f351774d;
                View view2 = s0Var != null ? s0Var.itemView : null;
                a20 a20Var = a20.f118939a;
                if (((Boolean) ((g) ((n) a20.Q7).getValue()).p()).booleanValue() && view2 != null) {
                    if (((Boolean) a20Var.G().p()).booleanValue()) {
                        z16 = true;
                    } else {
                        String str = z.f182616a;
                        z16 = false;
                    }
                    if (z16) {
                        if (view2 instanceof ViewGroup) {
                            View viewFindViewWithTag = view2.findViewWithTag("rect_overlay");
                            if (!(viewFindViewWithTag instanceof View)) {
                                viewFindViewWithTag = null;
                            }
                            if (viewFindViewWithTag != null) {
                                ((ViewGroup) view2).removeView(viewFindViewWithTag);
                            }
                            ViewGroup viewGroup = (ViewGroup) view2;
                            a aVar = new a(rect, view2, viewGroup.getContext());
                            aVar.setTag("rect_overlay");
                            aVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                            viewGroup.addView(aVar);
                            aVar.invalidate();
                            m2.j("FinderFeedAlphaManagerUIC", "drawRect: added overlay view to ViewGroup for rect drawing", null);
                        } else {
                            m2.s("FinderFeedAlphaManagerUIC", "drawRect: view is not ViewGroup, cannot add overlay", null);
                        }
                    }
                }
                if (rectE3.left < rect.right && rectE3.right > rect.left && rectE3.top < rect.bottom && rectE3.bottom > rect.top) {
                    c0 c0Var = this.f351770h;
                    if (!c0Var.f292771d && view.getVisibility() == 0) {
                        c0Var.f292771d = true;
                        for (KeyEvent.Callback callback : this.f351771i) {
                            o.e(callback, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.alpha.IFeedEnableAlpha");
                            f fVar = (f) callback;
                            FinderFeedEnableAlphaLinearLayout finderFeedEnableAlphaLinearLayout = (FinderFeedEnableAlphaLinearLayout) fVar;
                            finderFeedEnableAlphaLinearLayout.setAlpha(0.2f);
                            finderFeedEnableAlphaLinearLayout.f100415f = 0.2f;
                            fVar.setAlphaClickable(false);
                        }
                    }
                }
            }
        }
    }
}
