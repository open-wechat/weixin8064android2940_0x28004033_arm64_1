package v35;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import gl.m4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;
import nt0.s1;
import ph5.d0;
import ph5.p0;
import v52.u0;

/* loaded from: classes7.dex */
public final class k extends a {

    /* renamed from: h */
    public static final ArrayList f378087h = new ArrayList();

    /* renamed from: f */
    public final ArrayList f378088f = new ArrayList();

    /* renamed from: g */
    public final j f378089g = new j(this);

    @Override // v35.l
    public int h() {
        int i16 = u35.a.f369701g;
        return u35.a.f369706o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // v35.l
    public List i(nx4.c context, nx4.p talkerInfo) {
        p0 p0Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(talkerInfo, "talkerInfo");
        String hostRoomId = talkerInfo.f315289a;
        this.f378088f.clear();
        ArrayList arrayList = this.f378088f;
        dd2.v vVarAa = ((u0) ((zb5.c0) n0.c(zb5.c0.class))).aa();
        if (vVarAa != null) {
            kotlin.jvm.internal.o.g(hostRoomId, "hostRoomId");
            LinkedList<m4> linkedList = new LinkedList();
            Vector vector = dd2.v.f210268g;
            synchronized (vector) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = vector.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (kotlin.jvm.internal.o.b(((m4) next).field_hostRoomId, hostRoomId)) {
                        arrayList2.add(next);
                    }
                }
                linkedList.addAll(ph5.n0.D0(arrayList2, new dd2.r()));
            }
            ((hw.a) ((iw.i) n0.c(iw.i.class))).getClass();
            List listM = s1.m(hostRoomId);
            ArrayList arrayList3 = new ArrayList();
            for (m4 m4Var : linkedList) {
                String str = m4Var.field_anchorWxUsername;
                if (str == null) {
                    str = "";
                }
                if (!((LinkedList) listM).contains(str)) {
                    vVarAa.G0(m4Var.field_liveId, false);
                    arrayList3.add(m4Var);
                    m2.j("Finder.FinderLiveTipsBarStorage", "delete " + ah0.v.t(m4Var.field_liveId) + ", anchorWxUsername:" + str + " is not in chatroom:" + hostRoomId, null);
                }
            }
            linkedList.removeAll(arrayList3);
            for (m4 m4Var2 : linkedList) {
                m4Var2.field_markRead = true;
                vVarAa.update(m4Var2, "liveId");
            }
            m2.j("Finder.FinderLiveTipsBarStorage", "getTipsBarDataByHostRoomId " + hostRoomId + ", " + ph5.n0.e0(linkedList, null, null, null, 0, null, dd2.q.f210261d, 31, null), null);
            p0Var = linkedList;
        } else {
            p0Var = p0.f327427d;
        }
        arrayList.addAll(p0Var);
        ArrayList arrayList4 = this.f378088f;
        ArrayList arrayList5 = new ArrayList(d0.q(arrayList4, 10));
        Iterator it5 = arrayList4.iterator();
        while (it5.hasNext()) {
            arrayList5.add(new u35.d((m4) it5.next()));
        }
        return arrayList5;
    }

    @Override // v35.l
    public t35.c l(int i16, nx4.c ui6, com.tencent.mm.ui.tipsbar.d tipsBarContext) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(tipsBarContext, "tipsBarContext");
        return new t35.l(ui6, tipsBarContext, this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        f378087h.add(this.f378089g);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        f378087h.remove(this.f378089g);
    }
}
