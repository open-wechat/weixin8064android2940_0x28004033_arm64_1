package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import di5.r;
import gl.dd;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\n\u00a2\u0006\u0004\b\b\u0010\t"}, d2 = {"", "errType", "errCode", "", "errMsg", "Lwq4/mt0;", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "Loh5/f0;", "invoke", "(IILjava/lang/String;Lwq4/mt0;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderMsgOperateVM$onReplyInter$2 extends q implements r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMsgOperateVM f116068d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dd f116069e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMsgOperateVM$onReplyInter$2(FinderMsgOperateVM finderMsgOperateVM, dd ddVar) {
        super(4);
        this.f116068d = finderMsgOperateVM;
        this.f116069e = ddVar;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        FinderMsgOperateVM.a(this.f116068d, ((Number) obj).intValue(), ((Number) obj2).intValue(), (String) obj3, this.f116069e);
        return f0.f319900a;
    }
}
