package ap2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z f8582d;

    /* renamed from: e */
    public final /* synthetic */ int f8583e;

    public y(z zVar, int i16) {
        this.f8582d = zVar;
        this.f8583e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/vote/adapter/FinderLiveAnchorVoteHistoryAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f8582d;
        di5.l lVar = zVar.f8585e;
        if (lVar != null) {
            Object obj = zVar.f8584d.get(this.f8583e);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            lVar.invoke(obj);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/vote/adapter/FinderLiveAnchorVoteHistoryAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
