package d15;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import g4.a1;
import g4.o1;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f207537d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f207538e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f207539f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f207540g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f207541h;

    public r(View view, v vVar, FrameLayout frameLayout, View view2, i iVar) {
        this.f207537d = view;
        this.f207538e = vVar;
        this.f207539f = frameLayout;
        this.f207540g = view2;
        this.f207541h = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f207537d;
        view.animate().setListener(null);
        view.animate().setUpdateListener(null);
        StringBuilder sb6 = new StringBuilder("do Animation, withEndAction done, params: ");
        v vVar = this.f207538e;
        sb6.append(vVar.f207550a);
        m2.j("ViewFluentPerformer", sb6.toString(), null);
        FrameLayout frameLayout = this.f207539f;
        i iVar = this.f207541h;
        View view2 = this.f207540g;
        v vVar2 = this.f207538e;
        WeakHashMap weakHashMap = o1.f235921a;
        if (a1.b(frameLayout)) {
            frameLayout.addOnAttachStateChangeListener(new q(frameLayout, iVar, view2, frameLayout, vVar2));
        } else {
            Context context = view2.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            iVar.a(context, view2, frameLayout, vVar2);
        }
        g gVar = vVar.f207550a;
        boolean z16 = gVar.f207502x;
        View view3 = this.f207540g;
        if (z16) {
            o oVar = new o(vVar);
            gVar.getClass();
            view3.postDelayed(oVar, 0L);
        } else {
            long j16 = gVar.f207496r;
            if (j16 > 0) {
                view3.postDelayed(new p(vVar), j16);
            }
        }
    }
}
