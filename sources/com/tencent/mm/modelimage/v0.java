package com.tencent.mm.modelimage;

import com.tencent.mm.storage.i8;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class v0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f67088d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x0 f67089e;

    public v0(i8 i8Var, x0 x0Var) {
        this.f67088d = i8Var;
        this.f67089e = x0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        k30.h hVar = (k30.h) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgUpload.ImgServiceKt", "triggerNextImgSend " + this.f67088d.getMsgId() + ' ' + hVar.f285962a, null);
        if (hVar.f285962a != k30.i.f285973n) {
            r0 r0Var = this.f67089e.f67097a;
            r0Var.getClass();
            rg0.j1.i();
            rg0.j1.e().j(new r0$$a(r0Var));
        }
        return oh5.f0.f319900a;
    }
}
