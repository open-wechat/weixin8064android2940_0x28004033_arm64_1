package ej2;

import aw0.m2;
import gb0.e1;
import hb0.n0;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes12.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f221784d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f221785e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f221786f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f221787g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(b0 b0Var, String str, boolean z16, String str2) {
        super(0);
        this.f221784d = b0Var;
        this.f221785e = str;
        this.f221786f = z16;
        this.f221787g = str2;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = this.f221784d;
        HashMap map = b0Var.f221745c;
        String mediaId = this.f221785e;
        dj2.m mVar = (dj2.m) map.remove(mediaId);
        boolean z16 = this.f221786f;
        if (mVar == null) {
            if (z16) {
                ((e1) ((n0) bv4.n0.c(n0.class))).getClass();
                m2.ga().g(mediaId, null);
                ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ga(mediaId);
            }
            return (dj2.m) ph5.n0.X((LinkedList) b0Var.g("cancelWaitingTask", new u(b0Var, mediaId)));
        }
        String str = b0Var.f221749g;
        String str2 = this.f221787g;
        if (!z16 && kotlin.jvm.internal.o.b(mediaId, b0Var.f221747e)) {
            StringBuilder sb6 = new StringBuilder("[cancel] ");
            sb6.append(str2);
            sb6.append(" is not ignore Playing[");
            kotlin.jvm.internal.o.g(mediaId, "mediaId");
            if (mediaId.length() == 0) {
                mediaId = "";
            } else if (mediaId.length() > 13) {
                int length = mediaId.length();
                mediaId = mediaId.substring(13, length <= 24 ? length : 24);
                kotlin.jvm.internal.o.f(mediaId, "substring(...)");
            }
            sb6.append(mediaId);
            sb6.append("], but you plan to cancel it. just return");
            com.tencent.mm.sdk.platformtools.m2.s(str, sb6.toString(), null);
            return mVar;
        }
        if (((na0.z) ((oa0.s) bv4.n0.c(oa0.s.class))).ma()) {
            ((na0.z) ((oa0.s) bv4.n0.c(oa0.s.class))).ga().i(mediaId, new r(b0Var, str2, mediaId));
        } else {
            ((e1) ((n0) bv4.n0.c(n0.class))).getClass();
            m2.ga().g(mediaId, null);
            ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ga(mediaId);
        }
        StringBuilder sb7 = new StringBuilder("[cancel] ");
        sb7.append(str2);
        sb7.append(" [");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        if (mediaId.length() == 0) {
            mediaId = "";
        } else if (mediaId.length() > 13) {
            int length2 = mediaId.length();
            mediaId = mediaId.substring(13, length2 <= 24 ? length2 : 24);
            kotlin.jvm.internal.o.f(mediaId, "substring(...)");
        }
        sb7.append(mediaId);
        sb7.append("] from loadingMap, isIgnorePlaying=");
        sb7.append(z16);
        sb7.append(" focusedMediaId=");
        sb7.append(b0Var.f221747e);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
        return mVar;
    }
}
