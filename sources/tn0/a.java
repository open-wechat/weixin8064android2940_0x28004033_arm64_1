package tn0;

import com.tencent.mm.sdk.platformtools.x8;
import dm.g;
import java.util.Map;
import rn0.h;
import rn0.q;

/* loaded from: classes7.dex */
public final class a extends h {

    /* renamed from: b, reason: collision with root package name */
    public boolean f365969b;

    @Override // rn0.h
    public h a() {
        a aVar = new a();
        aVar.f365969b = this.f365969b;
        return aVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q qVar, String str, g gVar, int i16, int i17) {
        if (sb6 != null) {
            sb6.append("<secretmsg>");
            sb6.append("<issecretmsg>");
            sb6.append(this.f365969b ? 1 : 0);
            sb6.append("</issecretmsg>");
            sb6.append("</secretmsg>");
        }
    }

    @Override // rn0.h
    public void d(Map map, q qVar) {
        this.f365969b = x8.O(map != null ? (String) map.get(".msg.appmsg.secretmsg.issecretmsg") : null, 0) == 1;
    }
}
