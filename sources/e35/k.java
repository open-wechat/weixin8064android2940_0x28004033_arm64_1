package e35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.m2;
import hl.i1;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class k extends ob3.a {

    /* renamed from: d */
    public final oh5.g f218330d;

    /* renamed from: e */
    public final ArrayList f218331e;

    /* renamed from: f */
    public final oh5.g f218332f;

    /* renamed from: g */
    public final oh5.g f218333g;

    /* renamed from: h */
    public final oh5.g f218334h;

    /* renamed from: i */
    public final oh5.g f218335i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f218330d = oh5.h.a(e.f218318d);
        this.f218331e = new ArrayList();
        this.f218332f = oh5.h.a(new j(this));
        this.f218333g = oh5.h.a(new d(this));
        this.f218334h = oh5.h.a(new c(this));
        this.f218335i = oh5.h.a(new g(this));
    }

    public static final i1 I3(k kVar) {
        return (i1) ((oh5.n) kVar.f218332f).getValue();
    }

    public final void J3() {
        m2.j("MicroMsg.SelectContactChatRoomMemberSearchUIC", "stopSearch", null);
        ArrayList arrayList = this.f218331e;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((d0) ((es2.z) n0.c(es2.z.class))).ma((fs2.c) it.next());
        }
        arrayList.clear();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new f(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ArrayList arrayList = this.f218331e;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((d0) ((es2.z) n0.c(es2.z.class))).ma((fs2.c) it.next());
        }
        arrayList.clear();
    }
}
