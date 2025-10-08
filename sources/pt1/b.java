package pt1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import bv4.n0;
import com.tencent.mm.feature.emoji.b0;
import com.tencent.mm.plugin.emoji.model.s0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.j4;
import com.tencent.mm.storage.r4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import ru1.k;
import wq4.gg0;

/* loaded from: classes10.dex */
public abstract class b extends BaseAdapter {

    /* renamed from: d */
    public final Context f330587d;

    /* renamed from: e */
    public f f330588e;

    /* renamed from: f */
    public s0 f330589f;

    /* renamed from: g */
    public volatile boolean f330590g = false;

    /* renamed from: h */
    public HashMap f330591h;

    public b(Context context) {
        this.f330587d = context;
        if (context == null) {
            return;
        }
        this.f330591h = new HashMap();
    }

    public void a() {
        HashMap map = this.f330591h;
        if (map != null) {
            map.clear();
            this.f330591h = null;
        }
        f fVar = this.f330588e;
        if (fVar != null) {
            ArrayList arrayList = fVar.f330594d;
            if (arrayList != null) {
                arrayList.clear();
                fVar.f330594d = null;
            }
            HashMap map2 = fVar.f330595e;
            if (map2 != null) {
                map2.clear();
                fVar.f330595e = null;
            }
            HashMap map3 = fVar.f330596f;
            if (map3 != null) {
                map3.clear();
                fVar.f330596f = null;
            }
            this.f330588e = null;
        }
        this.f330590g = false;
    }

    public abstract int c();

    public final String d(i iVar) {
        if (iVar == null) {
            return null;
        }
        if (iVar.f330602a != h.cellset) {
            return iVar.f330603b.f399871d;
        }
        return "" + iVar.f330605d.f409006g + "_cell";
    }

    public abstract int f();

    public abstract boolean g(int i16);

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList;
        f fVar = this.f330588e;
        if (fVar == null || (arrayList = fVar.f330594d) == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        ot1.c cVarL = view != null ? (ot1.c) view.getTag() : null;
        i item = getItem(i16);
        if (cVarL == null) {
            cVarL = l(this.f330587d, view);
            view = cVarL.A;
            this.f330591h.put(d(item), cVarL);
        } else if (!x8.K0(d(item))) {
            if (this.f330591h.containsValue(cVarL)) {
                this.f330591h.remove(cVarL.e());
            }
            this.f330591h.put(d(item), cVarL);
        }
        cVarL.f322228d = i16;
        cVarL.f322227c = item;
        View viewJ = j(i16, view, viewGroup);
        cVarL.h();
        return viewJ;
    }

    @Override // android.widget.Adapter
    /* renamed from: h */
    public i getItem(int i16) {
        ArrayList arrayList;
        ArrayList arrayList2;
        f fVar = this.f330588e;
        if (fVar == null || (arrayList = fVar.f330594d) == null || arrayList.size() <= i16 || i16 < 0 || (arrayList2 = fVar.f330594d) == null) {
            return null;
        }
        return (i) arrayList2.get(i16);
    }

    public abstract View j(int i16, View view, ViewGroup viewGroup);

    public abstract int k();

    public abstract ot1.c l(Context context, View view);

    public void m() {
        if (this.f330590g) {
            super.notifyDataSetChanged();
        }
    }

    public void n(i iVar, String str, int i16) {
        if (iVar == null || str == null) {
            return;
        }
        iVar.c(i16);
        j4 j4Var = (j4) this.f330588e.f330595e.get(str);
        if (j4Var == null) {
            return;
        }
        j4Var.a(i16);
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        this.f330590g = false;
        f fVar = this.f330588e;
        if (fVar != null && fVar.f330594d != null) {
            ((b0) n0.c(b0.class)).getClass();
            fVar.f330596f = r4.f().b().g1();
            Iterator it = fVar.f330594d.iterator();
            while (it.hasNext()) {
                i iVar = (i) it.next();
                gg0 gg0Var = iVar.f330603b;
                if (gg0Var != null) {
                    if (k.c(gg0Var)) {
                        iVar.c(k.a() ? 7 : 3);
                    } else {
                        String str = gg0Var.f399871d;
                        j4 j4Var = (j4) fVar.f330595e.get(str);
                        HashMap map = fVar.f330596f;
                        iVar.b(fVar.f330597g, j4Var, map == null ? false : map.containsKey(str));
                    }
                }
            }
            fVar.d();
        }
        HashMap map2 = this.f330591h;
        if (map2 != null) {
            map2.clear();
        }
        super.notifyDataSetChanged();
        this.f330590g = true;
    }

    public abstract void o(int i16);

    public abstract void p(int i16);

    public abstract void q(int i16);

    public void r(String str, int i16) {
        f fVar;
        if (this.f330591h == null || (fVar = this.f330588e) == null || str == null) {
            return;
        }
        i iVarG = fVar.g(str);
        if (iVarG != null) {
            if (i16 >= 0 && i16 < 100) {
                n(iVarG, str, 6);
                iVarG.f330606e = i16;
            }
            if (i16 >= 100) {
                n(iVarG, str, 7);
            }
        }
        HashMap map = this.f330591h;
        ot1.c cVar = map == null ? null : (ot1.c) map.get(str);
        if (cVar == null) {
            return;
        }
        String strE = cVar.e() != null ? cVar.e() : null;
        if (strE == null || !strE.equals(str)) {
            return;
        }
        cVar.h();
    }

    public void s(String str, int i16) {
        f fVar;
        if (this.f330591h == null || (fVar = this.f330588e) == null || str == null) {
            return;
        }
        i iVarG = fVar.g(str);
        if (iVarG != null) {
            n(iVarG, str, i16);
        }
        if (iVarG != null && this.f330588e != null && iVarG.f330607f == -1) {
            m2.j("MicroMsg.BaseEmojiListAdapter", "force refresh status", null);
            f fVar2 = this.f330588e;
            boolean z16 = fVar2.f330597g;
            j4 j4Var = (j4) fVar2.f330595e.get(str);
            HashMap map = this.f330588e.f330596f;
            iVarG.b(z16, j4Var, map == null ? false : map.containsKey(str));
        }
        HashMap map2 = this.f330591h;
        ot1.c cVar = map2 == null ? null : (ot1.c) map2.get(str);
        if (cVar == null) {
            return;
        }
        String strE = cVar.e() != null ? cVar.e() : null;
        if (strE == null || !strE.equals(str)) {
            return;
        }
        cVar.h();
    }
}
