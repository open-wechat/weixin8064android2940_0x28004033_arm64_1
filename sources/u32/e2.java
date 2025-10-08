package u32;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.mmdata.rpt.FinderCommentResourceLoadingStruct;

/* loaded from: classes13.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ sf2.y0 f369326d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(sf2.y0 y0Var) {
        super(2);
        this.f369326d = y0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        long jLongValue = ((Number) obj2).longValue();
        FinderCommentResourceLoadingStruct finderCommentResourceLoadingStruct = new FinderCommentResourceLoadingStruct();
        sf2.y0 y0Var = this.f369326d;
        finderCommentResourceLoadingStruct.q(ah0.v.t(y0Var.f355659d.field_feedId));
        finderCommentResourceLoadingStruct.p(ah0.v.t(y0Var.f355659d.y0()));
        finderCommentResourceLoadingStruct.f53840f = 1L;
        finderCommentResourceLoadingStruct.f53841g = !zBooleanValue ? 1L : 0L;
        finderCommentResourceLoadingStruct.f53842h = jLongValue;
        IEmojiInfo iEmojiInfo = y0Var.f355670r;
        finderCommentResourceLoadingStruct.f53845k = finderCommentResourceLoadingStruct.b("EmoticonMd5", iEmojiInfo != null ? iEmojiInfo.getMd5() : null, true);
        finderCommentResourceLoadingStruct.k();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(2091L, zBooleanValue ? 0L : 1L, 1L, false);
        return oh5.f0.f319900a;
    }
}
