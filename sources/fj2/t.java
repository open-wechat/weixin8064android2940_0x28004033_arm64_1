package fj2;

import aw0.m2;
import gb0.e1;
import hb0.n0;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes12.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f229776d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f229777e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f229778f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f229779g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(g0 g0Var, String str, boolean z16, String str2) {
        super(0);
        this.f229776d = g0Var;
        this.f229777e = str;
        this.f229778f = z16;
        this.f229779g = str2;
    }

    @Override // di5.a
    public Object invoke() {
        g0 g0Var = this.f229776d;
        HashMap map = g0Var.f229739d;
        String mediaId = this.f229777e;
        dj2.m mVar = (dj2.m) map.remove(mediaId);
        LinkedList linkedList = g0Var.f229740e;
        String str = g0Var.f229743h;
        String str2 = this.f229779g;
        boolean z16 = this.f229778f;
        if (mVar == null) {
            if (z16) {
                ((e1) ((n0) bv4.n0.c(n0.class))).getClass();
                m2.ga().g(mediaId, null);
                ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ga(mediaId);
            }
            mVar = (dj2.m) ph5.n0.X((LinkedList) g0Var.j("cancelWaitingTask", new v(g0Var, mediaId)));
            StringBuilder sb6 = new StringBuilder("[cancel] ");
            sb6.append(str2);
            sb6.append(" [");
            sb6.append(mVar);
            sb6.append("] ");
            sb6.append(mVar != null ? Long.valueOf(mVar.W1) : null);
            sb6.append(" from waitingList waiting:");
            sb6.append(linkedList.size());
            sb6.append('.');
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        } else if (z16 || !kotlin.jvm.internal.o.b(mediaId, g0Var.f229741f)) {
            ((na0.z) ((oa0.s) bv4.n0.c(oa0.s.class))).ga().i(mediaId, new s(g0Var, str2, mVar, mediaId));
            com.tencent.mm.sdk.platformtools.m2.j(str, "[cancel] " + str2 + " [" + mVar + "] from loadingMap, " + z16 + ' ' + mVar.W1 + " waiting:" + linkedList.size(), null);
        } else {
            StringBuilder sb7 = new StringBuilder("[cancel] ");
            sb7.append(str2);
            sb7.append(" [");
            sb7.append(mVar);
            sb7.append("] is not ignore Playing[");
            kotlin.jvm.internal.o.g(mediaId, "mediaId");
            if (mediaId.length() == 0) {
                mediaId = "";
            } else if (mediaId.length() > 13) {
                int length = mediaId.length();
                if (length > 24) {
                    length = 24;
                }
                mediaId = mediaId.substring(13, length);
                kotlin.jvm.internal.o.f(mediaId, "substring(...)");
            }
            sb7.append(mediaId);
            sb7.append("], but you plan to cancel it. just return");
            com.tencent.mm.sdk.platformtools.m2.s(str, sb7.toString(), null);
        }
        return mVar;
    }
}
