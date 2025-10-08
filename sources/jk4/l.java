package jk4;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f280735d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f280736e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f280737f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f280738g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f280739h;

    public l(n nVar, c cVar, int i16, ViewGroup viewGroup, String str) {
        this.f280735d = nVar;
        this.f280736e = cVar;
        this.f280737f = i16;
        this.f280738g = viewGroup;
        this.f280739h = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n nVar = this.f280735d;
        boolean z16 = nVar.f280746f;
        int i16 = this.f280737f;
        c cVar = this.f280736e;
        if (z16) {
            nVar.K3(3210, cVar, Integer.valueOf(i16));
            nVar.I3(cVar, i16);
            n.M3(nVar, false, 1, null);
        } else {
            nVar.K3(3004, cVar, Integer.valueOf(i16));
            Context context = this.f280738g.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            c1 c1VarA = zVar.a((AppCompatActivity) context).a(i0.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            ((i0) c1VarA).P3(65, this.f280739h, cVar.f280683c, ph5.q0.f327432d);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
