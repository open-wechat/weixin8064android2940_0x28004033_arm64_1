package com.tencent.mm.plugin.appbrand.page;

import com.tencent.mm.appbrand.commonjni.buffer.BufferUtilsJNI;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;

/* loaded from: classes8.dex */
public final class kb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f81717d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f81718e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb(lb lbVar, String str) {
        super(0);
        this.f81717d = lbVar;
        this.f81718e = str;
    }

    @Override // di5.a
    public Object invoke() {
        ICommLibReader iCommLibReaderZ = ((h7) this.f81717d.f81748b.F()).z();
        return BufferUtilsJNI.createBufferHolderFromFileDescriptor(iCommLibReaderZ != null ? iCommLibReaderZ.K0(this.f81718e) : null);
    }
}
