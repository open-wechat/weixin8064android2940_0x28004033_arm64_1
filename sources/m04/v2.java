package m04;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog;

/* loaded from: classes.dex */
public final class v2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsGroupDialog f301859d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(SnsGroupDialog snsGroupDialog) {
        super(0);
        this.f301859d = snsGroupDialog;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$titleView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$titleView$2");
        View view = this.f301859d.f341335i;
        TextView textView = view != null ? (TextView) view.findViewById(R.id.odf) : null;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$titleView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$titleView$2");
        return textView;
    }
}
