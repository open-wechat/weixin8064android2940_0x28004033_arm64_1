package m04;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog;

/* loaded from: classes.dex */
public final class n2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsGroupDialog f301797d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(SnsGroupDialog snsGroupDialog) {
        super(0);
        this.f301797d = snsGroupDialog;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$emptyContainer$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$emptyContainer$2");
        View view = this.f301797d.f341335i;
        LinearLayout linearLayout = view != null ? (LinearLayout) view.findViewById(R.id.n8q) : null;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$emptyContainer$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$emptyContainer$2");
        return linearLayout;
    }
}
