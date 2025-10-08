package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.database.Cursor;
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
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes10.dex */
public class j3 extends r9 implements rt.e0 {

    /* renamed from: o */
    public final c0 f134403o;

    /* renamed from: p */
    public final HashMap f134404p;

    /* renamed from: q */
    public ArrayList f134405q;

    /* renamed from: r */
    public final HashSet f134406r;

    /* renamed from: s */
    public final View.OnClickListener f134407s;

    public j3(Context context) {
        super(context, null);
        this.f134404p = new HashMap();
        this.f134406r = new HashSet();
        this.f134407s = new g3(this);
        r(true);
        this.f134403o = new c0(context);
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.da().a(this);
    }

    @Override // rt.e0
    public void U(String str) {
        if (this.f134406r.contains(str)) {
            com.tencent.mm.sdk.platformtools.x3.h(new h3(this));
        }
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
        if (this.f134405q == null) {
            t();
        }
        ArrayList arrayList = this.f134405q;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        return super.getItemViewType(i16);
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        bz2.c cVarR0;
        if (view == null) {
            view = LayoutInflater.from(this.f196425e).inflate(R.layout.blx, viewGroup, false);
            i3 i3Var = new i3(this, null);
            i3Var.f134394k = view.findViewById(R.id.hhq);
            i3Var.f134395l = view.findViewById(R.id.d1f);
            i3Var.f134384a = (ImageView) view.findViewById(R.id.a_4);
            i3Var.f134385b = (TextView) view.findViewById(R.id.kbq);
            i3Var.f134386c = (TextView) view.findViewById(R.id.kuz);
            i3Var.f134387d = (LinearLayout) view.findViewById(R.id.llw);
            i3Var.f134388e = (TextView) view.findViewById(R.id.lm6);
            i3Var.f134389f = (TextView) view.findViewById(R.id.lm8);
            i3Var.f134390g = (TextView) view.findViewById(R.id.n1);
            i3Var.f134391h = (TextView) view.findViewById(R.id.mr);
            i3Var.f134392i = (ImageView) view.findViewById(R.id.ms);
            View viewFindViewById = view.findViewById(R.id.hhw);
            i3Var.f134393j = viewFindViewById;
            viewFindViewById.setClickable(true);
            i3Var.f134396m = (ImageView) view.findViewById(R.id.d0v);
            view.setTag(i3Var);
        }
        i3 i3Var2 = (i3) view.getTag();
        i3Var2.f134393j.setClickable(true);
        i3Var2.f134393j.setTag(Integer.valueOf(i16));
        i3Var2.f134396m.setVisibility(8);
        if (p(i16)) {
            i3Var2.f134385b.setVisibility(8);
            i3Var2.f134386c.setVisibility(8);
            i3Var2.f134387d.setVisibility(8);
            i3Var2.f134384a.setVisibility(8);
            i3Var2.f134384a.setTag(null);
            i3Var2.f134391h.setVisibility(8);
            i3Var2.f134390g.setVisibility(8);
            i3Var2.f134392i.setVisibility(8);
        } else {
            bz2.l lVar = (bz2.l) this.f134405q.get(i16);
            if (lVar != null) {
                if (i16 == 0) {
                    i3Var2.f134391h.setVisibility(0);
                    i3Var2.f134390g.setVisibility(8);
                    i3Var2.f134391h.setText(this.f196425e.getString(R.string.g4a));
                } else {
                    i3Var2.f134391h.setVisibility(8);
                    i3Var2.f134390g.setVisibility(8);
                }
                i3Var2.f134396m.setVisibility(0);
                i3Var2.f134385b.setVisibility(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) i3Var2.f134394k.getLayoutParams();
                layoutParams.height = (int) i3Var2.f134386c.getContext().getResources().getDimension(R.dimen.le);
                i3Var2.f134394k.setLayoutParams(layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) i3Var2.f134384a.getLayoutParams();
                layoutParams2.height = (int) i3Var2.f134384a.getContext().getResources().getDimension(R.dimen.af3);
                layoutParams2.width = (int) i3Var2.f134384a.getContext().getResources().getDimension(R.dimen.af3);
                i3Var2.f134384a.setLayoutParams(layoutParams2);
                long j16 = lVar.field_addressId;
                if (j16 > 0) {
                    HashMap map = this.f134404p;
                    cVarR0 = map.containsKey(Long.valueOf(j16)) ? (bz2.c) map.get(Long.valueOf(lVar.field_addressId)) : com.tencent.mm.plugin.ipcall.model.r.aa().R0(lVar.field_addressId);
                    if (cVarR0 != null) {
                        map.put(Long.valueOf(lVar.field_addressId), cVarR0);
                        i3Var2.f134385b.setText(cVarR0.field_systemAddressBookUsername);
                    }
                } else {
                    i3Var2.f134385b.setText(cz2.c.c(lVar.field_phonenumber));
                    cVarR0 = null;
                }
                i3Var2.f134386c.setVisibility(8);
                i3Var2.f134387d.setVisibility(0);
                i3Var2.f134389f.setText(cz2.f.b(lVar.field_calltime));
                long j17 = lVar.field_duration;
                if (j17 > 0) {
                    i3Var2.f134388e.setText(cz2.f.a(j17));
                } else {
                    i3Var2.f134388e.setText(cz2.f.h(lVar.field_status));
                }
                ImageView imageView = i3Var2.f134384a;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    imageView.setTag(null);
                    imageView.setImageResource(R.drawable.c7l);
                    if (cVarR0 != null) {
                        boolean zK0 = x8.K0(cVarR0.field_contactId);
                        c0 c0Var = this.f134403o;
                        if (!zK0 && !x8.K0(cVarR0.field_wechatUsername)) {
                            c0Var.d(cVarR0.field_contactId, cVarR0.field_wechatUsername, imageView);
                        } else if (!x8.K0(cVarR0.field_contactId)) {
                            c0Var.c(cVarR0.field_contactId, imageView);
                        } else if (!x8.K0(cVarR0.field_wechatUsername)) {
                            c0Var.f(cVarR0.field_wechatUsername, imageView);
                        }
                        if (!x8.K0(cVarR0.field_wechatUsername)) {
                            this.f134406r.add(cVarR0.field_wechatUsername);
                        }
                    }
                }
            }
            View view2 = i3Var2.f134393j;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallRecentRecordAdapter", "handleRencetContactView", "(ILcom/tencent/mm/plugin/ipcall/ui/IPCallRecentRecordAdapter$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/ipcall/ui/IPCallRecentRecordAdapter", "handleRencetContactView", "(ILcom/tencent/mm/plugin/ipcall/ui/IPCallRecentRecordAdapter$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            i3Var2.f134392i.setVisibility(0);
            i3Var2.f134393j.setOnClickListener(this.f134407s);
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return super.getViewTypeCount();
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        t();
        this.f134404p.clear();
        super.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        t();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        t();
    }

    /* JADX WARN: Finally extract failed */
    public final void t() {
        System.currentTimeMillis();
        bz2.m mVarBa = com.tencent.mm.plugin.ipcall.model.r.Ba();
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, -30);
        long timeInMillis = calendar.getTimeInMillis();
        ht4.i0 i0Var = mVarBa.f18744d;
        String[] strArr = bz2.m.f18743f;
        Cursor cursorL = i0Var.l("IPCallRecord", strArr, "calltime>=?", new String[]{timeInMillis + ""}, "addressId, phonenumber", null, "calltime desc");
        if (cursorL.getCount() < 30) {
            cursorL.close();
            cursorL = com.tencent.mm.plugin.ipcall.model.r.Ba().f18744d.l("IPCallRecord", strArr, null, null, "addressId, phonenumber", null, "calltime desc");
        }
        System.currentTimeMillis();
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            try {
                if (cursorL.moveToFirst()) {
                    while (!cursorL.isAfterLast() && arrayList.size() <= 30) {
                        bz2.l lVar = new bz2.l();
                        lVar.convertFrom(cursorL);
                        if (lVar.field_addressId != -1) {
                            if (!map.containsKey(lVar.field_addressId + "")) {
                                map.put(lVar.field_addressId + "", lVar);
                                arrayList.add(lVar);
                            }
                        } else {
                            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                            String strE = cz2.c.e(context, lVar.field_phonenumber);
                            bz2.c cVarS0 = com.tencent.mm.plugin.ipcall.model.r.aa().S0(!x8.K0(strE) ? qo4.b.c(strE, context) : null);
                            if (cVarS0 != null) {
                                ht4.i0 i0Var2 = com.tencent.mm.plugin.ipcall.model.r.Ba().f18744d;
                                long jN = i0Var2 instanceof xu4.a0 ? ((xu4.a0) i0Var2).n() : -1L;
                                Cursor cursorL2 = com.tencent.mm.plugin.ipcall.model.r.Ba().f18744d.l("IPCallRecord", bz2.m.f18743f, "phonenumber=?", new String[]{lVar.field_phonenumber}, null, null, "calltime desc");
                                if (cursorL2.moveToFirst()) {
                                    while (!cursorL2.isAfterLast()) {
                                        bz2.l lVar2 = new bz2.l();
                                        lVar2.convertFrom(cursorL2);
                                        lVar2.field_addressId = cVarS0.systemRowid;
                                        com.tencent.mm.plugin.ipcall.model.r.Ba().G0(lVar2);
                                        cursorL2.moveToNext();
                                    }
                                }
                                ht4.i0 i0Var3 = com.tencent.mm.plugin.ipcall.model.r.Ba().f18744d;
                                if ((i0Var3 instanceof xu4.a0) && jN != -1) {
                                    ((xu4.a0) i0Var3).h(jN);
                                }
                                if (!map.containsKey(lVar.field_addressId + "")) {
                                    map.put(lVar.field_addressId + "", lVar);
                                    arrayList.add(lVar);
                                }
                            } else if (!map.containsKey(lVar.field_phonenumber)) {
                                map.put(lVar.field_phonenumber, lVar);
                                arrayList.add(lVar);
                            }
                        }
                        cursorL.moveToNext();
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallRecordStorageLogic", "getRecentRecordGroupByUser error: %s", e16.getMessage());
            }
            cursorL.close();
            System.currentTimeMillis();
            this.f134405q = arrayList;
        } catch (Throwable th6) {
            cursorL.close();
            throw th6;
        }
    }
}
