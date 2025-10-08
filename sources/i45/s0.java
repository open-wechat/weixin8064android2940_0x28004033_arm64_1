package i45;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.h5;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.x1;
import rg0.j1;

/* loaded from: classes.dex */
public final class s0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public boolean f266939d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f266940e;

    /* renamed from: f, reason: collision with root package name */
    public r3 f266941f;

    /* renamed from: g, reason: collision with root package name */
    public fs2.c f266942g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f266940e = oh5.h.a(p0.f266929d);
    }

    public final void I3(List memberList) {
        kotlin.jvm.internal.o.g(memberList, "memberList");
        if (this.f266939d) {
            return;
        }
        boolean z16 = true;
        this.f266939d = true;
        boolean z17 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("MMDirectCreateAssociateChatRoomSwitch", 0) == 1;
        if (!z17) {
            Iterator it = memberList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (d3.d4((String) it.next())) {
                    z16 = false;
                    break;
                }
            }
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        if (z17 || z16) {
            com.tencent.mm.roomsdk.model.factory.a aVarL = ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa("@chatroom").l("", memberList);
            kotlin.jvm.internal.o.f(aVarL, "createRoom(...)");
            h0Var.f292782d = aVarL;
        } else if (!h5.f()) {
            tw4.e1.s(getActivity(), getActivity().getString(R.string.j3w), "", null);
            this.f266939d = false;
            return;
        } else {
            com.tencent.mm.roomsdk.model.factory.a aVarL2 = ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa("@im.chatroom").l("", memberList);
            kotlin.jvm.internal.o.f(aVarL2, "createRoom(...)");
            h0Var.f292782d = aVarL2;
        }
        ((com.tencent.mm.roomsdk.model.factory.a) h0Var.f292782d).f181771d = new l0(h0Var, this);
        ((com.tencent.mm.roomsdk.model.factory.a) h0Var.f292782d).c(getActivity(), getString(R.string.f46545yv), getString(R.string.f48217gb2), true, true, new m0(this, h0Var));
    }

    public final List J3(List list) {
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            arrayList.add(x1.c(str));
        }
        return arrayList;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        ft4.f stateCenter2;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null && (stateCenter2 = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter2.l3(getActivity(), q0.f266934d);
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 == null || (stateCenter = baseMvvmActivityC32.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new r0(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        fs2.c cVar = this.f266942g;
        if (cVar != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(cVar);
            this.f266942g = null;
        }
    }
}
