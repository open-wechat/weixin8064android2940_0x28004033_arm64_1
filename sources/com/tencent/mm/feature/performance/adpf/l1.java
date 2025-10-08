package com.tencent.mm.feature.performance.adpf;

import java.util.List;

/* loaded from: classes10.dex */
public final class l1 extends o1 {

    /* renamed from: r, reason: collision with root package name */
    public final List f63500r;

    public l1() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.tencent.mm.feature.performance.adpf.o1, com.tencent.mm.feature.performance.adpf.x1
    public List d() {
        return this.f63500r;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(List<String> bindingUiList) {
        super("SchedUidFg", bindingUiList, IAdpfState.Companion.e(IAdpfState.STATE_COMPOSITE_FG));
        kotlin.jvm.internal.o.g(bindingUiList, "bindingUiList");
        this.f63500r = bindingUiList;
    }

    public /* synthetic */ l1(List list, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? ph5.p0.f327427d : list);
    }
}
