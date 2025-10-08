package b45;

import android.content.res.Resources;
import android.os.Looper;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.MultiSelectContactView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.transmit.MMCreateChatroomUI;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class u0 extends com.tencent.mm.ui.contact.z4 {

    /* renamed from: n, reason: collision with root package name */
    public final List f12366n;

    /* renamed from: o, reason: collision with root package name */
    public List f12367o;

    /* renamed from: p, reason: collision with root package name */
    public final List f12368p;

    /* renamed from: q, reason: collision with root package name */
    public final HashSet f12369q;

    /* renamed from: r, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f12370r;

    /* renamed from: s, reason: collision with root package name */
    public final es2.x f12371s;

    /* renamed from: t, reason: collision with root package name */
    public int f12372t;

    public u0(com.tencent.mm.ui.contact.k4 k4Var, List list, boolean z16, boolean z17, List list2, int i16) {
        super(k4Var, list, z16, z17, i16);
        this.f12370r = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f12371s = new r0(this);
        this.f12372t = 0;
        this.f12366n = list2;
        this.f12368p = new ArrayList();
        this.f12369q = new HashSet();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f12372t;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        List list = this.f12368p;
        int size = ((ArrayList) list).size() - 1;
        com.tencent.mm.ui.contact.item.d x0Var = null;
        while (true) {
            if (size < 0) {
                break;
            }
            t0 t0Var = (t0) ((ArrayList) list).get(size);
            int i17 = t0Var.f12341c;
            if (i17 == i16) {
                com.tencent.mm.ui.contact.item.n0 n0Var = new com.tencent.mm.ui.contact.item.n0(i16);
                n0Var.f193980x = this.f194112d.getActivity().getString(R.string.ig_, t0Var.f12339a);
                x0Var = n0Var;
            } else {
                x0Var = x0Var;
                if (t0Var.f12342d == i16) {
                    com.tencent.mm.ui.contact.item.a1 a1Var = new com.tencent.mm.ui.contact.item.a1(i16);
                    a1Var.B = R.string.ffq;
                    a1Var.C = t0Var.f12343e;
                    x0Var = a1Var;
                } else if (i16 > i17) {
                    int i18 = (i16 - i17) - 1;
                    fs2.w wVar = (fs2.w) t0Var.f12344f.get(i18);
                    if (wVar.f233145e.equals("no_result\u200b")) {
                        x0Var = new com.tencent.mm.ui.contact.item.x0(i16);
                    } else {
                        com.tencent.mm.ui.contact.item.u uVar = new com.tencent.mm.ui.contact.item.u(i16);
                        uVar.B = wVar;
                        uVar.f193897z = t0Var.f12340b;
                        uVar.f193932w = true;
                        uVar.f193931v = i18 + 1;
                        int i19 = wVar.f233142b;
                        int i26 = wVar.f233143c;
                        uVar.f193930u = i19;
                        uVar.f193929t = i26;
                        x0Var = uVar;
                    }
                }
            }
            if (x0Var != null) {
                x0Var.f193925p = t0Var.f12339a;
                x0Var.f193928s = this.f194116h;
                x0Var.f193914e = true;
                break;
            }
            size--;
            x0Var = x0Var;
        }
        return x0Var;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public void k() {
        h();
        Iterator it = ((ArrayList) this.f12367o).iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma((fs2.c) it.next());
        }
    }

    @Override // com.tencent.mm.ui.contact.o4
    public boolean n(AdapterView adapterView, View view, int i16, long j16) {
        return u(i16);
    }

    public List t() {
        HashSet hashSet = new HashSet();
        Iterator it = ((ArrayList) this.f12368p).iterator();
        while (it.hasNext()) {
            t0 t0Var = (t0) it.next();
            if (!x8.K0(t0Var.f12345g)) {
                hashSet.add(t0Var.f12345g);
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(hashSet);
        return arrayList;
    }

    public final boolean u(int i16) throws Resources.NotFoundException {
        com.tencent.mm.ui.contact.k4 k4Var = this.f194112d;
        int headerViewsCount = i16 - k4Var.M3().getHeaderViewsCount();
        ArrayList arrayList = (ArrayList) this.f12368p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            t0 t0Var = (t0) arrayList.get(size);
            fs2.w wVar = null;
            if (t0Var.f12342d == headerViewsCount) {
                if (t0Var.f12343e) {
                    int selectedItemPosition = k4Var.M3().getSelectedItemPosition();
                    t0Var.f12343e = false;
                    v();
                    k4Var.M3().setSelection(selectedItemPosition);
                } else {
                    t0Var.f12343e = true;
                    int i17 = 0;
                    while (true) {
                        if (i17 >= t0Var.f12344f.size()) {
                            i17 = 0;
                            break;
                        }
                        fs2.w wVar2 = (fs2.w) t0Var.f12344f.get(i17);
                        if (wVar2.f233145e.equals(t0Var.f12345g) && i17 > 2) {
                            wVar = wVar2;
                            break;
                        }
                        i17++;
                    }
                    if (wVar != null) {
                        t0Var.f12344f.remove(i17);
                        t0Var.f12344f.add(0, wVar);
                    }
                    v();
                    k4Var.M3().setSelection(i16);
                }
                notifyDataSetChanged();
                return true;
            }
            int i18 = t0Var.f12341c;
            if (headerViewsCount == i18) {
                return true;
            }
            if (i16 > i18) {
                fs2.w wVar3 = (fs2.w) t0Var.f12344f.get((headerViewsCount - i18) - 1);
                if (wVar3.f233145e.equals("no_result\u200b")) {
                    return true;
                }
                MMCreateChatroomUI mMCreateChatroomUI = (MMCreateChatroomUI) k4Var;
                boolean zK0 = x8.K0(t0Var.f12345g);
                HashSet hashSet = this.f12369q;
                if (zK0) {
                    if (hashSet.contains(wVar3.f233145e)) {
                        return true;
                    }
                    mMCreateChatroomUI.f193526i.a(wVar3.f233145e, false);
                    String str = wVar3.f233145e;
                    t0Var.f12345g = str;
                    hashSet.add(str);
                } else if (t0Var.f12345g.equals(wVar3.f233145e)) {
                    MultiSelectContactView multiSelectContactView = mMCreateChatroomUI.f193526i;
                    String str2 = t0Var.f12345g;
                    if (str2 != null) {
                        multiSelectContactView.g(str2, false, false);
                    } else {
                        multiSelectContactView.getClass();
                    }
                    hashSet.remove(t0Var.f12345g);
                    t0Var.f12345g = null;
                } else {
                    if (hashSet.contains(wVar3.f233145e)) {
                        return true;
                    }
                    hashSet.remove(t0Var.f12345g);
                    MultiSelectContactView multiSelectContactView2 = mMCreateChatroomUI.f193526i;
                    String str3 = t0Var.f12345g;
                    if (str3 != null) {
                        multiSelectContactView2.g(str3, false, false);
                    } else {
                        multiSelectContactView2.getClass();
                    }
                    String str4 = wVar3.f233145e;
                    t0Var.f12345g = str4;
                    mMCreateChatroomUI.f193526i.a(str4, false);
                    hashSet.add(t0Var.f12345g);
                }
                mMCreateChatroomUI.o7();
                notifyDataSetChanged();
                return true;
            }
        }
        return false;
    }

    public final void v() {
        Iterator it = ((ArrayList) this.f12368p).iterator();
        int size = 0;
        while (it.hasNext()) {
            t0 t0Var = (t0) it.next();
            if (t0Var.f12344f.size() > 0) {
                t0Var.f12341c = size;
                int i16 = size + 1;
                if (t0Var.f12344f.size() > 3) {
                    int size2 = t0Var.f12343e ? i16 + 3 : i16 + t0Var.f12344f.size();
                    t0Var.f12342d = size2;
                    size = size2 + 1;
                } else {
                    size = i16 + t0Var.f12344f.size();
                }
            }
        }
        this.f12372t = size;
        h();
        notifyDataSetChanged();
    }
}
