package t62;

import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.ra;
import f12.d1;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import r62.u;
import tb2.e;
import wq4.ku1;
import yc2.p0;
import zd2.v0;

/* loaded from: classes3.dex */
public final class b extends u {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e liveContext) {
        super(liveContext);
        o.g(liveContext, "liveContext");
    }

    @Override // r62.u
    public void d(LinkedList msgList) {
        o.g(msgList, "msgList");
        Iterator it = msgList.iterator();
        int integer = 0;
        while (it.hasNext()) {
            ku1 ku1Var = (ku1) it.next();
            int integer2 = ku1Var.getInteger(3);
            e eVar = this.f342855a;
            if (integer2 == 10007) {
                integer = ku1Var.getInteger(3);
                ((v0) eVar.a(v0.class)).f444226u = false;
                ((v0) eVar.a(v0.class)).f444238w = ku1Var.getString(2);
            } else if (integer2 == 10008) {
                integer = ku1Var.getInteger(3);
                ((v0) eVar.a(v0.class)).f444226u = true;
                ((v0) eVar.a(v0.class)).f444238w = null;
            }
        }
        if (integer == 10007) {
            ((d1) ((ra) n0.c(ra.class))).getClass();
            ((p0) n0.c(p0.class)).F++;
        }
        m2.j("MMFinder.LiveMsgSlice", "updateLiveMsg commentType:" + integer, null);
    }

    @Override // r62.u
    public int[] f() {
        return new int[]{10008, CdnLogic.kMediaTypeFavoriteBigFile};
    }
}
