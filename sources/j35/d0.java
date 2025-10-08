package j35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import hl.i1;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class d0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f276535d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f276536e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f276537f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f276538g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f276539h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f276535d = oh5.h.a(x.f276588d);
        this.f276536e = new ArrayList();
        this.f276537f = oh5.h.a(new c0(this));
        this.f276538g = oh5.h.a(new z(activity));
        this.f276539h = oh5.h.a(new w(this));
    }

    public static final i1 I3(d0 d0Var) {
        return (i1) ((oh5.n) d0Var.f276537f).getValue();
    }

    public final void J3() {
        m2.j("MicroMsg.SelectChatroomConversationSearchUIC", "stopSearch", null);
        ArrayList arrayList = this.f276536e;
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
            fVarD3.r(getActivity(), new y(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ArrayList arrayList = this.f276536e;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma((fs2.c) it.next());
        }
        arrayList.clear();
    }
}
