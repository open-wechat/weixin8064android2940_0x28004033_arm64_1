package com.tencent.mm.plugin.fav.ui.adapter;

import a12.y;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.FavChangeTagUI;
import com.tencent.mm.plugin.fav.ui.o6;
import com.tencent.mm.plugin.fav.ui.widget.FavTagPanel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.qc;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import tw4.b7;
import tw4.e1;
import tw4.g4;
import tw4.n4;
import tw4.t4;
import tw4.t6;
import vz1.a4;
import vz1.o1;
import wq4.gm0;
import wq4.uc5;

/* loaded from: classes3.dex */
public abstract class f extends BaseAdapter implements t6 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f94932d;

    /* renamed from: e, reason: collision with root package name */
    public final int f94933e = R.color.a0c;

    /* renamed from: f, reason: collision with root package name */
    public final int f94934f = R.drawable.f38280u7;

    /* renamed from: g, reason: collision with root package name */
    public final Set f94935g = new HashSet();

    /* renamed from: h, reason: collision with root package name */
    public final List f94936h;

    /* renamed from: i, reason: collision with root package name */
    public y f94937i;

    public f(Context context) {
        ArrayList arrayList = new ArrayList();
        this.f94936h = arrayList;
        this.f94932d = context;
        arrayList.clear();
        if (o1.E()) {
            ArrayList arrayListD = a02.b.f63a.d();
            m2.j("MicroMsg.FavoriteTagPanelAdapter", "[FavoriteTagPanelAdapter()] new tags size = " + arrayListD.size(), null);
            arrayList.addAll(arrayListD);
            ql3.f.INSTANCE.c(29434, 2, 1);
            return;
        }
        List listA = new o6().a();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            arrayList2.add(((gm0) it.next()).f400044d);
        }
        m2.j("MicroMsg.FavoriteTagPanelAdapter", "[FavoriteTagPanelAdapter()] new tags empty, use old tags, old tags size = " + arrayList2.size(), null);
        this.f94936h.addAll(arrayList2);
        ql3.f.INSTANCE.c(29434, 2, 0);
    }

    @Override // tw4.t6
    public void a(String str) {
    }

    @Override // tw4.t6
    public void c() {
    }

    @Override // tw4.t6
    public void d(String str) {
    }

    @Override // tw4.t6
    public final void f(String str) {
        ((HashSet) this.f94935g).remove(str);
        notifyDataSetChanged();
        l(str);
    }

    @Override // tw4.t6
    public void g(String str) {
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return 1;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (String) ((ArrayList) this.f94936h).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        e eVar;
        if (view == null) {
            view = View.inflate(this.f94932d, R.layout.f44855ac0, null);
            eVar = new e();
            FavTagPanel favTagPanel = (FavTagPanel) view.findViewById(R.id.dwm);
            eVar.f94931a = favTagPanel;
            favTagPanel.setCallBack(this);
            eVar.f94931a.setTagNormalBG(this.f94934f);
            eVar.f94931a.setTagNormalTextColorRes(this.f94933e);
            view.setTag(eVar);
        } else {
            eVar = (e) view.getTag();
        }
        ArrayList arrayList = new ArrayList();
        if (o1.E()) {
            arrayList.addAll(a02.b.f63a.d());
        } else {
            List listA = new o6().a();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                arrayList2.add(((gm0) it.next()).f400044d);
            }
            arrayList.addAll(arrayList2);
        }
        FavTagPanel favTagPanel2 = eVar.f94931a;
        Set set = this.f94935g;
        favTagPanel2.getClass();
        int i17 = 0;
        if (arrayList.isEmpty()) {
            m2.e("MicroMsg.FavTagPanel", "setTagListByTagInfo,null == tags ?%B,", false);
        } else {
            m2.j("MicroMsg.FavTagPanel", "setTagListByTagInfo,tags.size = %d", Integer.valueOf(arrayList.size()));
            favTagPanel2.r(set, arrayList);
        }
        if (this.f94937i != null) {
            final FavTagPanel favTagPanel3 = eVar.f94931a;
            final d dVar = new d(this, eVar);
            while (true) {
                LinkedList linkedList = favTagPanel3.A;
                if (i17 >= linkedList.size()) {
                    break;
                }
                final b7 b7Var = (b7) linkedList.get(i17);
                b7Var.f367584b.setOnLongClickListener(new View.OnLongClickListener() { // from class: a12.s$$a
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) throws Resources.NotFoundException {
                        final y yVar = dVar;
                        int i18 = FavTagPanel.Q;
                        final FavTagPanel favTagPanel4 = favTagPanel3;
                        favTagPanel4.getClass();
                        ArrayList arrayList3 = new ArrayList();
                        final b7 b7Var2 = b7Var;
                        arrayList3.add(b7Var2);
                        arrayList3.add(yVar);
                        arrayList3.add(view2);
                        Object[] array = arrayList3.toArray();
                        arrayList3.clear();
                        ie0.a.b("com/tencent/mm/plugin/fav/ui/widget/FavTagPanel", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", favTagPanel4, array);
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(b7Var2);
                        arrayList4.add(yVar);
                        arrayList4.add(view2);
                        Object[] array2 = arrayList4.toArray();
                        arrayList4.clear();
                        ie0.a.b("com/tencent/mm/plugin/fav/ui/widget/FavTagPanel", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", favTagPanel4, array2);
                        if (o1.E()) {
                            final a02.a aVarF = a02.b.f63a.f(b7Var2.f367583a);
                            if (aVarF == null) {
                                m2.j("MicroMsg.FavTagPanel", "favTagInfo == null, return;", null);
                                ie0.a.i(true, favTagPanel4, "com/tencent/mm/plugin/fav/ui/widget/FavTagPanel", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                                ie0.a.i(true, favTagPanel4, "com/tencent/mm/plugin/fav/ui/widget/FavTagPanel", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                            } else {
                                m2.j("MicroMsg.FavTagPanel", "on long click, tag = " + b7Var2.f367583a, null);
                                final o55.r rVar = new o55.r(favTagPanel4.getContext(), b7Var2.f367584b);
                                rVar.C = true;
                                rVar.f316751y = new n4() { // from class: a12.s$$b
                                    @Override // tw4.n4
                                    public final void a(g4 g4Var, View view3, ContextMenu.ContextMenuInfo contextMenuInfo) {
                                        int i19 = FavTagPanel.Q;
                                        FavTagPanel favTagPanel5 = favTagPanel4;
                                        favTagPanel5.getClass();
                                        g4Var.clear();
                                        g4Var.c(0, 1, 0, favTagPanel5.getContext().getResources().getString(R.string.c9e), R.raw.icons_outlined_quote_pencil);
                                        g4Var.c(0, 2, 0, favTagPanel5.getContext().getResources().getString(R.string.c9d), R.raw.icons_filled_delete);
                                    }
                                };
                                final ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(b7Var2.f367583a);
                                rVar.f316750x = new t4() { // from class: a12.s$$c
                                    @Override // tw4.t4
                                    public final void onMMMenuItemSelected(MenuItem menuItem, int i19) {
                                        final b7 b7Var3 = b7Var2;
                                        final a02.a aVar = aVarF;
                                        final y yVar2 = yVar;
                                        final o55.r rVar2 = rVar;
                                        List list = arrayList5;
                                        int i26 = FavTagPanel.Q;
                                        final FavTagPanel favTagPanel5 = favTagPanel4;
                                        favTagPanel5.getClass();
                                        int itemId = menuItem.getItemId();
                                        if (itemId != 1) {
                                            if (itemId != 2) {
                                                return;
                                            }
                                            e1.A(favTagPanel5.getContext(), favTagPanel5.getContext().getString(R.string.f46340t2), "", favTagPanel5.getContext().getString(R.string.f46338t0), favTagPanel5.getContext().getString(R.string.baz), new t(favTagPanel5, list, b7Var3, yVar2, rVar2), null, R.color.f36314a31);
                                        } else {
                                            FavChangeTagUI.f94757f.a((MMActivity) favTagPanel5.getContext(), b7Var3.f367583a, new qc() { // from class: a12.s$$d
                                                @Override // com.tencent.mm.ui.qc
                                                public final void mmOnActivityResult(int i27, int i28, Intent intent) {
                                                    final b7 b7Var4 = b7Var3;
                                                    final y yVar3 = yVar2;
                                                    final o55.r rVar3 = rVar2;
                                                    int i29 = FavTagPanel.Q;
                                                    final FavTagPanel favTagPanel6 = favTagPanel5;
                                                    favTagPanel6.getClass();
                                                    if (i28 == -1 && i27 == 52428) {
                                                        final String stringExtra = intent.getStringExtra("change_name");
                                                        if (x8.K0(stringExtra)) {
                                                            return;
                                                        }
                                                        ArrayList arrayList6 = new ArrayList();
                                                        uc5 uc5Var = new uc5();
                                                        uc5Var.f411543e = stringExtra;
                                                        uc5Var.f411542d = aVar.field_id;
                                                        arrayList6.add(uc5Var);
                                                        a4 a4VarVb = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).vb();
                                                        a02.l lVar = (a02.l) a4VarVb;
                                                        us4.i.d(lVar.N3(), null, new a02.h(lVar, arrayList6, new di5.l() { // from class: a12.s$$e
                                                            @Override // di5.l
                                                            public final Object invoke(Object obj) {
                                                                final String str = stringExtra;
                                                                final b7 b7Var5 = b7Var4;
                                                                final y yVar4 = yVar3;
                                                                final o55.r rVar4 = rVar3;
                                                                final Boolean bool = (Boolean) obj;
                                                                int i36 = FavTagPanel.Q;
                                                                final FavTagPanel favTagPanel7 = favTagPanel6;
                                                                favTagPanel7.getClass();
                                                                m2.j("MicroMsg.FavTagPanel", "edit tag result = " + bool, null);
                                                                zc1.k0.b(new Runnable() { // from class: a12.s$$f
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        int i37 = FavTagPanel.Q;
                                                                        FavTagPanel favTagPanel8 = favTagPanel7;
                                                                        favTagPanel8.getClass();
                                                                        if (!bool.booleanValue()) {
                                                                            return;
                                                                        }
                                                                        String str2 = str;
                                                                        if (x8.K0(str2)) {
                                                                            return;
                                                                        }
                                                                        int i38 = 0;
                                                                        while (true) {
                                                                            LinkedList linkedList2 = favTagPanel8.A;
                                                                            int size = linkedList2.size();
                                                                            b7 b7Var6 = b7Var5;
                                                                            y yVar5 = yVar4;
                                                                            if (i38 >= size) {
                                                                                b7Var6.f367584b.setText(str2);
                                                                                b7Var6.f367584b.invalidate();
                                                                                yVar5.a(b7Var6.f367583a, str2);
                                                                                rVar4.a();
                                                                                return;
                                                                            }
                                                                            if (((b7) linkedList2.get(i38)).f367583a.equals(str2)) {
                                                                                m2.j("MicroMsg.FavTagPanel", "already has change name tag, just remove", null);
                                                                                favTagPanel8.removeView(b7Var6.f367584b);
                                                                                yVar5.a(b7Var6.f367583a, str2);
                                                                                return;
                                                                            }
                                                                            i38++;
                                                                        }
                                                                    }
                                                                });
                                                                return null;
                                                            }
                                                        }, null), 1, null);
                                                        ql3.f.INSTANCE.c(29434, 5);
                                                    }
                                                }
                                            });
                                        }
                                    }
                                };
                                int[] iArr = new int[2];
                                b7Var2.f367584b.getLocationInWindow(iArr);
                                int i19 = iArr[0];
                                int i26 = iArr[1];
                                int measuredHeight = b7Var2.f367584b.getMeasuredHeight();
                                int measuredWidth = b7Var2.f367584b.getMeasuredWidth();
                                if (measuredHeight == 0 || measuredWidth == 0) {
                                    b7Var2.f367584b.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                                    b7Var2.f367584b.getMeasuredHeight();
                                    measuredWidth = b7Var2.f367584b.getMeasuredWidth();
                                }
                                rVar.n((measuredWidth / 2) + i19, i26);
                                ie0.a.i(true, favTagPanel4, "com/tencent/mm/plugin/fav/ui/widget/FavTagPanel", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                                ie0.a.i(true, favTagPanel4, "com/tencent/mm/plugin/fav/ui/widget/FavTagPanel", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                            }
                        } else {
                            m2.e("MicroMsg.FavTagPanel", "use new tag ", null);
                            ie0.a.i(true, favTagPanel4, "com/tencent/mm/plugin/fav/ui/widget/FavTagPanel", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                            ie0.a.i(true, favTagPanel4, "com/tencent/mm/plugin/fav/ui/widget/FavTagPanel", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                        }
                        return true;
                    }
                });
                i17++;
            }
        }
        return view;
    }

    @Override // tw4.t6
    public final void h(String str) {
        ((HashSet) this.f94935g).add(str);
        notifyDataSetChanged();
        k(str);
    }

    @Override // tw4.t6
    public void j(boolean z16, int i16) {
    }

    public abstract void k(String str);

    public abstract void l(String str);
}
