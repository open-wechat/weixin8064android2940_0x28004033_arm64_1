package a80;

import bv4.n0;
import java.io.IOException;
import kotlin.jvm.internal.o;
import mh3.z;
import oh3.g2;

/* loaded from: classes7.dex */
public final class j {

    /* renamed from: a */
    public static final /* synthetic */ j f1540a = new j();

    public final String a(xn4.h dataItem, long j16, long j17, String msgTalker, int i16) {
        o.g(dataItem, "dataItem");
        o.g(msgTalker, "msgTalker");
        return ((z) ((k) n0.c(k.class))).Na(dataItem, msgTalker, j16, j17, i16);
    }

    public final String b(xn4.h dataItem, long j16, long j17, String msgTalker, int i16) throws IOException {
        o.g(dataItem, "dataItem");
        o.g(msgTalker, "msgTalker");
        ((z) ((k) n0.c(k.class))).getClass();
        String strG = g2.G(dataItem.getString(dataItem.f329097d + 3), msgTalker, j16, j17, i16);
        o.f(strG, "getThumbPath(...)");
        return strG;
    }
}
