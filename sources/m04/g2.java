package m04;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog;
import java.util.ArrayList;
import oz2.i5;

/* loaded from: classes.dex */
public final class g2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f301720d;

    /* renamed from: e */
    public final /* synthetic */ SnsGroupDialog f301721e;

    /* renamed from: f */
    public final /* synthetic */ int f301722f;

    public g2(View view, long j16, SnsGroupDialog snsGroupDialog, int i16) {
        this.f301720d = view;
        this.f301721e = snsGroupDialog;
        this.f301722f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$adapter$2$1$onBindViewHolder$$inlined$setThrottleOnClickListener$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/sheet/SnsGroupDialog$adapter$2$1$onBindViewHolder$$inlined$setThrottleOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f301720d;
        view2.setClickable(false);
        view2.postDelayed(new f2(view2), 1000L);
        SnsGroupDialog snsGroupDialog = this.f301721e;
        t0 t0VarA = ((s0) SnsGroupDialog.C(snsGroupDialog).get(this.f301722f)).a();
        if (t0VarA != null) {
            SnsMethodCalculate.markStartTimeMs("getId", "com.tencent.mm.plugin.sns.ui.sheet.LabelInfo");
            SnsMethodCalculate.markEndTimeMs("getId", "com.tencent.mm.plugin.sns.ui.sheet.LabelInfo");
            string = Integer.valueOf(t0VarA.f301839a).toString();
        } else {
            string = null;
        }
        SnsMethodCalculate.markStartTimeMs("access$showLabelDetailDialog", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        SnsMethodCalculate.markStartTimeMs("showLabelDetailDialog", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        if (string == null) {
            SnsMethodCalculate.markEndTimeMs("showLabelDetailDialog", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGroupDialog", "showLabelDetailDialog:".concat(string), null);
            e40.j jVar = (e40.j) bv4.n0.c(e40.j.class);
            Context context = snsGroupDialog.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((d40.k) jVar).getClass();
            new i5(context, string).show();
            SnsMethodCalculate.markEndTimeMs("showLabelDetailDialog", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        }
        SnsMethodCalculate.markEndTimeMs("access$showLabelDetailDialog", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/sheet/SnsGroupDialog$adapter$2$1$onBindViewHolder$$inlined$setThrottleOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$adapter$2$1$onBindViewHolder$$inlined$setThrottleOnClickListener$1");
    }
}
