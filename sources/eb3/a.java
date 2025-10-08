package eb3;

import android.util.Range;
import android.view.View;
import com.tencent.mm.plugin.mv.ui.widget.MvTracksEditView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n f220069d;

    public a(n nVar) {
        this.f220069d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/free/MusicMvFlexPreviewTrackUIC$initBgTrackView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n nVar = this.f220069d;
        Set setKeySet = nVar.f220125q.keySet();
        kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
        String string = Arrays.toString(setKeySet.toArray(new Integer[0]));
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m2.j("MicroMsg.Mv.MusicMvPreviewTrackUIC", "user clicked cancel button\uff0crevert: ".concat(string), null);
        nVar.f220123o = -1;
        if (!nVar.f220125q.isEmpty()) {
            Set<Map.Entry> setEntrySet = nVar.f220125q.entrySet();
            kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
            for (Map.Entry entry : setEntrySet) {
                MvTracksEditView mvTracksEditView = nVar.f220115d;
                if (mvTracksEditView == null) {
                    kotlin.jvm.internal.o.o("tracksEditView");
                    throw null;
                }
                Object key = entry.getKey();
                kotlin.jvm.internal.o.f(key, "<get-key>(...)");
                int iIntValue = ((Number) key).intValue();
                Object lower = ((Range) entry.getValue()).getLower();
                kotlin.jvm.internal.o.f(lower, "getLower(...)");
                long jLongValue = ((Number) lower).longValue();
                Object upper = ((Range) entry.getValue()).getUpper();
                kotlin.jvm.internal.o.f(upper, "getUpper(...)");
                long jLongValue2 = ((Number) upper).longValue();
                int i16 = MvTracksEditView.F;
                mvTracksEditView.d(iIntValue, jLongValue, jLongValue2, true);
            }
        }
        n.B3(nVar);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/free/MusicMvFlexPreviewTrackUIC$initBgTrackView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
