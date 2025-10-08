package hw3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f265482d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f265483e;

    public i(p pVar, i1 i1Var) {
        this.f265483e = pVar;
        this.f265482d = i1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/controller/HalfSubscribeController$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("HalfSubscribeController", "mmBottomSheet tryHide click", null);
        p pVar = this.f265483e;
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
        pVar.f265500a = false;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
        x3.h(new h(this));
        ie0.a.h(this, "com/tencent/mm/plugin/sns/controller/HalfSubscribeController$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$2");
    }
}
