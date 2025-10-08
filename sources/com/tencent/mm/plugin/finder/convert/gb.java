package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes2.dex */
public final class gb extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y42.t f97848d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(y42.t tVar) {
        super(1);
        this.f97848d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderJumpInfo it = (FinderJumpInfo) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(this.f97848d.f429711g.contains(Integer.valueOf(it.hashCode())));
    }
}
