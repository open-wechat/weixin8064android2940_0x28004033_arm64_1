package com.tencent.mm.plugin.nearlife.ui;

import android.content.Context;
import android.view.View;
import android.widget.BaseAdapter;
import com.tencent.mm.sdk.platformtools.BackwardSupportUtil$ExifHelper$LatLongData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import wq4.nh5;
import wq4.oh5;
import wq4.qv3;

/* loaded from: classes13.dex */
public abstract class a extends BaseAdapter {

    /* renamed from: d */
    public final boolean f143474d;

    /* renamed from: e */
    public final String f143475e;

    /* renamed from: f */
    public final Context f143476f;

    /* renamed from: i */
    public ArrayList f143479i;

    /* renamed from: p */
    public BackwardSupportUtil$ExifHelper$LatLongData f143483p;

    /* renamed from: t */
    public final View.OnClickListener f143487t;

    /* renamed from: g */
    public final ArrayList f143477g = new ArrayList();

    /* renamed from: h */
    public final HashSet f143478h = new HashSet();

    /* renamed from: q */
    public boolean f143484q = true;

    /* renamed from: r */
    public String f143485r = "";

    /* renamed from: s */
    public int f143486s = 0;

    /* renamed from: m */
    public final Map f143480m = new HashMap();

    /* renamed from: n */
    public final Map f143481n = new HashMap();

    /* renamed from: o */
    public final Map f143482o = new HashMap();

    public a(Context context, View.OnClickListener onClickListener, String str, boolean z16) {
        this.f143474d = false;
        this.f143475e = "";
        this.f143479i = null;
        this.f143476f = context;
        this.f143487t = onClickListener;
        this.f143475e = str;
        this.f143474d = z16;
        this.f143479i = new ArrayList();
    }

    public static String f(List list) {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i16 = 0; i16 < list.size(); i16++) {
            oh5 oh5Var = (oh5) list.get(i16);
            if (oh5Var != null && (str = oh5Var.f406577d) != null && !str.equals("") && !oh5Var.f406577d.toLowerCase().equals("null")) {
                stringBuffer.append(oh5Var.f406577d);
                if (i16 < list.size() - 1) {
                    stringBuffer.append("\u00b7");
                }
            }
        }
        return stringBuffer.toString();
    }

    public void a(vb3.i iVar, int i16) {
        HashSet hashSet = this.f143478h;
        if (hashSet.contains(iVar.f380845b)) {
            return;
        }
        ArrayList arrayList = this.f143477g;
        if (i16 <= arrayList.size()) {
            arrayList.add(i16, iVar);
            hashSet.add(iVar.f380845b);
            ((HashMap) this.f143482o).put(iVar.f380845b, this.f143483p);
        }
    }

    public void c() {
        this.f143477g.clear();
        this.f143478h.clear();
        ((HashMap) this.f143481n).clear();
        ((HashMap) this.f143480m).clear();
        ((HashMap) this.f143482o).clear();
        this.f143486s = 0;
        notifyDataSetChanged();
    }

    public boolean d() {
        Iterator it = this.f143479i.iterator();
        while (it.hasNext()) {
            if (g((BackwardSupportUtil$ExifHelper$LatLongData) it.next()) > 0) {
                return true;
            }
        }
        return this.f143484q && g(this.f143483p) > 0;
    }

    public int g(BackwardSupportUtil$ExifHelper$LatLongData backwardSupportUtil$ExifHelper$LatLongData) {
        Map map = this.f143481n;
        if (((HashMap) map).containsKey(backwardSupportUtil$ExifHelper$LatLongData)) {
            return ((Integer) ((HashMap) map).get(backwardSupportUtil$ExifHelper$LatLongData)).intValue();
        }
        return 1;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f143477g.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    public int h(String str) {
        Iterator it = this.f143477g.iterator();
        int i16 = -1;
        while (it.hasNext()) {
            i16++;
            if (((vb3.i) it.next()).f380845b.equals(str)) {
                break;
            }
        }
        return i16;
    }

    @Override // android.widget.Adapter
    /* renamed from: j */
    public vb3.i getItem(int i16) {
        if (i16 >= 0) {
            ArrayList arrayList = this.f143477g;
            if (i16 < arrayList.size()) {
                return (vb3.i) arrayList.get(i16);
            }
        }
        return new vb3.i("", new qv3());
    }

    public void k(BackwardSupportUtil$ExifHelper$LatLongData backwardSupportUtil$ExifHelper$LatLongData, int i16, nh5 nh5Var) {
        BackwardSupportUtil$ExifHelper$LatLongData backwardSupportUtil$ExifHelper$LatLongData2;
        float f16 = backwardSupportUtil$ExifHelper$LatLongData.f181919d;
        if (nh5Var != null) {
            int i17 = nh5Var.f405658d;
        }
        if (this.f143479i.contains(backwardSupportUtil$ExifHelper$LatLongData) || ((backwardSupportUtil$ExifHelper$LatLongData2 = this.f143483p) != null && backwardSupportUtil$ExifHelper$LatLongData2.equals(backwardSupportUtil$ExifHelper$LatLongData))) {
            ((HashMap) this.f143481n).put(backwardSupportUtil$ExifHelper$LatLongData, Integer.valueOf(i16));
            ((HashMap) this.f143480m).put(backwardSupportUtil$ExifHelper$LatLongData, nh5Var);
        }
    }
}
