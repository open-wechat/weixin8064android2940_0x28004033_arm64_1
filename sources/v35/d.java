package v35;

import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.ViewRoomDescTipsStruct;
import com.tencent.mm.storage.e2;
import ht4.o0;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.n8;
import nt0.s1;
import ph5.b1;
import ph5.c1;
import rg0.j1;

/* loaded from: classes7.dex */
public final class d extends a {

    /* renamed from: f, reason: collision with root package name */
    public ViewRoomDescTipsStruct f378079f;

    /* renamed from: g, reason: collision with root package name */
    public final o0 f378080g = new c(this);

    /* renamed from: h, reason: collision with root package name */
    public boolean f378081h;

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        u35.c cVar;
        WeakReference weakReference = kx4.l.f294538q;
        kx4.l lVar = weakReference != null ? (kx4.l) weakReference.get() : null;
        if (lVar != null) {
            Iterator it = lVar.f294546o.iterator();
            while (true) {
                if (!it.hasNext()) {
                    cVar = null;
                    break;
                }
                u35.a aVar = (u35.a) it.next();
                if (aVar instanceof u35.c) {
                    cVar = (u35.c) aVar;
                    break;
                }
            }
            if (cVar != null) {
                ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).hc("group_msg_set_top_detach", null, c1.l(b1.d(new oh5.l("group_bar_close_scene", 5)), cVar.b()), 26356);
            }
        }
        if (this.f186947d.B()) {
            List list = this.f378072e;
            if ((list != null ? list.size() : 0) > 0 && this.f378081h) {
                s1.E(this.f186947d.s().h1());
            }
        }
        ViewRoomDescTipsStruct viewRoomDescTipsStruct = this.f378079f;
        if (viewRoomDescTipsStruct != null) {
            viewRoomDescTipsStruct.k();
        }
        this.f378079f = null;
    }

    @Override // v35.l
    public int h() {
        int i16 = u35.a.f369701g;
        return u35.a.f369704m;
    }

    @Override // v35.l
    public List i(nx4.c context, nx4.p talkerInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(talkerInfo, "talkerInfo");
        e2 e2VarG0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(talkerInfo.f315289a);
        if (context.f315264l.hasDestory || e2VarG0 == null) {
            return null;
        }
        boolean z16 = true;
        if (e2VarG0.field_chatroomNoticeNew != 1) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        String str = e2VarG0.field_chatroomnotice;
        if (str != null && !wk5.n0.K(str)) {
            z16 = false;
        }
        if (!z16) {
            linkedList.add(new u35.c(e2VarG0));
        }
        return linkedList;
    }

    @Override // v35.l
    public t35.c l(int i16, nx4.c ui6, com.tencent.mm.ui.tipsbar.d tipsBarContext) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(tipsBarContext, "tipsBarContext");
        return new t35.i(ui6, tipsBarContext, this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        n8.b().m().add(this.f378080g);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        if (j1.b().m()) {
            n8.b().m().remove(this.f378080g);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        this.f378081h = false;
    }
}
