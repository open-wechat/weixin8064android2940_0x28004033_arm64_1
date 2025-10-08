package x02;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.FavoriteIndexUI;
import com.tencent.mm.plugin.fav.ui.ob;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r1;
import java.util.ArrayList;
import java.util.List;
import vz1.d2;
import vz1.j2;
import vz1.o1;

/* loaded from: classes13.dex */
public final class n implements a12.i {

    /* renamed from: a */
    public final /* synthetic */ r f419172a;

    public n(r rVar) {
        this.f419172a = rVar;
    }

    @Override // a12.i
    public void a() {
        r rVar = this.f419172a;
        if (FavoriteIndexUI.g7(rVar.D3().F3(), rVar.getContext(), new l(rVar))) {
            ob.h(rVar.getContext(), 4105, rVar.D3().F3());
        } else {
            m2.j("MicroMsg.FavFinderFilterUI", "[handleMoreFooterForward] checkFavoriteTransLegal result = false", null);
        }
    }

    @Override // a12.i
    public void b() {
        r rVar = this.f419172a;
        List listF3 = rVar.D3().F3();
        if (((ArrayList) listF3).isEmpty()) {
            m2.j("MicroMsg.FavFinderFilterUI", "[handleMoreFooterDelete] getSelectFavItemInfos isEmpty = true", null);
            return;
        }
        r1 r1Var = new r1(rVar.getContext());
        r1Var.a(true);
        r1Var.g(rVar.getContext().getString(R.string.c_i));
        r1Var.n(rVar.getContext().getString(R.string.t0));
        Activity context = rVar.getContext();
        Object obj = u3.j.f369215a;
        r1Var.k(u3.f.a(context, R.color.a31));
        r1Var.l(new j(listF3, rVar));
        r1Var.j(rVar.getContext().getString(R.string.baz));
        r1Var.i(new k(rVar));
        r1Var.o();
    }

    @Override // a12.i
    public void c() throws ClassNotFoundException {
        r rVar = this.f419172a;
        ArrayList arrayList = (ArrayList) rVar.D3().F3();
        if (arrayList.isEmpty()) {
            m2.e("MicroMsg.FavFinderFilterUI", "[onAddTagRequest] select items count <= 0, maybe error!", null);
            return;
        }
        if (arrayList.size() <= 1) {
            d2 d2Var = (d2) arrayList.get(0);
            Intent intent = new Intent();
            intent.putExtra("key_fav_scene", 3);
            intent.putExtra("key_fav_item_id", d2Var.field_localId);
            o1.C0(rVar.getContext(), ".ui.FavTagEditUI", intent, null);
            j2.a("FavTagEditUI");
            rVar.C3();
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("key_fav_scene", 3);
        intent2.putExtra("key_fav_is_add_tag", true);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            arrayList2.add(Integer.valueOf(((d2) arrayList.get(i16)).field_id));
        }
        intent2.putExtra("key_fav_item_ids", arrayList2);
        o1.D0(rVar.getContext(), ".ui.FavTagEditUI", intent2, 4104, null);
        j2.a("FavTagEditUI");
        rVar.C3();
    }
}
