package sz2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class u1 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f359988d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f359989e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f359990f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f359991g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f359988d = oh5.h.a(o1.f359943d);
        this.f359989e = new ArrayList();
        this.f359990f = oh5.h.a(new s1(this));
        this.f359991g = oh5.h.a(new t1(this));
    }

    public static final hl.i1 I3(u1 u1Var) {
        return (hl.i1) ((oh5.n) u1Var.f359990f).getValue();
    }

    public final void J3() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactChatRoomMemberSearchUIC", "stopSearch", null);
        ArrayList arrayList = this.f359989e;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma((fs2.c) it.next());
        }
        arrayList.clear();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new p1(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ArrayList arrayList = this.f359989e;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma((fs2.c) it.next());
        }
        arrayList.clear();
    }
}
