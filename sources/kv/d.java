package kv;

import cv.w0;
import di5.p;
import ev.n;
import ev.t;
import gv.v0;
import java.util.HashMap;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class d extends q implements p {

    /* renamed from: d */
    public final /* synthetic */ e f294182d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(2);
        this.f294182d = eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        boolean z16 = false;
        if (str != null) {
            if (str.length() > 0) {
                z16 = true;
            }
        }
        e eVar = this.f294182d;
        if (z16) {
            eVar.r().invoke(eVar.h(1, str));
        } else {
            HashMap map = new HashMap();
            map.put("sessionId", str2);
            if (w0.f206354l > 0) {
                v0 v0Var = (v0) eVar.f295323a;
                if (v0Var != null) {
                    c cVar = new c(eVar, map, str2);
                    t tVar = v0Var.f256342x;
                    tVar.getClass();
                    tVar.g("getBrandServiceJumpPaths", null, new n(cVar));
                }
            } else {
                eVar.r().invoke(eVar.l(map));
            }
        }
        return f0.f319900a;
    }
}
