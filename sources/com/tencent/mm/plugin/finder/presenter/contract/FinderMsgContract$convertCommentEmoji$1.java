package com.tencent.mm.plugin.finder.presenter.contract;

import ah0.v;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.mmdata.rpt.FinderCommentResourceLoadingStruct;
import com.tencent.mm.plugin.report.service.g0;
import di5.p;
import kotlin.Metadata;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.q;
import oa.b;
import oh5.f0;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", b.SUCCESS, "", "time", "Loh5/f0;", "invoke", "(ZJ)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes13.dex */
final class FinderMsgContract$convertCommentEmoji$1 extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f115989d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f115990e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f115991f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0 f115992g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMsgContract$convertCommentEmoji$1(long j16, long j17, int i16, h0 h0Var) {
        super(2);
        this.f115989d = j16;
        this.f115990e = j17;
        this.f115991f = i16;
        this.f115992g = h0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        long jLongValue = ((Number) obj2).longValue();
        FinderCommentResourceLoadingStruct finderCommentResourceLoadingStruct = new FinderCommentResourceLoadingStruct();
        finderCommentResourceLoadingStruct.q(v.t(this.f115989d));
        finderCommentResourceLoadingStruct.p(v.t(this.f115990e));
        finderCommentResourceLoadingStruct.f53840f = this.f115991f;
        finderCommentResourceLoadingStruct.f53841g = !zBooleanValue ? 1L : 0L;
        finderCommentResourceLoadingStruct.f53842h = jLongValue;
        finderCommentResourceLoadingStruct.f53845k = finderCommentResourceLoadingStruct.b("EmoticonMd5", ((IEmojiInfo) this.f115992g.f292782d).getMd5(), true);
        finderCommentResourceLoadingStruct.k();
        g0.INSTANCE.idkeyStat(2091L, zBooleanValue ? 0L : 1L, 1L, false);
        return f0.f319900a;
    }
}
