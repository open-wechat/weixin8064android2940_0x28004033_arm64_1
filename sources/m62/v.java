package m62;

import com.tencent.mm.sdk.platformtools.m2;
import gl.m4;
import java.util.Vector;
import s00.u0;

/* loaded from: classes7.dex */
public final class v implements u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m4 f302879a;

    public v(m4 m4Var) {
        this.f302879a = m4Var;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) {
        dd2.v vVarB;
        x xVar = x.f302881a;
        m2.j("Finder.FinderLiveTipsBarDataEventReceiver", "checkAndInsert callback, " + ah0.v.t(j16) + ", status:" + i16 + ", sourceType:" + this.f302879a.field_sourceType, null);
        if (i16 != 1 || (vVarB = x.b(x.f302881a)) == null) {
            return;
        }
        m4 item = this.f302879a;
        kotlin.jvm.internal.o.g(item, "item");
        boolean zInsert = vVarB.insert(item);
        if (zInsert) {
            Vector vector = dd2.v.f210268g;
            synchronized (vector) {
                ah0.v.b0(vector, new dd2.s(item));
                vector.add(item);
            }
        }
        m2.j("Finder.FinderLiveTipsBarStorage", "insertLiveTipsBar " + item.field_hostRoomId + ", " + ah0.v.t(item.field_liveId) + " result:" + zInsert, null);
        zq.g.b(wb5.f.class, new dd2.t(item));
        String field_hostRoomId = item.field_hostRoomId;
        kotlin.jvm.internal.o.f(field_hostRoomId, "field_hostRoomId");
        vVarB.R0(field_hostRoomId);
    }
}
