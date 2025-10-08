package tv0;

import bv4.n0;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import pa0.m4;
import vj.k9;
import wq4.a96;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public class v implements u {

    /* renamed from: a */
    public a96 f367136a = new a96();

    public static String b(TimeLineObject timeLineObject) {
        r50 r50Var;
        LinkedList linkedList;
        String str = null;
        q84 q84Var = (timeLineObject == null || (r50Var = timeLineObject.ContentObj) == null || (linkedList = r50Var.f408750h) == null || linkedList.size() <= 0) ? null : (q84) timeLineObject.ContentObj.f408750h.get(0);
        if (q84Var != null && !x8.K0(q84Var.f408102g)) {
            str = q84Var.f408102g;
        }
        return (x8.K0(str) || str.startsWith("http")) ? str : "";
    }

    @Override // tv0.u
    public String a() {
        k9 k9Var = (k9) n0.c(k9.class);
        a96 shareObj = this.f367136a;
        ((m4) k9Var).getClass();
        kotlin.jvm.internal.o.g(shareObj, "shareObj");
        return r74.g.a(shareObj);
    }
}
