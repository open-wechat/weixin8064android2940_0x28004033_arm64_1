package pa2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.n7;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import tw4.u7;
import xd2.p;
import zd2.d4;
import zd2.p2;

/* loaded from: classes3.dex */
public final class l implements da2.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f326158a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ tb2.e f326159b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f326160c;

    public l(n nVar, tb2.e eVar, View view) {
        this.f326158a = nVar;
        this.f326159b = eVar;
        this.f326160c = view;
    }

    @Override // da2.c
    public void b(int i16, p hungupUser) {
        o.g(hungupUser, "hungupUser");
        if (i16 != -1) {
            n nVar = this.f326158a;
            if (i16 < nVar.a().getItemCount()) {
                hungupUser.y();
                ((d4) this.f326159b.a(d4.class)).z4(hungupUser);
                ((n7) nVar.f326162o).b(hungupUser);
                nVar.a().notifyItemChanged(i16);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // da2.c
    public void c(int i16, p selectedUser) {
        String str;
        o.g(selectedUser, "selectedUser");
        n nVar = this.f326158a;
        Iterator it = nVar.f326153l.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            p pVar = ((ga2.j) next).f236972d;
            if (x8.D0(pVar != null ? pVar.f422719a : null, selectedUser.f422719a)) {
                str = next;
                break;
            }
        }
        if (str == null) {
            View view = this.f326160c;
            u7.makeText(view.getContext(), view.getContext().getResources().getString(R.string.dnn), 0).show();
            return;
        }
        tb2.e eVar = nVar.f326143b;
        if (eVar == null || !(((p2) eVar.a(p2.class)).C3(true) ^ true)) {
            int iE = nVar.a().e(selectedUser);
            m92.k kVarA = nVar.a();
            nVar.getClass();
            if (iE == -1 || iE >= kVarA.getItemCount()) {
                return;
            }
            selectedUser.y();
            tb2.e eVar2 = nVar.f326143b;
            if (eVar2 != null) {
                ((d4) eVar2.a(d4.class)).z4(selectedUser);
            }
            n92.e eVar3 = nVar.f326162o;
            if (eVar3 != null) {
                ((n7) eVar3).a(selectedUser);
            }
            kVarA.notifyItemChanged(iE);
        }
    }
}
