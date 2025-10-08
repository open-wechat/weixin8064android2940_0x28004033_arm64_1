package com.tencent.mm.plugin.finder.presenter.contract;

import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import sf2.j5;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lsf2/j5;", "it", "", "invoke", "(Lsf2/j5;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class FinderSelfHistoryContract$PlayHistoryViewCallback$handleDelete$2$3$onModifyResult$1 extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j5 f116340d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderSelfHistoryContract$PlayHistoryViewCallback$handleDelete$2$3$onModifyResult$1(j5 j5Var) {
        super(1);
        this.f116340d = j5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j5 it = (j5) obj;
        o.g(it, "it");
        return Boolean.valueOf(it.getItemId() == this.f116340d.getItemId());
    }
}
