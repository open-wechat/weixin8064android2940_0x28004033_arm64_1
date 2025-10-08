package m04;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog;

/* loaded from: classes.dex */
public final class t2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsGroupDialog f301846d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(SnsGroupDialog snsGroupDialog) {
        super(0);
        this.f301846d = snsGroupDialog;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$progress$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$progress$2");
        View view = this.f301846d.f341335i;
        View viewFindViewById = view != null ? view.findViewById(R.id.n8t) : null;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$progress$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$progress$2");
        return viewFindViewById;
    }
}
