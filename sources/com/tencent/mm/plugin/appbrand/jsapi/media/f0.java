package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.plugin.appbrand.jsapi.media.GetSightParamsIPCTask;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes8.dex */
public final class f0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ r0 f76951a;

    /* renamed from: b */
    public final /* synthetic */ kotlin.jvm.internal.c0 f76952b;

    public f0(r0 r0Var, kotlin.jvm.internal.c0 c0Var) {
        this.f76951a = r0Var;
        this.f76952b = c0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        r0 r0Var = this.f76951a;
        int i16 = r0Var.f77178d;
        i7[] i7VarArr = i7.f77030e;
        int i17 = 2;
        if (i16 == 2) {
            i17 = 1;
        } else if (i16 != 1) {
            i17 = 0;
        }
        Object objB = com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new GetSightParamsIPCTask.TaskParams(i17, r0Var.f77180f, r0Var.f77177c == g7.f76977f.h()), GetSightParamsIPCTask.class);
        kotlin.jvm.internal.o.f(objB, "invokeSync(...)");
        SightParams sightParams = (SightParams) objB;
        sightParams.f140025r = false;
        sightParams.f140026s = true;
        if (!this.f76952b.f292771d) {
            String strL = vj0.b.L();
            if (!com.tencent.mm.vfs.w6.k(strL)) {
                com.tencent.mm.vfs.w6.v(strL);
            }
            sightParams.f140017g = vj0.b.L() + sightParams.f140019i + ".mp4";
            sightParams.f140020m = vj0.b.L() + sightParams.f140019i + ResourcesUtils.JPG;
        }
        return sightParams;
    }
}
