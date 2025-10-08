package x02;

import android.app.Activity;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.FavoriteIndexUI;
import com.tencent.mm.plugin.fav.ui.ob;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r1;
import java.util.ArrayList;
import oh5.f0;
import tw4.t4;
import vz1.d2;
import vz1.j2;
import vz1.o1;

/* loaded from: classes13.dex */
public final class q implements t4 {

    /* renamed from: d */
    public final /* synthetic */ r f419176d;

    public q(r rVar) {
        this.f419176d = rVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        f0 f0Var;
        d2 d2VarC3;
        d2 d2VarC32;
        d2 d2VarC33;
        d2 d2VarC34;
        if (menuItem != null) {
            int itemId = menuItem.getItemId();
            r rVar = this.f419176d;
            if (itemId != 0) {
                if (itemId != 1) {
                    if (itemId != 2) {
                        if (itemId == 3 && rVar.f419180g != -1 && (d2VarC34 = rVar.D3().C3(rVar.f419180g)) != null) {
                            m2.j("MicroMsg.FavFinderFilterUI", "[handleTransmit] favItemInfo id = " + d2VarC34.field_id + ", position = " + rVar.f419180g, null);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(d2VarC34);
                            if (FavoriteIndexUI.g7(arrayList, rVar.getContext(), new m(rVar, arrayList))) {
                                ob.h(rVar.getContext(), 4106, arrayList);
                            } else {
                                m2.j("MicroMsg.FavFinderFilterUI", "[handleTransmit] checkFavoriteTransLegal result = false", null);
                            }
                        }
                    } else if (rVar.f419180g != -1 && (d2VarC33 = rVar.D3().C3(rVar.f419180g)) != null) {
                        m2.j("MicroMsg.FavFinderFilterUI", "[handleTAG] favItemInfo id = " + d2VarC33.field_id + ", position = " + rVar.f419180g, null);
                        Intent intent = new Intent();
                        intent.putExtra("key_fav_scene", 4);
                        intent.putExtra("key_fav_item_id", d2VarC33.field_localId);
                        o1.C0(rVar.getContext(), ".ui.FavTagEditUI", intent, null);
                        j2.a("FavTagEditUI");
                        rVar.f419179f.invoke(4);
                    }
                } else if (rVar.f419180g != -1 && (d2VarC32 = rVar.D3().C3(rVar.f419180g)) != null) {
                    m2.j("MicroMsg.FavFinderFilterUI", "[handleMore] favItemInfo id = " + d2VarC32.field_id + ", position = " + rVar.f419180g, null);
                    rVar.D3().G3(rVar.f419180g);
                    a12.j jVar = rVar.f419178e;
                    if (jVar == null) {
                        kotlin.jvm.internal.o.o("mMoreFooter");
                        throw null;
                    }
                    jVar.d(false, false, false);
                    if (!((ArrayList) rVar.D3().F3()).isEmpty()) {
                        a12.j jVar2 = rVar.f419178e;
                        if (jVar2 == null) {
                            kotlin.jvm.internal.o.o("mMoreFooter");
                            throw null;
                        }
                        jVar2.b(true);
                    } else {
                        a12.j jVar3 = rVar.f419178e;
                        if (jVar3 == null) {
                            kotlin.jvm.internal.o.o("mMoreFooter");
                            throw null;
                        }
                        jVar3.b(false);
                    }
                    rVar.f419177d = true;
                    rVar.f419179f.invoke(15);
                }
            } else if (rVar.f419180g != -1 && (d2VarC3 = rVar.D3().C3(rVar.f419180g)) != null) {
                m2.j("MicroMsg.FavFinderFilterUI", "[handleDelete] favItemInfo id = " + d2VarC3.field_id + ", position = " + rVar.f419180g, null);
                r1 r1Var = new r1(rVar.getContext());
                r1Var.a(true);
                r1Var.g(rVar.getContext().getString(R.string.c_h));
                r1Var.n(rVar.getContext().getString(R.string.t0));
                Activity context = rVar.getContext();
                Object obj = u3.j.f369215a;
                r1Var.k(u3.f.a(context, R.color.a31));
                r1Var.l(new f(d2VarC3, rVar));
                r1Var.j(rVar.getContext().getString(R.string.baz));
                r1Var.i(new g(rVar));
                r1Var.o();
            }
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.FavFinderFilterUI", "[OnMMMenuItemSelectedListener] item = null!!", null);
        }
    }
}
