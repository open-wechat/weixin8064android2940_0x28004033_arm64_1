package com.tencent.mm.plugin.fav.ui;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes13.dex */
public final class v8 implements a12.i {

    /* renamed from: a */
    public final /* synthetic */ r9 f95815a;

    public v8(r9 r9Var) {
        this.f95815a = r9Var;
    }

    @Override // a12.i
    public void a() {
        r9 r9Var = this.f95815a;
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = r9Var.f95722m;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
        if (FavoriteIndexUI.g7(cVar.j(false), r9Var.getContext(), new u8(r9Var))) {
            Activity context = r9Var.getContext();
            com.tencent.mm.plugin.fav.ui.adapter.c cVar2 = r9Var.f95722m;
            if (cVar2 != null) {
                ob.g(context, 4105, cVar2, r9Var.f95726q);
            } else {
                kotlin.jvm.internal.o.o("mResultAdapter");
                throw null;
            }
        }
    }

    @Override // a12.i
    public void b() {
        r9 r9Var = this.f95815a;
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = r9Var.f95722m;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
        List<vz1.d2> listJ = cVar.j(true);
        LinkedList linkedList = (LinkedList) listJ;
        if (linkedList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavSearchManager", "FavEditFooter onDelRequest list == null", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        boolean z16 = false;
        for (vz1.d2 d2Var : listJ) {
            if (d2Var.f387299u1) {
                hashSet.add(Long.valueOf(d2Var.field_localId));
                z16 = true;
            } else {
                arrayList.add(d2Var);
            }
        }
        if (arrayList.size() != 0) {
            tw4.e1.t(r9Var.getContext(), is4.a.r(r9Var.getContext(), R.string.c_i), "", new t8(r9Var, arrayList, z16), null);
            return;
        }
        if (hashSet.size() < 2) {
            Object obj = linkedList.get(0);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            r9.B3(r9Var, null, 0, (vz1.d2) obj);
            return;
        }
        Activity context = r9Var.getContext();
        r9Var.getClass();
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.g(context.getString(R.string.c_k));
        r1Var.n(context.getString(R.string.c_g));
        r1Var.l(j9.f95532a);
        r1Var.o();
    }

    @Override // a12.i
    public void c() throws ClassNotFoundException {
        r9 r9Var = this.f95815a;
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = r9Var.f95722m;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
        if (cVar.k() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavSearchManager", "[onAddTagRequest] select items count <= 0, maybe error!", null);
            return;
        }
        com.tencent.mm.plugin.fav.ui.adapter.c cVar2 = r9Var.f95722m;
        if (cVar2 == null) {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
        if (cVar2.k() <= 1) {
            com.tencent.mm.plugin.fav.ui.adapter.c cVar3 = r9Var.f95722m;
            if (cVar3 == null) {
                kotlin.jvm.internal.o.o("mResultAdapter");
                throw null;
            }
            Object obj = ((LinkedList) cVar3.j(false)).get(0);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            Intent intent = new Intent();
            intent.putExtra("key_fav_scene", 3);
            intent.putExtra("key_fav_item_id", ((vz1.d2) obj).field_localId);
            vz1.o1.C0(r9Var.getContext(), ".ui.FavTagEditUI", intent, null);
            vz1.j2.a("FavTagEditUI");
            com.tencent.mm.plugin.fav.ui.adapter.c cVar4 = r9Var.f95722m;
            if (cVar4 == null) {
                kotlin.jvm.internal.o.o("mResultAdapter");
                throw null;
            }
            if (cVar4.f94919q) {
                r9Var.C3();
                return;
            }
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("key_fav_scene", 3);
        intent2.putExtra("key_fav_is_add_tag", true);
        ArrayList arrayList = new ArrayList();
        com.tencent.mm.plugin.fav.ui.adapter.c cVar5 = r9Var.f95722m;
        if (cVar5 == null) {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
        LinkedList linkedList = (LinkedList) cVar5.j(false);
        int size = linkedList.size();
        for (int i16 = 0; i16 < size; i16++) {
            arrayList.add(Integer.valueOf(((vz1.d2) linkedList.get(i16)).field_id));
        }
        intent2.putExtra("key_fav_item_ids", arrayList);
        vz1.o1.D0(r9Var.getContext(), ".ui.FavTagEditUI", intent2, 4104, null);
        vz1.j2.a("FavTagEditUI");
        com.tencent.mm.plugin.fav.ui.adapter.c cVar6 = r9Var.f95722m;
        if (cVar6 == null) {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
        if (cVar6.f94919q) {
            r9Var.C3();
        }
    }
}
