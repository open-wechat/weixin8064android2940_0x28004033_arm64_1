package v35;

import bv4.n0;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.f2;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;

/* loaded from: classes7.dex */
public final class b extends a {
    @Override // v35.l
    public int h() {
        int i16 = u35.a.f369701g;
        return u35.a.f369705n;
    }

    @Override // v35.l
    public List i(nx4.c context, nx4.p talkerInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(talkerInfo, "talkerInfo");
        f2 f2VarA = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a();
        String str = talkerInfo.f315289a;
        e2 e2VarG0 = f2VarA.G0(str);
        if (!context.f315264l.hasDestory && e2VarG0 != null) {
            boolean z16 = true;
            if (!d3.h4(str) ? e2VarG0.G0() != 2 : (e2VarG0.G0() & 1) != 1) {
                z16 = false;
            }
            int iYa = z16 ? ((nm.j) ((nm.i) n0.c(nm.i.class))).ya(str, 0L) : 0;
            if (iYa > 0) {
                LinkedList linkedList = new LinkedList();
                linkedList.add(new u35.b(iYa));
                return linkedList;
            }
        }
        return null;
    }

    @Override // v35.l
    public t35.c l(int i16, nx4.c ui6, com.tencent.mm.ui.tipsbar.d tipsBarContext) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(tipsBarContext, "tipsBarContext");
        return new t35.f(ui6, tipsBarContext, this);
    }
}
