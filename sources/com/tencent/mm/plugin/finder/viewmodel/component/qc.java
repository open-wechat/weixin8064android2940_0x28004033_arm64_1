package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public final class qc extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderObject f127501d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xc f127502e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc(FinderObject finderObject, xc xcVar) {
        super(1);
        this.f127501d = finderObject;
        this.f127502e = xcVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderObject finderObject;
        bc bcVar = this.f127502e.f128294n;
        if ((bcVar == null || (finderObject = bcVar.f125855a) == null || this.f127501d.getId() != finderObject.getId()) ? false : true) {
            this.f127502e.f128294n = null;
        }
        return oh5.f0.f319900a;
    }
}
