package kx4;

import android.os.Looper;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.component.cd;
import com.tencent.mm.ui.tipsbar.ChatTipsBarGroup;
import ht4.o0;
import hx4.s0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.o;
import nt0.n8;
import ph5.b1;
import ph5.c1;
import rg0.j1;
import s65.a1;
import u35.n;
import v35.a0;
import v35.c0;
import v35.p;
import v35.r;
import v35.s;
import v35.t;
import v35.v;

@ym.c(exportInterface = m.class)
/* loaded from: classes7.dex */
public final class l extends com.tencent.mm.ui.chatting.component.a implements m {

    /* renamed from: q */
    public static WeakReference f294538q;

    /* renamed from: e */
    public final String f294539e = "MicroMsg.ChattingTipsBarComponent" + hashCode();

    /* renamed from: f */
    public ChatTipsBarGroup f294540f;

    /* renamed from: g */
    public long f294541g;

    /* renamed from: h */
    public final ArrayList f294542h;

    /* renamed from: i */
    public long f294543i;

    /* renamed from: m */
    public boolean f294544m;

    /* renamed from: n */
    public int f294545n;

    /* renamed from: o */
    public ArrayList f294546o;

    /* renamed from: p */
    public final o0 f294547p;

    public l() {
        ArrayList arrayList = new ArrayList(16);
        arrayList.add(new c0());
        arrayList.add(new v35.d());
        arrayList.add(new v35.b());
        arrayList.add(new t());
        arrayList.add(new v35.k());
        arrayList.add(new p());
        arrayList.add(new r());
        arrayList.add(new v());
        arrayList.add(new a0());
        arrayList.add(new s());
        this.f294542h = arrayList;
        this.f294545n = 8;
        this.f294546o = new ArrayList();
        this.f294547p = new i(this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        if (d3.g4(this.f186947d.v())) {
            ah0.v.L(this.f294539e, false, new g(this), 2, null);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        Iterator it = this.f294542h.iterator();
        while (it.hasNext()) {
            ((v35.a) it.next()).F();
        }
        if (j1.b().m()) {
            n8.b().m().remove(this.f294547p);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        j0();
        this.f294541g = 0L;
        f294538q = null;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        if (j1.b().m()) {
            n8.b().m().remove(this.f294547p);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void I(nx4.c cVar) {
        super.I(cVar);
        Iterator it = this.f294542h.iterator();
        while (it.hasNext()) {
            ((v35.a) it.next()).I(cVar);
        }
    }

    @Override // ym.d
    public void S() {
        m0();
    }

    @Override // ym.d
    public void U() {
        if (this.f294544m) {
            this.f294544m = false;
            ChatTipsBarGroup chatTipsBarGroup = this.f294540f;
            if (chatTipsBarGroup == null) {
                return;
            }
            chatTipsBarGroup.setVisibility(this.f294545n);
        }
    }

    public Map i0(i8 i8Var) {
        u35.a aVar = null;
        if (i8Var == null) {
            return null;
        }
        for (u35.a aVar2 : this.f294546o) {
            if ((aVar2 instanceof n) && ((n) aVar2).f369732v.getMsgId() == i8Var.getMsgId()) {
                aVar = aVar2;
            }
        }
        if (aVar != null) {
            return aVar.b();
        }
        return c1.l(n.f369730w.a(i8Var), c1.l(b1.d(new oh5.l("group_bar_list_length", Integer.valueOf(this.f294546o.size()))), com.tencent.mm.ui.tipsbar.s.a(this.f186947d.t())));
    }

    public final void j0() {
        if (o.b(Looper.getMainLooper(), Looper.myLooper())) {
            k0();
        } else {
            this.f186947d.p().postUI(new a(this));
        }
    }

    public final void k0() {
        ChatTipsBarGroup chatTipsBarGroup = this.f294540f;
        if (chatTipsBarGroup != null) {
            chatTipsBarGroup.b();
        }
        this.f294546o = new ArrayList();
        Iterator it = this.f294542h.iterator();
        while (it.hasNext()) {
            ((v35.a) it.next()).j0();
        }
    }

    public final void l0(boolean z16) {
        if (z16) {
            cd cdVar = (cd) ((s0) this.f186947d.f315255c.a(s0.class));
            cdVar.f187182p |= 1;
            if (cdVar.f187183q) {
                cdVar.s0();
            }
        }
    }

    public final void m0() {
        if (this.f294544m) {
            return;
        }
        this.f294544m = true;
        ChatTipsBarGroup chatTipsBarGroup = this.f294540f;
        this.f294545n = chatTipsBarGroup != null ? chatTipsBarGroup.getVisibility() : 8;
        ChatTipsBarGroup chatTipsBarGroup2 = this.f294540f;
        if (chatTipsBarGroup2 == null) {
            return;
        }
        chatTipsBarGroup2.setVisibility(8);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        this.f294543i = System.currentTimeMillis();
        a1.f(new k(this, com.tencent.mm.ui.tipsbar.e.f196715e, true));
        f294538q = new WeakReference(this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        this.f294541g = System.currentTimeMillis();
        f294538q = new WeakReference(this);
        n8.b().m().add(this.f294547p);
    }
}
