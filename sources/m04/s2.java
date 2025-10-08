package m04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;

/* loaded from: classes.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsGroupDialog f301837d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(SnsGroupDialog snsGroupDialog) {
        super(0);
        this.f301837d = snsGroupDialog;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$layoutManager$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$layoutManager$2");
        WxLinearLayoutManager wxLinearLayoutManager = new WxLinearLayoutManager(this.f301837d.getContext());
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$layoutManager$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$layoutManager$2");
        return wxLinearLayoutManager;
    }
}
