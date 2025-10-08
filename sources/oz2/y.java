package oz2;

import android.database.Cursor;
import android.util.SparseArray;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactEditLabel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class y extends com.tencent.mm.ui.contact.z4 {

    /* renamed from: n */
    public Cursor f323477n;

    /* renamed from: o */
    public final HashMap f323478o;

    /* renamed from: p */
    public final SparseArray f323479p;

    /* renamed from: q */
    public String f323480q;

    /* renamed from: r */
    public final LinkedList f323481r;

    /* renamed from: s */
    public final /* synthetic */ ContactEditLabel f323482s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(ContactEditLabel contactEditLabel, com.tencent.mm.ui.contact.k4 activity) {
        super(activity, null, true, false);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f323482s = contactEditLabel;
        this.f323478o = new HashMap();
        this.f323479p = new SparseArray();
        this.f323480q = "";
        this.f323481r = new LinkedList();
        s();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        int count;
        Cursor cursor = this.f323477n;
        if (cursor == null) {
            count = 0;
        } else {
            kotlin.jvm.internal.o.d(cursor);
            count = cursor.getCount();
        }
        SparseArray sparseArray = this.f323479p;
        return count + (sparseArray != null ? sparseArray.size() : 0) + 4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        com.tencent.mm.ui.contact.item.u uVar;
        com.tencent.mm.ui.contact.item.u uVar2;
        ContactEditLabel contactEditLabel = this.f323482s;
        if (i16 == 0) {
            String string = contactEditLabel.getString(R.string.hl4);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            com.tencent.mm.ui.contact.item.n0 n0Var = new com.tencent.mm.ui.contact.item.n0(i16);
            n0Var.f193980x = string;
            uVar = n0Var;
        } else {
            if (i16 == 1) {
                String str = contactEditLabel.f134720i;
                kotlin.jvm.internal.o.d(str);
                u4 u4Var = new u4(i16, str);
                u4Var.F = new x(contactEditLabel);
                uVar2 = u4Var;
            } else if (i16 == 2) {
                String str2 = "\u6807\u7b7e\u6210\u5458 (" + contactEditLabel.f134726r.size() + ')';
                com.tencent.mm.ui.contact.item.n0 n0Var2 = new com.tencent.mm.ui.contact.item.n0(i16);
                n0Var2.f193980x = str2;
                uVar = n0Var2;
            } else if (i16 == 3) {
                l4 l4Var = new l4(i16);
                l4Var.B = new w(contactEditLabel);
                uVar = l4Var;
            } else {
                SparseArray sparseArray = this.f323479p;
                if (sparseArray.indexOfKey(i16) >= 0) {
                    Object obj = sparseArray.get(i16);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    com.tencent.mm.ui.contact.item.n0 n0Var3 = new com.tencent.mm.ui.contact.item.n0(i16);
                    n0Var3.f193980x = (String) obj;
                    uVar = n0Var3;
                } else {
                    int i17 = 4;
                    int i18 = i16;
                    do {
                        if (sparseArray.indexOfKey(i18) >= 0) {
                            i17++;
                        }
                        i18--;
                    } while (i18 >= 0);
                    int i19 = i16 - i17;
                    Cursor cursor = this.f323477n;
                    kotlin.jvm.internal.o.d(cursor);
                    if (cursor.moveToPosition(i19)) {
                        com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
                        d3Var.convertFrom(this.f323477n);
                        com.tencent.mm.ui.contact.item.u uVar3 = new com.tencent.mm.ui.contact.item.u(i16);
                        uVar3.f(d3Var);
                        if (com.tencent.mm.storage.d3.E4(d3Var.h1())) {
                            uVar3.f193914e = false;
                            uVar3.f193917h = false;
                            uVar3.f193916g = false;
                            uVar3.E = true;
                            uVar2 = uVar3;
                        } else {
                            uVar3.f193914e = this.f194114f;
                            uVar3.f193917h = this.f194115g;
                            uVar3.E = false;
                            uVar2 = uVar3;
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j(contactEditLabel.f134716e, "create contact item error: position=%d | index=%d", Integer.valueOf(i16), Integer.valueOf(i19));
                        uVar = null;
                    }
                }
            }
            uVar = uVar2;
        }
        kotlin.jvm.internal.o.d(uVar);
        return uVar;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public void k() {
        h();
        Cursor cursor = this.f323477n;
        if (cursor != null) {
            kotlin.jvm.internal.o.d(cursor);
            cursor.close();
            this.f323477n = null;
        }
    }

    @Override // com.tencent.mm.ui.contact.z4
    public int r(String str) {
        HashMap map = this.f323478o;
        if (!map.containsKey(str)) {
            return -1;
        }
        Object obj = map.get(str);
        kotlin.jvm.internal.o.d(obj);
        return ((Number) obj).intValue() + this.f194112d.M3().getHeaderViewsCount();
    }

    @Override // com.tencent.mm.ui.contact.z4
    public void s() {
        ContactEditLabel contactEditLabel = this.f323482s;
        com.tencent.mm.sdk.platformtools.m2.j(contactEditLabel.f134716e, "resetData", null);
        Cursor cursor = this.f323477n;
        if (cursor != null) {
            kotlin.jvm.internal.o.d(cursor);
            cursor.close();
            this.f323477n = null;
        }
        HashMap map = this.f323478o;
        map.clear();
        SparseArray sparseArray = this.f323479p;
        sparseArray.clear();
        String[] strArrW = new String[0];
        int[] iArrU = new int[0];
        this.f323477n = null;
        ArrayList arrayList = contactEditLabel.f134726r;
        if (arrayList == null || arrayList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(contactEditLabel.f134716e, "mCurrentList is null | mCurrenList size == 0", null);
        } else {
            this.f323477n = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().U((String[]) contactEditLabel.f134726r.toArray(new String[0]), this.f323480q, "@all.contact.android", "", null);
            strArrW = nt0.b2.w((String[]) contactEditLabel.f134726r.toArray(new String[0]), "@all.contact.android", "", this.f323480q, null);
            iArrU = nt0.b2.u((String[]) contactEditLabel.f134726r.toArray(new String[0]), "@all.contact.android", "", null, this.f323480q);
        }
        if (strArrW != null && iArrU != null) {
            int length = strArrW.length;
            int i16 = 4;
            for (int i17 = 0; i17 < length; i17++) {
                if (i17 < iArrU.length) {
                    map.put(strArrW[i17], Integer.valueOf(iArrU[i17] + i16));
                    sparseArray.put(iArrU[i17] + i16, strArrW[i17]);
                    i16++;
                }
            }
        }
        h();
        notifyDataSetChanged();
    }
}
