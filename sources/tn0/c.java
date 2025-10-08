package tn0;

import com.tencent.mm.sdk.platformtools.x8;
import dm.g;
import java.util.Map;
import rn0.h;
import rn0.q;

/* loaded from: classes7.dex */
public final class c extends h {

    /* renamed from: b, reason: collision with root package name */
    public int f365972b;

    @Override // rn0.h
    public h a() {
        c cVar = new c();
        cVar.f365972b = this.f365972b;
        return cVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q qVar, String str, g gVar, int i16, int i17) {
        if (sb6 != null) {
            sb6.append("<opensdk_share_is_modified>" + this.f365972b + "</opensdk_share_is_modified>");
        }
    }

    @Override // rn0.h
    public void d(Map map, q qVar) {
        this.f365972b = x8.O(map != null ? (String) map.get(".msg.appmsg.opensdk_share_is_modified") : null, 0);
    }
}
