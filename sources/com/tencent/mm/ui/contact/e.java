package com.tencent.mm.ui.contact;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.os.Looper;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.base.MMSlideDelView;
import com.tencent.mm.ui.base.NoMeasuredTextView;
import com.tencent.mm.ui.chatting.view.AvatarImageView;
import com.tencent.mm.ui.contact.AddressUI;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/* loaded from: classes7.dex */
public class e extends com.tencent.mm.ui.l3 implements ht4.x0 {
    public final String A;
    public int[] B;
    public String[] C;
    public tw4.f6 D;
    public tw4.b6 E;
    public final tw4.c6 F;
    public AddressUI.AddressUIFragment G;
    public final Set H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public final boolean f193744J;
    public final boolean K;
    public boolean L;
    public final WeakReference M;
    public final LinkedList N;
    public boolean P;
    public final HashMap Q;
    public final tw4.w8 R;
    public final SparseArray S;
    public final HashSet T;

    /* renamed from: w, reason: collision with root package name */
    public final String f193745w;

    /* renamed from: x, reason: collision with root package name */
    public final String f193746x;

    /* renamed from: y, reason: collision with root package name */
    public List f193747y;

    /* renamed from: z, reason: collision with root package name */
    public final int f193748z;

    static {
        is4.a.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.color.f36248yk);
        is4.a.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.color.f36062tk);
    }

    public e(Context context, String str, String str2, int i16, boolean z16) {
        super(true, context, 5000);
        this.f193745w = null;
        this.f193746x = null;
        this.f193747y = null;
        this.A = "";
        this.F = MMSlideDelView.getItemStatusCallBack();
        this.H = new HashSet();
        this.I = 0;
        this.f193744J = true;
        this.K = false;
        this.L = false;
        this.N = new LinkedList();
        this.Q = new HashMap();
        this.R = new b(this);
        this.S = new SparseArray();
        new SparseArray();
        this.T = new HashSet();
        new HashMap();
        this.M = new WeakReference(context);
        this.f195897h = com.tencent.mm.sdk.platformtools.a3.f181960a;
        this.f193745w = str;
        this.f193746x = str2;
        this.f193748z = i16;
        this.K = z16;
        new LinkedList();
        new LinkedList();
        nt0.w1.s();
        this.f195893d = "MiscroMsg.AddressDrawWithCacheAdapter";
    }

    public void A(com.tencent.mm.storage.g gVar, d dVar) {
        CharSequence charSequenceIa = null;
        if (com.tencent.mm.storage.d3.d4(gVar.e())) {
            String strNa = ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(gVar.field_openImAppid, gVar.field_descWordingId);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strNa)) {
                dVar.f193719b.g(null, 0, 0);
            } else {
                if ("3552365301".equals(gVar.field_openImAppid)) {
                    strNa = "@" + strNa;
                }
                dVar.f193719b.g(strNa, R.color.f36121v8, 14);
            }
        } else {
            dVar.f193719b.g(null, 0, 0);
        }
        if (com.tencent.mm.storage.d3.h4(gVar.e()) || nt0.b2.C(gVar.e())) {
            dVar.f193719b.setCompoundRightDrawablesWithIntrinsicBounds(R.raw.open_im_main_logo);
            dVar.f193719b.setDrawRightDrawable(true);
        } else {
            NoMeasuredTextView noMeasuredTextView = dVar.f193719b;
            if (noMeasuredTextView.G) {
                noMeasuredTextView.setDrawRightDrawable(false);
            }
        }
        try {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = this.f195897h;
            String strC = gVar.c();
            String strE = gVar.e();
            if (strC == null || strC.length() <= 0) {
                strC = strE;
            }
            charSequenceIa = ((w90.e) xVar).Ia(context, strC, is4.a.h(this.f195897h, R.dimen.f36708ia));
        } catch (Exception unused) {
        }
        if (charSequenceIa == null) {
            charSequenceIa = "";
        }
        dVar.f193719b.setText(charSequenceIa);
        ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Ra(dVar.f193719b, gVar.e(), s44.c.CONTACT_LIST);
    }

    public void B(com.tencent.mm.storage.g gVar, d dVar) {
        try {
            dVar.f193722e.setText((CharSequence) null);
            dVar.f193722e.setVisibility(8);
        } catch (Throwable unused) {
        }
    }

    public final boolean C() {
        String str = this.f193745w;
        return str.equals("@micromsg.qq.com") || str.equals("@all.contact.without.chatroom") || str.equals("@all.contact.without.chatroom.without.openim");
    }

    public Cursor D() {
        System.currentTimeMillis();
        LinkedList linkedList = new LinkedList();
        linkedList.add("weixin");
        Cursor cursorA = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).A(this.f193745w, this.f193746x, this.f193747y, linkedList, C(), this.K);
        ((rd5.t0) rd5.t0.f344539d).g(new c(this, linkedList));
        System.currentTimeMillis();
        return cursorA;
    }

    public String E(com.tencent.mm.storage.g gVar, int i16) {
        if (i16 < this.I) {
            return H(R.string.f45871ex);
        }
        int i17 = gVar.field_showHead;
        if (i17 == 31) {
            return "";
        }
        if (i17 == 123) {
            return "#";
        }
        if (i17 == 33) {
            return H(R.string.f45835ds);
        }
        if (i17 == 43) {
            return H(R.string.i4y);
        }
        if (i17 == 32) {
            return H(R.string.f45871ex);
        }
        SparseArray sparseArray = this.S;
        String str = (String) sparseArray.get(i17);
        if (str != null) {
            return str;
        }
        String strValueOf = String.valueOf((char) gVar.field_showHead);
        sparseArray.put(gVar.field_showHead, strValueOf);
        return strValueOf;
    }

    @Override // com.tencent.mm.ui.l3
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public com.tencent.mm.storage.g getItem(int i16) {
        return (com.tencent.mm.storage.g) super.getItem(i16);
    }

    public int G(com.tencent.mm.storage.g gVar, int i16) {
        if (i16 < this.I) {
            return 32;
        }
        if (gVar != null) {
            return gVar.field_showHead;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddressAdapter", "contact is null, position:%d", Integer.valueOf(i16));
        return -1;
    }

    public final String H(int i16) {
        SparseArray sparseArray = this.S;
        String str = (String) sparseArray.get(i16);
        if (str != null) {
            return str;
        }
        String string = this.f195897h.getString(i16);
        sparseArray.put(i16, string);
        return string;
    }

    public final void I(d dVar) {
        dVar.f193724g.setVisibility(8);
        dVar.f193718a.setVisibility(8);
        dVar.f193723f.setVisibility(8);
    }

    public void J() {
        this.T.clear();
        this.f195894e = false;
        com.tencent.mm.sdk.platformtools.m2.j(this.f195893d, "new cursor pasue", null);
    }

    public void K() {
        int count = getCount();
        if (count == 0) {
            return;
        }
        this.I = l(0);
        com.tencent.mm.ui.g3 g3Var = this.f195895f;
        if (g3Var == null ? false : g3Var.f439830a.s()) {
            System.currentTimeMillis();
            HashSet hashSet = new HashSet();
            this.B = new int[30];
            this.C = new String[30];
            int i16 = 0;
            for (int i17 = this.I; i17 < count; i17++) {
                com.tencent.mm.storage.g item = getItem(i17);
                if (item != null) {
                    String strE = E(item, i17);
                    if (hashSet.add(strE)) {
                        this.B[i16] = i17 - this.I;
                        this.C[i16] = strE;
                        i16++;
                    }
                }
            }
            System.currentTimeMillis();
        } else {
            System.currentTimeMillis();
            List list = this.f193747y;
            String str = this.f193745w;
            String str2 = this.f193746x;
            String str3 = this.A;
            this.B = nt0.b2.u(null, str, str2, list, str3);
            this.C = nt0.b2.w(null, str, str2, str3, this.f193747y);
            System.currentTimeMillis();
        }
        HashSet hashSet2 = (HashSet) this.H;
        hashSet2.clear();
        int[] iArr = this.B;
        if (iArr != null) {
            for (int i18 : iArr) {
                hashSet2.add(Integer.valueOf(i18 - 1));
            }
        }
    }

    public void L(List list) {
        int i16 = this.f193748z;
        if (i16 != 2) {
            list.add(nt0.w1.s());
        }
        com.tencent.mm.storage.g9 g9VarE0 = ((com.tencent.mm.storage.h9) nt0.n8.b().z()).e0("@t.qq.com");
        if (g9VarE0 != null) {
            list.add(g9VarE0.f183412b);
        }
        if (i16 == 3 || i16 == 5 || i16 == 4 || i16 == 1 || i16 == 0) {
            Set set = nt0.b2.f314095a;
            com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
            o3VarFa.getClass();
            Cursor cursorA = ((xu4.a0) o3VarFa.f183662d).a("select username from rcontact where " + com.tencent.mm.storage.o3.M(), null, 2);
            ArrayList arrayList = new ArrayList();
            if (cursorA != null) {
                if (cursorA.moveToFirst()) {
                    do {
                        arrayList.add(cursorA.getString(0));
                    } while (cursorA.moveToNext());
                }
                cursorA.close();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                list.add((String) it.next());
            }
        }
        list.add("blogapp");
        this.f193747y = list;
    }

    @Override // com.tencent.mm.ui.l3
    public yu4.e f() {
        return (yu4.e) D();
    }

    public void g(int i16, ht4.y0 y0Var, Object obj) {
        AddressUI.AddressUIFragment addressUIFragment;
        if (obj != null && (obj instanceof String) && y0Var == nt0.n8.b().r()) {
            String str = (String) obj;
            if (com.tencent.mm.storage.d3.u4(str) || this.T.contains(str)) {
                return;
            }
            s(str, 2);
            if (!this.L || (addressUIFragment = this.G) == null) {
                return;
            }
            addressUIFragment.K = true;
        }
    }

    @Override // com.tencent.mm.ui.l3, android.widget.Adapter
    public int getCount() {
        return super.getCount();
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        d dVar;
        WeakReference weakReference = this.M;
        Context context = (Context) weakReference.get();
        if (context == null) {
            return view;
        }
        boolean z16 = this.P;
        LinkedList linkedList = this.N;
        if (!z16) {
            for (int i17 = 0; i17 < 8; i17++) {
                linkedList.add(ad.b(context).inflate(R.layout.f44087dg, (ViewGroup) null));
            }
            this.P = true;
        }
        com.tencent.mm.storage.g item = getItem(i16);
        if (view == null) {
            if (linkedList.size() > 0) {
                view = (View) linkedList.getFirst();
                linkedList.removeFirst();
            } else {
                view = View.inflate(context, R.layout.f44087dg, null);
            }
            dVar = new d();
            dVar.f193718a = (TextView) view.findViewById(R.id.cfx);
            NoMeasuredTextView noMeasuredTextView = (NoMeasuredTextView) view.findViewById(R.id.k3e);
            dVar.f193719b = noMeasuredTextView;
            noMeasuredTextView.setLayoutCallback(this.R);
            dVar.f193719b.i(0, is4.a.h(this.f195897h, R.dimen.f36708ia));
            dVar.f193719b.setShouldEllipsize(true);
            if (dVar.f193719b.getPaint() != null) {
                oj.o0(dVar.f193719b.getPaint(), 0.1f);
            }
            dVar.f193719b.setTextColor(is4.a.e(this.f195897h, R.color.a0c));
            dVar.f193719b.setGravity(16);
            dVar.f193720c = (ImageView) view.findViewById(R.id.f39487mt);
            dVar.f193721d = view.findViewById(R.id.f40556cg5);
            dVar.f193722e = (TextView) view.findViewById(R.id.kjo);
            dVar.f193723f = (CategoryTipView) view.findViewById(R.id.cfy);
            dVar.f193724g = (ViewGroup) view.findViewById(R.id.cfw);
            ViewGroup.LayoutParams layoutParams = dVar.f193721d.getLayoutParams();
            layoutParams.height = (int) (is4.a.f(this.f195897h, R.dimen.f36428ao) * is4.a.A(this.f195897h));
            dVar.f193721d.setLayoutParams(layoutParams);
            view.setTag(dVar);
        } else {
            dVar = (d) view.getTag();
        }
        if (item != null) {
            int i18 = i16 - 1;
            com.tencent.mm.storage.g item2 = getItem(i18);
            int i19 = i16 + 1;
            com.tencent.mm.storage.g item3 = getItem(i19);
            int iG = item2 == null ? -1 : G(item2, i18);
            int iG2 = G(item, i16);
            if (item3 != null) {
                G(item3, i19);
            }
            dVar.f193723f.setTag(Integer.valueOf(iG2));
            if (this.f193744J && i16 >= 0 && iG2 != iG) {
                String strE = E(item, i16);
                if (com.tencent.mm.sdk.platformtools.x8.K0(strE)) {
                    I(dVar);
                } else {
                    dVar.f193724g.setVisibility(0);
                    dVar.f193718a.setVisibility(0);
                    dVar.f193718a.setText(strE);
                    CategoryTipView categoryTipView = dVar.f193723f;
                    ((p14.e) ((q14.f) bv4.n0.c(q14.f.class))).getClass();
                    categoryTipView.a(v14.i.f377855b);
                }
            } else {
                I(dVar);
            }
            String strE2 = E(item, i16);
            String strE3 = item3 == null ? null : E(item3, i19);
            int paddingLeft = dVar.f193721d.getPaddingLeft();
            Activity activity = (Activity) weakReference.get();
            if (strE2 == null || strE2.equals(strE3)) {
                dVar.f193719b.setBackground(lk.d(activity, R.attr.f35164gp));
                dVar.f193721d.setBackground(null);
            } else {
                dVar.f193719b.setBackground(null);
                dVar.f193721d.setBackground(lk.d(activity, R.attr.f35164gp));
            }
            dVar.f193721d.setPadding(paddingLeft, 0, 0, 0);
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(dVar.f193720c, item.e());
            A(item, dVar);
            B(item, dVar);
            ((AvatarImageView) dVar.f193720c).getClass();
            ((AvatarImageView) dVar.f193720c).setTag(item.e());
        }
        dVar.f193720c.setOnClickListener(new a(this));
        return view;
    }

    @Override // com.tencent.mm.ui.l3
    public com.tencent.mm.ui.g3 h(yu4.e eVar) {
        return Looper.myLooper() != Looper.getMainLooper() ? new com.tencent.mm.ui.g3(this, eVar) : new com.tencent.mm.ui.g3(this, eVar, true);
    }

    @Override // com.tencent.mm.ui.l3
    public yu4.a j() {
        return new com.tencent.mm.storage.g();
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        nt0.w1.s();
        if (this.B == null) {
            K();
        }
        if (getCount() == 0) {
            super.notifyDataSetChanged();
            return;
        }
        int iL = l(0);
        this.I = iL;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddressAdapter", "newcursor favourCount %d", Integer.valueOf(iL));
        super.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.l3
    public ArrayList u(ArrayList arrayList) {
        System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            arrayList2.add((String) arrayList.get(i16));
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        com.tencent.mm.storage.o3 o3Var = (com.tencent.mm.storage.o3) nt0.n8.b().r();
        o3Var.getClass();
        nh5.a.g(null, arrayList2.size() > 0);
        StringBuilder sb6 = new StringBuilder("select username ,nickname ,alias,conRemark,verifyFlag,showHead,weiboFlag,rowid ,deleteFlag,lvbuff,descWordingId,openImAppid from rcontact  where username IN (");
        for (int i17 = 0; i17 < arrayList2.size(); i17++) {
            if (i17 == arrayList2.size() - 1) {
                sb6.append(" '");
                sb6.append((String) arrayList2.get(i17));
                sb6.append("'");
            } else {
                sb6.append(" '");
                sb6.append((String) arrayList2.get(i17));
                sb6.append("',");
            }
        }
        sb6.append(" ) order by showHead asc,  case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc,  upper(username) asc ");
        Cursor cursorA = ((xu4.a0) o3Var.f183662d).a(sb6.toString(), null, 0);
        while (cursorA.moveToNext()) {
            com.tencent.mm.storage.g gVar = new com.tencent.mm.storage.g();
            gVar.a(cursorA);
            arrayList3.add(gVar);
        }
        cursorA.close();
        System.currentTimeMillis();
        return arrayList3;
    }

    @Override // com.tencent.mm.ui.l3
    public SparseArray[] w(HashSet hashSet, SparseArray[] sparseArrayArr) {
        Cursor cursorA;
        SparseArray[] sparseArrayArr2 = new SparseArray[sparseArrayArr.length];
        LinkedList linkedList = new LinkedList();
        linkedList.add("weixin");
        System.currentTimeMillis();
        com.tencent.mm.storage.h7 h7VarR = nt0.n8.b().r();
        List list = this.f193747y;
        boolean zC = C();
        com.tencent.mm.storage.o3 o3Var = (com.tencent.mm.storage.o3) h7VarR;
        String str = "select username from rcontact " + o3Var.I(this.f193745w, this.f193746x, list) + o3Var.N(linkedList) + " order by showHead asc,  case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc,  upper(username) asc ";
        ht4.i0 i0Var = o3Var.f183662d;
        if (zC) {
            yu4.k[] kVarArr = new yu4.k[2];
            StringBuilder sb6 = new StringBuilder("select username from rcontact ");
            sb6.append(o3Var.G(list, this.K));
            com.tencent.mm.sdk.platformtools.u2 u2Var = com.tencent.mm.storage.d3.F2;
            sb6.append(" order by case when verifyFlag & 8 != 0 then 0 else 1 end , showHead asc,  case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc,  upper(username) asc ");
            xu4.a0 a0Var = (xu4.a0) i0Var;
            Cursor cursorA2 = a0Var.a(sb6.toString(), null, 4);
            Cursor cursorA3 = a0Var.a(str, null, 4);
            if ((cursorA2 instanceof yu4.k) && (cursorA3 instanceof yu4.k)) {
                kVarArr[0] = (yu4.k) cursorA2;
                kVarArr[1] = (yu4.k) cursorA3;
                cursorA = new yu4.g(kVarArr);
            } else {
                cursorA = xu4.d.a();
            }
        } else {
            cursorA = ((xu4.a0) i0Var).a(str, null, 0);
        }
        if (cursorA instanceof yu4.g) {
            yu4.e[] eVarArr = ((yu4.g) cursorA).f439815f;
            int length = eVarArr.length;
            for (int i16 = 0; i16 < length; i16++) {
                eVarArr[i16].H1(5000);
                sparseArrayArr2[i16] = new SparseArray();
                int i17 = 0;
                while (eVarArr[i16].moveToNext()) {
                    sparseArrayArr2[i16].put(i17, eVarArr[i16].getString(0));
                    i17++;
                }
            }
            this.I = eVarArr[0].getCount();
        } else {
            sparseArrayArr2[0] = new SparseArray();
            int i18 = 0;
            while (cursorA.moveToNext()) {
                sparseArrayArr2[0].put(i18, cursorA.getString(0));
                i18++;
            }
        }
        cursorA.close();
        System.currentTimeMillis();
        return sparseArrayArr2;
    }
}
