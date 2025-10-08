package g72;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import kotlinx.coroutines.flow.g3;
import ph5.c0;

/* loaded from: classes9.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f236553d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f236554e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f236555f;

    public i(w wVar, int i16, l lVar) {
        this.f236553d = wVar;
        this.f236554e = i16;
        this.f236555f = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/ktv/LiveKtvVoiceSettingPanel$mReverberationAdapter$2$1$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f236553d;
        Iterator it = wVar.R().iterator();
        int i16 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            int i17 = this.f236554e;
            if (!zHasNext) {
                Object obj = wVar.R().get(i17);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                ((g3) ((ae2.e) wVar.H.a(ae2.e.class)).f2605p).i(((b) obj).f236540a);
                this.f236555f.notifyDataSetChanged();
                ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/ktv/LiveKtvVoiceSettingPanel$mReverberationAdapter$2$1$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            Object next = it.next();
            int i18 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            ((b) next).f236541b = i16 == i17;
            i16 = i18;
        }
    }
}
