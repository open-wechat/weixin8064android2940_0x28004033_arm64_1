package com.tencent.mm.plugin.finder.view;

import android.view.View;
import com.tencent.mm.plugin.finder.convert.Cdo;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class wd implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderMentionTitleView f125255d;

    public wd(FinderMentionTitleView finderMentionTitleView) {
        this.f125255d = finderMentionTitleView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderMentionTitleView$updateData$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        jo joVar = this.f125255d.getCom.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String();
        if (joVar != null) {
            kotlin.jvm.internal.o.d(view);
            com.tencent.mm.plugin.finder.convert.ao aoVar = (com.tencent.mm.plugin.finder.convert.ao) joVar;
            Cdo.p(aoVar.f97383a, view, aoVar.f97384b, aoVar.f97385c.f355358d);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderMentionTitleView$updateData$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
