package eb3;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;

/* loaded from: classes9.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f220070d;

    public b(n nVar) {
        this.f220070d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/free/MusicMvFlexPreviewTrackUIC$initBgTrackView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n nVar = this.f220070d;
        Set setKeySet = nVar.f220125q.keySet();
        kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
        String string = Arrays.toString(setKeySet.toArray(new Integer[0]));
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m2.j("MicroMsg.Mv.MusicMvPreviewTrackUIC", "user clicked complete button, indexes=".concat(string), null);
        if (nVar.f220123o != -1) {
            nVar.f220124p = true;
        }
        nVar.f220123o = -1;
        n.B3(nVar);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/free/MusicMvFlexPreviewTrackUIC$initBgTrackView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
