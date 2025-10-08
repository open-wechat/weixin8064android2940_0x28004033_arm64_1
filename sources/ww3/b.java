package ww3;

import android.app.Dialog;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f417785d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f417786e;

    public b(Dialog dialog, View view) {
        this.f417785d = dialog;
        this.f417786e = view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.lucky.ui.SnsLuckyCommentAlertUI$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/lucky/ui/SnsLuckyCommentAlertUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.SnsLuckyCommentAlertUI", "showTipsDialog onClick", null);
        Dialog dialog = this.f417785d;
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
        View view2 = this.f417786e;
        if (view2 != null) {
            view2.performClick();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/lucky/ui/SnsLuckyCommentAlertUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.lucky.ui.SnsLuckyCommentAlertUI$2");
    }
}
