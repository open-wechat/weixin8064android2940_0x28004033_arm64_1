package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.r9;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class w extends r9 implements rt.e0 {

    /* renamed from: x, reason: collision with root package name */
    public static HashMap f134570x;

    /* renamed from: o, reason: collision with root package name */
    public final c0 f134571o;

    /* renamed from: p, reason: collision with root package name */
    public final Context f134572p;

    /* renamed from: q, reason: collision with root package name */
    public final HashMap f134573q;

    /* renamed from: r, reason: collision with root package name */
    public final HashMap f134574r;

    /* renamed from: s, reason: collision with root package name */
    public final HashSet f134575s;

    /* renamed from: t, reason: collision with root package name */
    public String f134576t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f134577u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f134578v;

    /* renamed from: w, reason: collision with root package name */
    public final View.OnClickListener f134579w;

    public w(Context context) {
        super(context, null);
        this.f134573q = new HashMap();
        this.f134574r = new HashMap();
        this.f134575s = new HashSet();
        this.f134577u = false;
        this.f134578v = false;
        this.f134579w = new s(this);
        r(true);
        this.f134572p = context;
        this.f134571o = new c0(context);
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.da().a(this);
    }

    @Override // rt.e0
    public void U(String str) {
        if (this.f134575s.contains(str)) {
            com.tencent.mm.sdk.platformtools.x3.h(new t(this));
        }
    }

    @Override // com.tencent.mm.ui.r9
    public void c() {
        super.c();
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        bz2.c cVar = (bz2.c) obj;
        if (cVar == null) {
            cVar = new bz2.c();
        }
        cVar.convertFrom(cursor);
        return cVar;
    }

    @Override // com.tencent.mm.ui.r9, android.widget.Adapter
    public int getCount() {
        return super.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        return super.getItemViewType(i16);
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View view2;
        HashMap map;
        HashMap map2;
        if (view == null) {
            View viewInflate = LayoutInflater.from(this.f196425e).inflate(R.layout.blx, viewGroup, false);
            v vVar = new v(this, null);
            vVar.f134560i = viewInflate.findViewById(R.id.hhq);
            vVar.f134561j = viewInflate.findViewById(R.id.d1f);
            vVar.f134552a = (ImageView) viewInflate.findViewById(R.id.a_4);
            vVar.f134553b = (TextView) viewInflate.findViewById(R.id.kbq);
            vVar.f134554c = (TextView) viewInflate.findViewById(R.id.kuz);
            vVar.f134555d = (LinearLayout) viewInflate.findViewById(R.id.llw);
            vVar.f134556e = (TextView) viewInflate.findViewById(R.id.f39493n1);
            vVar.f134557f = (TextView) viewInflate.findViewById(R.id.f39485mr);
            vVar.f134558g = (ImageView) viewInflate.findViewById(R.id.f39486ms);
            View viewFindViewById = viewInflate.findViewById(R.id.hhw);
            vVar.f134559h = viewFindViewById;
            viewFindViewById.setClickable(true);
            vVar.f134562k = (ImageView) viewInflate.findViewById(R.id.d0v);
            viewInflate.setTag(vVar);
            view2 = viewInflate;
        } else {
            view2 = view;
        }
        v vVar2 = (v) view2.getTag();
        vVar2.f134559h.setClickable(true);
        vVar2.f134559h.setTag(Integer.valueOf(i16));
        vVar2.f134562k.setVisibility(8);
        if (p(i16)) {
            vVar2.f134553b.setVisibility(8);
            vVar2.f134554c.setVisibility(8);
            vVar2.f134555d.setVisibility(8);
            vVar2.f134552a.setVisibility(8);
            vVar2.f134552a.setTag(null);
            vVar2.f134557f.setVisibility(8);
            vVar2.f134556e.setVisibility(8);
            vVar2.f134558g.setVisibility(8);
        } else {
            bz2.c item = getItem(i16);
            if (item != null) {
                if (x8.K0(item.field_systemAddressBookUsername)) {
                    vVar2.f134553b.setVisibility(8);
                    vVar2.f134554c.setVisibility(8);
                } else {
                    vVar2.f134553b.setVisibility(0);
                    if (this.f134577u) {
                        vVar2.f134554c.setVisibility(0);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vVar2.f134560i.getLayoutParams();
                        layoutParams.height = (int) vVar2.f134554c.getContext().getResources().getDimension(R.dimen.f36818af5);
                        vVar2.f134560i.setLayoutParams(layoutParams);
                        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) vVar2.f134552a.getLayoutParams();
                        layoutParams2.height = (int) vVar2.f134552a.getContext().getResources().getDimension(R.dimen.f36814ld);
                        layoutParams2.width = (int) vVar2.f134552a.getContext().getResources().getDimension(R.dimen.f36814ld);
                        vVar2.f134552a.setLayoutParams(layoutParams2);
                    } else {
                        vVar2.f134554c.setVisibility(8);
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) vVar2.f134560i.getLayoutParams();
                        layoutParams3.height = (int) vVar2.f134554c.getContext().getResources().getDimension(R.dimen.f36817le);
                        vVar2.f134560i.setLayoutParams(layoutParams3);
                        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) vVar2.f134552a.getLayoutParams();
                        layoutParams4.height = (int) vVar2.f134552a.getContext().getResources().getDimension(R.dimen.f36815af3);
                        layoutParams4.width = (int) vVar2.f134552a.getContext().getResources().getDimension(R.dimen.f36815af3);
                        vVar2.f134552a.setLayoutParams(layoutParams4);
                    }
                    if (this.f134577u && item.f18725t == null && (map2 = f134570x) != null && map2.containsKey(item.field_contactId)) {
                        item.f18725t = ((bz2.c) f134570x.get(item.field_contactId)).f18725t;
                    } else if (this.f134577u && item.f18725t == null && ((map = f134570x) == null || map.containsKey(item.field_contactId))) {
                        String str = item.field_contactId;
                        String str2 = bz2.b.f18722a;
                        ArrayList arrayList = new ArrayList();
                        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                        ((g70.f) jVar).getClass();
                        if (pp4.u.d(context, "android.permission.READ_CONTACTS", true)) {
                            Cursor cursorQuery = com.tencent.mm.sdk.platformtools.a3.f181960a.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, "contact_id=?", new String[]{str}, null);
                            if (cursorQuery != null) {
                                try {
                                    try {
                                        if (cursorQuery.moveToFirst()) {
                                            while (!cursorQuery.isAfterLast()) {
                                                arrayList.add(cursorQuery.getString(cursorQuery.getColumnIndex("data1")));
                                                cursorQuery.moveToNext();
                                            }
                                        }
                                    } catch (Exception e16) {
                                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallAddressBookInfoExtracter", "extractAddressItemFromCursor, error: %s, class: %s", e16.getMessage(), e16.getClass().getSimpleName());
                                    }
                                } finally {
                                    cursorQuery.close();
                                }
                            }
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallAddressBookInfoExtracter", "no contact permission", null);
                        }
                        item.f18725t = arrayList;
                    }
                    boolean zK0 = x8.K0(this.f134576t);
                    Context context2 = this.f134572p;
                    if (!zK0 && (x8.O0(this.f134576t.charAt(0)) || this.f134576t.startsWith("+"))) {
                        vVar2.f134554c.setText(es2.q.c(context2, w(item, this.f134576t), com.tencent.mm.sdk.platformtools.g5.e(this.f134576t)));
                        vVar2.f134553b.setText(es2.q.c(context2, item.field_systemAddressBookUsername, this.f134576t));
                    } else if (!x8.K0(this.f134576t) && !x8.O0(this.f134576t.charAt(0))) {
                        String str3 = item.field_systemAddressBookUsername;
                        String str4 = this.f134576t;
                        if (x8.K0(str4) || x8.K0(str3)) {
                            str4 = "";
                        } else if (!x8.A0(str4) && x8.w0(str4)) {
                            ArrayList arrayList2 = new ArrayList();
                            int i17 = 0;
                            while (i17 < str3.length()) {
                                int i18 = i17 + 1;
                                String strSubstring = str3.substring(i17, i18);
                                arrayList2.add(new u(this, yy0.k.a(strSubstring), strSubstring));
                                i17 = i18;
                            }
                            for (int i19 = 2; i19 <= str3.length(); i19++) {
                                for (int i26 = 0; i26 <= str3.length() - i19; i26++) {
                                    String strSubstring2 = str3.substring(i26, i26 + i19);
                                    arrayList2.add(new u(this, yy0.k.a(strSubstring2), strSubstring2));
                                }
                            }
                            int i27 = 0;
                            while (true) {
                                if (i27 >= arrayList2.size()) {
                                    break;
                                }
                                u uVar = (u) arrayList2.get(i27);
                                if (uVar.f134540a.contains(str4)) {
                                    str4 = uVar.f134541b;
                                    break;
                                }
                                i27++;
                            }
                        }
                        vVar2.f134553b.setText(es2.q.c(context2, str3, str4));
                        vVar2.f134554c.setText(w(item, this.f134576t));
                    } else if (x8.K0(this.f134576t)) {
                        vVar2.f134553b.setText(item.field_systemAddressBookUsername);
                    }
                }
                ImageView imageView = vVar2.f134552a;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    imageView.setTag(null);
                    imageView.setImageResource(R.drawable.c7l);
                    boolean zK02 = x8.K0(item.field_contactId);
                    c0 c0Var = this.f134571o;
                    if (!zK02 && !x8.K0(item.field_wechatUsername)) {
                        c0Var.d(item.field_contactId, item.field_wechatUsername, imageView);
                    } else if (!x8.K0(item.field_contactId)) {
                        c0Var.c(item.field_contactId, imageView);
                    } else if (!x8.K0(item.field_wechatUsername)) {
                        c0Var.f(item.field_wechatUsername, imageView);
                    }
                    if (!x8.K0(item.field_wechatUsername)) {
                        this.f134575s.add(item.field_wechatUsername);
                    }
                }
                vVar2.f134555d.setVisibility(8);
                String strV = v(item.field_sortKey);
                if (i16 != 0 && v(getItem(i16 - 1).field_sortKey).equals(strV)) {
                    vVar2.f134556e.setVisibility(8);
                    vVar2.f134556e.setText("");
                    vVar2.f134557f.setVisibility(8);
                } else {
                    vVar2.f134556e.setVisibility(0);
                    vVar2.f134556e.setText(strV);
                    vVar2.f134557f.setVisibility(8);
                }
            }
            View view3 = vVar2.f134559h;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallAddressAdapter", "handleAddresItem", "(ILcom/tencent/mm/plugin/ipcall/ui/IPCallAddressAdapter$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/ipcall/ui/IPCallAddressAdapter", "handleAddresItem", "(ILcom/tencent/mm/plugin/ipcall/ui/IPCallAddressAdapter$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            vVar2.f134558g.setVisibility(8);
            vVar2.f134558g.setOnClickListener(this.f134579w);
        }
        int i28 = i16 + 1;
        boolean z16 = getItem(i28) == null || getItem(i16) == null || v(getItem(i28).field_sortKey).equals(v(getItem(i16).field_sortKey));
        if (i28 == super.getCount() || !z16) {
            View view4 = vVar2.f134561j;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallAddressAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/ipcall/ui/IPCallAddressAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view5 = vVar2.f134561j;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallAddressAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/ipcall/ui/IPCallAddressAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return view2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return super.getViewTypeCount();
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        this.f134573q.clear();
        super.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        super.c();
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        boolean z16;
        Cursor cursorL;
        Object obj = null;
        int i16 = 0;
        if (this.f134577u) {
            this.f134578v = true;
            bz2.d dVarAa = com.tencent.mm.plugin.ipcall.model.r.aa();
            String str = this.f134576t;
            dVarAa.getClass();
            System.currentTimeMillis();
            int i17 = 0;
            while (true) {
                if (i17 >= str.length()) {
                    z16 = true;
                    break;
                } else {
                    if (!Character.isDigit(str.charAt(i17))) {
                        z16 = false;
                        break;
                    }
                    i17++;
                }
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.g5 g5Var = cz2.c.f207027a;
                ArrayList arrayList = new ArrayList();
                h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                ((g70.f) jVar).getClass();
                if (pp4.u.d(context, "android.permission.READ_CONTACTS", true)) {
                    Cursor cursorQuery = com.tencent.mm.sdk.platformtools.a3.f181960a.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, "data1 LIKE ?", new String[]{"%" + str + "%"}, null);
                    try {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                while (!cursorQuery.isAfterLast()) {
                                    arrayList.add(cursorQuery.getString(cursorQuery.getColumnIndex("contact_id")));
                                    cursorQuery.moveToNext();
                                }
                            }
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallAddressUtil", "getQueryPhoneNumberContactIdList error: %s", e16.getMessage());
                            if (cursorQuery != null) {
                            }
                        }
                        cursorQuery.close();
                    } catch (Throwable th6) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        throw th6;
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallAddressUtil", "no contact permission", null);
                }
                Cursor cursorD1 = dVarAa.d1(str);
                try {
                    try {
                        if (cursorD1.moveToFirst()) {
                            while (!cursorD1.isAfterLast()) {
                                arrayList.add(cursorD1.getString(cursorD1.getColumnIndex("contactId")));
                                cursorD1.moveToNext();
                            }
                        }
                    } catch (Throwable th7) {
                        if (cursorD1 != null) {
                            cursorD1.close();
                        }
                        throw th7;
                    }
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallAddressStorage", "getContactIdList error: %s", e17.getMessage());
                    if (cursorD1 != null) {
                    }
                }
                cursorD1.close();
                Iterator it = arrayList.iterator();
                String strSubstring = "";
                while (it.hasNext()) {
                    strSubstring = strSubstring + ((String) it.next()) + ",";
                }
                if (strSubstring.lastIndexOf(",") >= 0) {
                    strSubstring = strSubstring.substring(0, strSubstring.lastIndexOf(","));
                }
                String str2 = "(" + strSubstring + ")";
                cursorL = dVarAa.f18728d.l("IPCallAddressItem", bz2.d.f18727f, "contactId IN " + str2, null, null, null, "upper(sortKey) asc");
            } else {
                cursorL = dVarAa.d1(str);
            }
            System.currentTimeMillis();
            this.f134578v = false;
        } else {
            cursorL = com.tencent.mm.plugin.ipcall.model.r.aa().f18728d.l("IPCallAddressItem", bz2.d.f18727f, null, null, null, null, "upper(sortKey) asc");
        }
        if (cursorL != null) {
            cursorL.moveToFirst();
        }
        s(cursorL);
        if (j() != null) {
            Cursor cursorJ = j();
            try {
                if (cursorJ.moveToFirst()) {
                    while (!cursorJ.isAfterLast()) {
                        bz2.c cVar = new bz2.c();
                        cVar.convertFrom(cursorJ);
                        String strV = v(cVar.field_sortKey);
                        HashMap map = this.f134574r;
                        if (i16 == 0) {
                            map.put(strV, Integer.valueOf(i16));
                        } else if (obj != null && !strV.equals(obj)) {
                            map.put(strV, Integer.valueOf(i16));
                        }
                        i16++;
                        cursorJ.moveToNext();
                        obj = strV;
                    }
                }
            } catch (Exception e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallAddressAdapter", "initSectionPosMap error: %s", e18.getMessage());
            }
        }
    }

    public int t() {
        return super.getCount();
    }

    @Override // com.tencent.mm.ui.r9, android.widget.Adapter
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public bz2.c getItem(int i16) {
        return (bz2.c) super.getItem(i16);
    }

    public final String v(String str) {
        return x8.K0(str) ? "" : str.startsWith(bz2.b.f18722a) ? "#" : str.toUpperCase().substring(0, 1);
    }

    public final String w(bz2.c cVar, String str) {
        ArrayList arrayList;
        if (cVar == null || (arrayList = cVar.f18725t) == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str2.contains(str)) {
                return str2;
            }
        }
        return null;
    }
}
