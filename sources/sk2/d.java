package sk2;

import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class d implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ e f356948d;

    /* renamed from: e */
    public final /* synthetic */ View f356949e;

    public d(e eVar, View view) {
        this.f356948d = eVar;
        this.f356949e = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        e eVar = this.f356948d;
        eVar.getClass();
        View layout = this.f356949e;
        kotlin.jvm.internal.o.g(layout, "layout");
        if (!eVar.f356980f) {
            int height = layout.getHeight();
            eVar.f356955v = height;
            if (height == 0) {
                eVar.f356955v = layout.getMeasuredHeight();
            }
            m2.j(eVar.f356951r, "bottomHeight=" + eVar.f356955v, null);
            int iB = eVar.f356955v;
            if (iB <= 0) {
                iB = is4.a.b(eVar.getContext(), 170);
            }
            eVar.L3(iB, 260L);
            eVar.f356980f = true;
            layout.removeCallbacks(eVar.f356953t);
            eVar.f356953t = new c(eVar);
            a20 a20Var = a20.f118939a;
            layout.postDelayed(eVar.f356953t, ((Number) ((o32.g) ((oh5.n) a20.B2).getValue()).p()).longValue());
        }
        ViewTreeObserver viewTreeObserver = layout.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(eVar.f356954u);
        }
    }
}
