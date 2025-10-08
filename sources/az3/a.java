package az3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$$i;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.span.u;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class a implements u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f10467a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f10468b;

    public a(String str, View view) {
        this.f10467a = str;
        this.f10468b = view;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.u
    public final void a(String str) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper$dealSpanText$1");
        StringBuilder sb6 = new StringBuilder("click again ");
        String str2 = this.f10467a;
        sb6.append(str2);
        m2.j("MicroMsg.ImproveSnsSecurityPassFooterHelper", sb6.toString(), null);
        c.a(c.f10471a, str2);
        View view = this.f10468b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/component/footer/ImproveSnsSecurityPassFooterHelper$dealSpanText$1", "onClick", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/improve/component/footer/ImproveSnsSecurityPassFooterHelper$dealSpanText$1", "onClick", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markStartTimeMs("access$getClickCallback$p", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
        e eVar = c.f10473c;
        SnsMethodCalculate.markEndTimeMs("access$getClickCallback$p", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
        if (eVar != null) {
            SnsCommentDetailUI$$i snsCommentDetailUI$$i = (SnsCommentDetailUI$$i) eVar;
            int i16 = SnsCommentDetailUI.C2;
            SnsCommentDetailUI snsCommentDetailUI = snsCommentDetailUI$$i.f157184a;
            snsCommentDetailUI.getClass();
            SnsMethodCalculate.markStartTimeMs("lambda$setSecurityPassTipsView$5", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            snsCommentDetailUI.E7(snsCommentDetailUI$$i.f157185b);
            SnsMethodCalculate.markEndTimeMs("lambda$setSecurityPassTipsView$5", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper$dealSpanText$1");
    }
}
