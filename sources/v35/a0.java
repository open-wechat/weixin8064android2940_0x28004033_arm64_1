package v35;

import java.util.LinkedList;
import java.util.List;
import nt0.kc;

/* loaded from: classes7.dex */
public final class a0 extends a {

    /* renamed from: f, reason: collision with root package name */
    public u35.l f378073f;

    /* renamed from: g, reason: collision with root package name */
    public final Runnable f378074g = new z(this);

    @Override // v35.l
    public int h() {
        int i16 = u35.a.f369701g;
        return u35.a.f369711t;
    }

    @Override // v35.l
    public List i(nx4.c context, nx4.p talkerInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(talkerInfo, "talkerInfo");
        long jC = kc.c();
        u35.l lVar = this.f378073f;
        if (lVar != null) {
            long j16 = lVar.f369729x - jC;
            if (j16 > 0 && j16 < 5000) {
                LinkedList linkedList = new LinkedList();
                linkedList.add(lVar);
                return linkedList;
            }
            this.f378073f = null;
        }
        return null;
    }

    @Override // v35.l
    public t35.c l(int i16, nx4.c ui6, com.tencent.mm.ui.tipsbar.d tipsBarContext) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(tipsBarContext, "tipsBarContext");
        return new t35.a0(ui6, tipsBarContext, this);
    }
}
