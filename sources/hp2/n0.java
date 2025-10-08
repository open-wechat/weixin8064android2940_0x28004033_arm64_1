package hp2;

import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.sdk.platformtools.m2;
import f12.o2;
import fk2.k2;
import java.util.LinkedList;
import wq4.c40;
import wq4.wa6;

/* loaded from: classes2.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p0 f264198d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(p0 p0Var) {
        super(0);
        this.f264198d = p0Var;
    }

    @Override // di5.a
    public Object invoke() {
        c40 c40Var;
        LinkedList linkedList;
        wa6 wa6Var;
        String str;
        LinkedList linkedList2;
        wa6 wa6Var2;
        LinkedList linkedList3;
        p0 p0Var = this.f264198d;
        c40 c40Var2 = p0Var.B;
        if ((c40Var2 == null || (linkedList3 = c40Var2.f396126d) == null || linkedList3.size() != 1) ? false : true) {
            c40 c40Var3 = p0Var.B;
            if (((c40Var3 == null || (linkedList2 = c40Var3.f396126d) == null || (wa6Var2 = (wa6) ph5.n0.X(linkedList2)) == null || wa6Var2.f413245e != 2) ? false : true) && (c40Var = p0Var.B) != null && (linkedList = c40Var.f396126d) != null && (wa6Var = (wa6) ph5.n0.X(linkedList)) != null && (str = wa6Var.f413244d) != null) {
                k2 k2Var = k2.f230402a;
                String strFa = ((o2) ((jb0.v) bv4.n0.c(jb0.v.class))).Fa(str);
                m2.j("Finder.FinderPostReportLogic", "setColorSpace ".concat(strFa), null);
                FinderFeedReportObject finderFeedReportObject = k2.f230403b;
                if (finderFeedReportObject != null) {
                    finderFeedReportObject.setOriginColorSpace(strFa);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
