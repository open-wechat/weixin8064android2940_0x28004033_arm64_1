package com.tencent.mm.magicbrush.plugin.scl.jsapi.touch;

import bv4.n0;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nk0.u;
import nk0.x;
import nk0.z;
import oh5.f0;
import s65.a1;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/magicbrush/plugin/scl/jsapi/touch/d;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/magicbrush/plugin/scl/jsapi/touch/MBJsApiSetGestureRects$IPCData;", "Lcom/tencent/mm/magicbrush/plugin/scl/jsapi/touch/MBJsApiSetGestureRects$IPCCallback;", "<init>", "()V", "mb-plugin-scl-impl_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes3.dex */
final class d implements j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        f0 f0Var;
        MBJsApiSetGestureRects$IPCData mBJsApiSetGestureRects$IPCData = (MBJsApiSetGestureRects$IPCData) obj;
        if (mBJsApiSetGestureRects$IPCData != null) {
            z zVar = (z) ((ok0.r) n0.c(ok0.r.class));
            String str = mBJsApiSetGestureRects$IPCData.f64661d;
            x xVarDa = zVar.da(str);
            if (xVarDa != null) {
                String viewId = str + '-' + mBJsApiSetGestureRects$IPCData.f64662e;
                c cVar = new c(rVar);
                o.g(viewId, "viewId");
                String rects = mBJsApiSetGestureRects$IPCData.f64663f;
                o.g(rects, "rects");
                a1.f(new u(viewId, rects, xVarDa, cVar));
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                if (rVar != null) {
                    rVar.a(new MBJsApiSetGestureRects$IPCCallback(-1L, "frameSet not found!"));
                }
                m2.e("MicroMsg.MBJsApiSetGestureRects", "frameSet not found!", null);
            }
        }
    }
}
