package com.tencent.mm.feature.performance.adpf;

import java.util.List;

/* loaded from: classes10.dex */
public final class k1 extends o1 {

    /* renamed from: r, reason: collision with root package name */
    public final List f63493r;

    public k1() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.tencent.mm.feature.performance.adpf.o1, com.tencent.mm.feature.performance.adpf.x1
    public List d() {
        return this.f63493r;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(List<String> bindingUiList) {
        super("SchedPidFg", bindingUiList, IAdpfState.Companion.e(IAdpfState.STATE_FG));
        kotlin.jvm.internal.o.g(bindingUiList, "bindingUiList");
        this.f63493r = bindingUiList;
    }

    public /* synthetic */ k1(List list, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? ph5.p0.f327427d : list);
    }
}
