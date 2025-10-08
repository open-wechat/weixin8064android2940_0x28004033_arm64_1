package com.tencent.mm.magicbrush.plugin.scl.jsapi.touch;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class e implements r {

    /* renamed from: d */
    public final /* synthetic */ f f64665d;

    public e(f fVar) {
        this.f64665d = fVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        MBJsApiSetGestureRects$IPCCallback mBJsApiSetGestureRects$IPCCallback = (MBJsApiSetGestureRects$IPCCallback) obj;
        long j16 = mBJsApiSetGestureRects$IPCCallback.f64659d;
        f fVar = this.f64665d;
        if (j16 == 0) {
            m2.j("MicroMsg.MBJsApiSetGestureRects", "ipc ret ok", null);
            fVar.r().invoke(fVar.k());
            return;
        }
        StringBuilder sb6 = new StringBuilder("ipc ret: errCode ");
        long j17 = mBJsApiSetGestureRects$IPCCallback.f64659d;
        sb6.append(j17);
        sb6.append(", errMsg ");
        String str = mBJsApiSetGestureRects$IPCCallback.f64660e;
        sb6.append(str);
        m2.e("MicroMsg.MBJsApiSetGestureRects", sb6.toString(), null);
        fVar.r().invoke(fVar.h((int) j17, str));
    }
}
