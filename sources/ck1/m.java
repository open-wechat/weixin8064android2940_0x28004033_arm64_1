package ck1;

import android.content.Context;
import android.widget.AbsListView;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import wq4.un;

/* loaded from: classes12.dex */
public class m extends vw4.e {

    /* renamed from: g */
    public final List f24503g;

    /* renamed from: h */
    public int f24504h;

    /* renamed from: i */
    public int f24505i;

    /* renamed from: m */
    public String f24506m;

    /* renamed from: n */
    public final boolean f24507n;

    /* renamed from: o */
    public boolean f24508o;

    /* renamed from: p */
    public boolean f24509p;

    /* renamed from: q */
    public int f24510q;

    /* renamed from: r */
    public long[] f24511r;

    /* renamed from: s */
    public l f24512s;

    public m(Context context) {
        super(context);
        this.f24503g = new ArrayList();
        this.f24509p = true;
        this.f24508o = true;
        this.f24507n = true;
        this.f24511r = new long[]{1};
    }

    @Override // vw4.e
    public Object[] a(int i16) {
        k kVarL = l(i16);
        un unVarJ = j(i16);
        String str = unVarJ != null ? unVarJ.f411791m : "";
        if (kVarL != null) {
            return new Object[]{this, kVarL.f24493d, Integer.valueOf(this.f24505i), str};
        }
        return null;
    }

    public final synchronized void d() {
        HashMap map = new HashMap();
        for (int i16 = 0; i16 < ((ArrayList) this.f24503g).size(); i16++) {
            k kVar = (k) ((ArrayList) this.f24503g).get(i16);
            if (kVar != null) {
                map.put(Long.valueOf(kVar.f24490a), kVar);
            }
        }
        ((ArrayList) this.f24503g).clear();
        this.f24504h = 0;
        int i17 = 0;
        while (true) {
            long[] jArr = this.f24511r;
            if (i17 >= jArr.length) {
                break;
            }
            k kVar2 = (k) map.get(Long.valueOf(jArr[i17]));
            if (kVar2 != null) {
                ((ArrayList) this.f24503g).add(kVar2);
                this.f24504h += m(kVar2);
            }
            i17++;
        }
        if (((ArrayList) this.f24503g).size() > 0) {
            List list = this.f24503g;
            k kVar3 = (k) ((ArrayList) list).get(((ArrayList) list).size() - 1);
            boolean z16 = kVar3.f24496g;
            boolean z17 = this.f24507n;
            if (z16 == z17) {
                this.f24504h += z16 ? -1 : 1;
                kVar3.f24496g = z17 ? false : true;
            }
        }
        map.clear();
    }

    public void f(un unVar, boolean z16) {
        if ((this.f24507n && unVar == null) || unVar.f411789h == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BrandService.BizSearchResultAdapter", "The content or content.ItemList is null or the mode do not support to append data.", null);
            return;
        }
        if (isEmpty()) {
            this.f24510q = (int) (System.currentTimeMillis() / 1000);
        }
        k kVarK = k(unVar.f411785d);
        if (kVarK != null) {
            if (kVarK.f24494e == null) {
                kVarK.f24494e = new LinkedList();
            }
            List list = kVarK.f24494e;
            LinkedList linkedList = unVar.f411789h;
            ((LinkedList) list).addAll(linkedList);
            if (kVarK.f24497h == null) {
                kVarK.f24497h = new LinkedList();
            }
            ((LinkedList) kVarK.f24497h).add(unVar);
            kVarK.f24491b += linkedList.size();
            this.f24504h += linkedList.size();
        } else if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BrandService.BizSearchResultAdapter", "The type(%d) do not exist.", Long.valueOf(unVar.f411785d));
            return;
        } else {
            ((ArrayList) this.f24503g).add(h(unVar));
            d();
        }
        x3.h(this.f387037f);
    }

    public void g() {
        n(null, null);
        this.f24510q = 0;
    }

    @Override // vw4.e, android.widget.Adapter
    public int getCount() {
        return this.f24504h;
    }

    public final k h(un unVar) {
        k kVar = new k();
        LinkedList linkedList = new LinkedList();
        kVar.f24497h = linkedList;
        linkedList.add(unVar);
        kVar.f24490a = unVar.f411785d;
        LinkedList linkedList2 = unVar.f411789h;
        kVar.f24491b = linkedList2.size();
        kVar.f24492c = unVar.f411786e;
        LinkedList linkedList3 = new LinkedList();
        kVar.f24494e = linkedList3;
        linkedList3.addAll(linkedList2);
        kVar.f24493d = unVar.f411788g;
        kVar.f24495f = this.f24509p;
        kVar.f24496g = this.f24508o && kVar.f24492c != 0;
        return kVar;
    }

    public un j(int i16) {
        if (i16 < 0) {
            return null;
        }
        int i17 = 0;
        int i18 = 0;
        while (true) {
            List list = this.f24503g;
            if (i17 >= ((ArrayList) list).size()) {
                return null;
            }
            k kVar = (k) ((ArrayList) list).get(i17);
            int iM = m(kVar);
            i18 += iM;
            if (i16 < i18) {
                int size = (i18 - iM) + (kVar.f24495f ? 1 : 0);
                for (int i19 = 0; i19 < kVar.f24497h.size(); i19++) {
                    un unVar = (un) kVar.f24497h.get(i19);
                    size += unVar.f411789h.size();
                    if (i16 < size) {
                        return unVar;
                    }
                }
                return null;
            }
            i17++;
        }
    }

    public final k k(long j16) {
        List list;
        int i16 = 0;
        while (true) {
            list = this.f24503g;
            ArrayList arrayList = (ArrayList) list;
            if (i16 >= arrayList.size()) {
                i16 = -1;
                break;
            }
            if (((k) arrayList.get(i16)).f24490a == j16) {
                break;
            }
            i16++;
        }
        if (i16 >= 0) {
            return (k) ((ArrayList) list).get(i16);
        }
        return null;
    }

    public k l(int i16) {
        if (i16 < 0) {
            return null;
        }
        int i17 = 0;
        int iM = 0;
        while (true) {
            List list = this.f24503g;
            if (i17 >= ((ArrayList) list).size()) {
                return null;
            }
            k kVar = (k) ((ArrayList) list).get(i17);
            iM += m(kVar);
            if (i16 < iM) {
                return kVar;
            }
            i17++;
        }
    }

    public final int m(k kVar) {
        if (kVar == null) {
            return 0;
        }
        return (kVar.f24496g ? 1 : 0) + kVar.f24491b + (kVar.f24495f ? 1 : 0);
    }

    public void n(String str, List list) {
        LinkedList linkedList;
        ArrayList arrayList = (ArrayList) this.f24503g;
        arrayList.clear();
        this.f387035d.clear();
        Runnable runnable = this.f387037f;
        x3.h(runnable);
        this.f24504h = 0;
        this.f24506m = str;
        if (list != null) {
            this.f24510q = (int) (System.currentTimeMillis() / 1000);
            for (int i16 = 0; i16 < list.size(); i16++) {
                un unVar = (un) list.get(i16);
                if (unVar != null && (linkedList = unVar.f411789h) != null && linkedList.size() > 0) {
                    k kVarH = h(unVar);
                    this.f24504h += m(kVarH);
                    arrayList.add(kVarH);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandService.BizSearchResultAdapter", "type(%d) , count(%d) , offset(%d)", Long.valueOf(kVarH.f24490a), Integer.valueOf(kVarH.f24491b), Integer.valueOf(this.f24504h));
                }
            }
            d();
        }
        x3.h(runnable);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
    }
}
