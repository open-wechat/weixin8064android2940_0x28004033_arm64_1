package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.xd0;

/* loaded from: classes4.dex */
public final class ig implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsEcsShareTailView f158822d;

    /* renamed from: e */
    public final /* synthetic */ xd0 f158823e;

    /* renamed from: f */
    public final /* synthetic */ String f158824f;

    /* renamed from: g */
    public final /* synthetic */ long f158825g;

    public ig(SnsEcsShareTailView snsEcsShareTailView, xd0 xd0Var, String str, long j16) {
        this.f158822d = snsEcsShareTailView;
        this.f158823e = xd0Var;
        this.f158824f = str;
        this.f158825g = j16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsEcsShareTailView$bindEcsShareInfo$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsEcsShareTailView$bindEcsShareInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xd0 xd0Var = this.f158823e;
        String str = this.f158824f;
        long j16 = this.f158825g;
        int i16 = SnsEcsShareTailView.f157391f;
        SnsMethodCalculate.markStartTimeMs("access$processClick", "com.tencent.mm.plugin.sns.ui.SnsEcsShareTailView");
        SnsEcsShareTailView snsEcsShareTailView = this.f158822d;
        snsEcsShareTailView.getClass();
        SnsMethodCalculate.markStartTimeMs("processClick", "com.tencent.mm.plugin.sns.ui.SnsEcsShareTailView");
        ox.o1 o1Var = (ox.o1) bv4.n0.c(ox.o1.class);
        Context context = snsEcsShareTailView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((nx.l) o1Var).Sa(context, xd0Var, str, 1, j16);
        SnsMethodCalculate.markEndTimeMs("processClick", "com.tencent.mm.plugin.sns.ui.SnsEcsShareTailView");
        SnsMethodCalculate.markEndTimeMs("access$processClick", "com.tencent.mm.plugin.sns.ui.SnsEcsShareTailView");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsEcsShareTailView$bindEcsShareInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsEcsShareTailView$bindEcsShareInfo$1");
    }
}
