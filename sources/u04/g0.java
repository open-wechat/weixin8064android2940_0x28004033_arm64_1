package u04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.r4;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes4.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i0 f368828d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(i0 i0Var) {
        super(0);
        this.f368828d = i0Var;
    }

    @Override // di5.a
    public Object invoke() throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDraftPc$draftMMKV$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDraftPc$draftMMKV$2");
        SnsMethodCalculate.markStartTimeMs("access$getUin", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDraftPc");
        i0 i0Var = this.f368828d;
        i0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getUin", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDraftPc");
        int iIntValue = ((Number) ((oh5.n) i0Var.f368832n).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getUin", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDraftPc");
        SnsMethodCalculate.markEndTimeMs("access$getUin", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDraftPc");
        r4 r4VarE = r4.E("sns_draft_mmkv", iIntValue, 1);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDraftPc$draftMMKV$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDraftPc$draftMMKV$2");
        return r4VarE;
    }
}
