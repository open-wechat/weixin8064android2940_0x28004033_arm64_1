package com.tencent.mm.plugin.fav.ui;

import android.app.Activity;
import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.vl0;

/* loaded from: classes13.dex */
public final class q9 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r9 f95694d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f95695e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f95696f;

    public q9(r9 r9Var, int i16, View view) {
        this.f95694d = r9Var;
        this.f95695e = i16;
        this.f95696f = view;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        r9 r9Var = this.f95694d;
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = r9Var.f95722m;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
        int headerViewsCount = r9Var.E3().getHeaderViewsCount();
        int i17 = this.f95695e;
        vz1.d2 item = cVar.getItem(i17 - headerViewsCount);
        int itemId = menuItem.getItemId();
        View view = this.f95696f;
        if (itemId == 0) {
            if (i17 < r9Var.E3().getHeaderViewsCount()) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "do delete, long click info is %s (isExistDetail:%s)", Integer.valueOf(i17), Boolean.valueOf(item.f387299u1));
            if (item.f387299u1) {
                r9.B3(r9Var, view, i17, item);
                return;
            } else {
                tw4.e1.A(r9Var.getContext(), is4.a.r(r9Var.getContext(), R.string.c_h), "", is4.a.r(r9Var.getContext(), R.string.f46338t0), is4.a.r(r9Var.getContext(), R.string.baz), new o9(item, r9Var), null, R.color.f36314a31);
                return;
            }
        }
        if (itemId == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "do edit, long click info is %s", Integer.valueOf(i17));
            if (item != null) {
                com.tencent.mm.plugin.fav.ui.adapter.c cVar2 = r9Var.f95722m;
                if (cVar2 == null) {
                    kotlin.jvm.internal.o.o("mResultAdapter");
                    throw null;
                }
                cVar2.f(true, item);
                r9Var.E3().setOnItemLongClickListener(null);
                a12.j jVar = r9Var.f95727r;
                if (jVar != null) {
                    jVar.d(false, false, false);
                }
            }
            if (r9Var.getActivity() instanceof FavBaseUI) {
                AppCompatActivity activity = r9Var.getActivity();
                kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.fav.ui.FavBaseUI");
                ((FavBaseUI) activity).P6(1);
                return;
            }
            return;
        }
        if (itemId == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "do tag, long click info is %s", Integer.valueOf(i17));
            Intent intent = new Intent(r9Var.getContext(), (Class<?>) FavTagEditUI.class);
            intent.putExtra("key_fav_scene", 4);
            intent.putExtra("key_fav_item_id", item.field_localId);
            Activity context = r9Var.getContext();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(305);
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.k(context, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopSearchUIC$showLongClickMenu$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            vz1.j2.a("FavTagEditUI");
            return;
        }
        if (itemId != 3) {
            if (itemId == 4) {
                vl0 vl0Var = new vl0();
                vl0Var.f412611m = 1;
                ((b12.i) ((vz1.s3) bv4.n0.c(vz1.s3.class))).aa(r9Var.getContext(), item, vl0Var);
                return;
            }
            if (itemId != 5) {
                return;
            }
            com.tencent.mm.plugin.fav.ui.adapter.c cVar3 = r9Var.f95722m;
            if (cVar3 != null) {
                cVar3.m(view, i17, item);
                return;
            } else {
                kotlin.jvm.internal.o.o("mResultAdapter");
                throw null;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "do transmit, long click info is %s", Integer.valueOf(i17));
        r9Var.f95726q = item;
        r9Var.f95726q = item.clone();
        LinkedList linkedList = new LinkedList();
        vz1.d2 d2Var = r9Var.f95726q;
        kotlin.jvm.internal.o.d(d2Var);
        linkedList.add(d2Var);
        if (FavoriteIndexUI.g7(linkedList, r9Var.getContext(), new p9(r9Var))) {
            Activity context2 = r9Var.getContext();
            com.tencent.mm.plugin.fav.ui.adapter.c cVar4 = r9Var.f95722m;
            if (cVar4 != null) {
                ob.g(context2, 4106, cVar4, r9Var.f95726q);
            } else {
                kotlin.jvm.internal.o.o("mResultAdapter");
                throw null;
            }
        }
    }
}
