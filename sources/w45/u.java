package w45;

import android.content.Context;
import android.database.Cursor;
import android.os.Looper;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.ic;
import com.tencent.mm.ui.r9;
import gl.d4;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.n8;
import wq4.sj5;

/* loaded from: classes7.dex */
public class u extends r9 implements u0 {
    public rw4.e A;
    public boolean B;

    /* renamed from: o, reason: collision with root package name */
    public String[] f388951o;

    /* renamed from: p, reason: collision with root package name */
    public String f388952p;

    /* renamed from: q, reason: collision with root package name */
    public String f388953q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f388954r;

    /* renamed from: s, reason: collision with root package name */
    public d3 f388955s;

    /* renamed from: t, reason: collision with root package name */
    public LinkedList f388956t;

    /* renamed from: u, reason: collision with root package name */
    public final Context f388957u;

    /* renamed from: v, reason: collision with root package name */
    public List f388958v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f388959w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f388960x;

    /* renamed from: y, reason: collision with root package name */
    public final int f388961y;

    /* renamed from: z, reason: collision with root package name */
    public rw4.g f388962z;

    public u(Context context, int i16) {
        super(context, new d3());
        this.f388954r = false;
        this.f388955s = null;
        this.f388956t = new LinkedList();
        this.f388958v = null;
        this.f388959w = true;
        this.f388960x = false;
        this.f388961y = 1;
        this.f388962z = new rw4.g(15, new l(this));
        this.A = null;
        this.B = false;
        this.f388957u = context;
        this.f388961y = i16;
        d3 d3Var = new d3();
        this.f388955s = d3Var;
        d3Var.c2("_find_more_public_contact_");
        this.f388955s.V2();
        this.f388953q = "@micromsg.with.all.biz.qq.com";
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        h7 h7VarR = n8.b().r();
        u2 u2Var = d3.F2;
        d3 d3VarL = ((o3) h7VarR).L(cursor.getString(cursor.getColumnIndex(d4.COL_USERNAME)));
        if (d3VarL != null) {
            return d3VarL;
        }
        d3 d3Var = new d3();
        d3Var.convertFrom(cursor);
        ((o3) n8.b().r()).r0(d3Var, false);
        return d3Var;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        if (this.f388961y == 2) {
            return 2;
        }
        return v(i16) ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r18, android.view.View r19, android.view.ViewGroup r20) {
        /*
            Method dump skipped, instructions count: 839
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w45.u.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 3;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i16) {
        if (!v(i16)) {
            return true;
        }
        LinkedList linkedList = this.f388956t;
        return !(linkedList == null || linkedList.size() == 0) || this.f388959w;
    }

    @Override // com.tencent.mm.ui.r9
    public int m() {
        if (this.f388954r) {
            return (this.f388955s.x2() ? 0 : this.f388956t.size()) + 1;
        }
        return 0;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        c();
        x(new q(this, false));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var.getType() != 106) {
            m2.e("MicroMsg.SearchResultAdapter", "error type", null);
            return;
        }
        this.B = false;
        if (ic.a(this.f388957u, i16, i17, str, 7)) {
            this.f388959w = false;
            return;
        }
        if (i16 == 4 && i17 == -4) {
            x(new s(this));
        } else if (i16 == 0 && i17 == 0) {
            x(new j(this, n1Var));
        } else {
            x(new i(this));
        }
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        x(new q(this, false));
    }

    @Override // com.tencent.mm.ui.r9, android.widget.Adapter
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public d3 getItem(int i16) {
        return p(i16) ? (d3) this.f196424d : (d3) super.getItem(i16);
    }

    public sj5 u(int i16) {
        try {
            this.f388956t.size();
            l();
            return (sj5) this.f388956t.get((i16 - l()) - 1);
        } catch (Exception e16) {
            m2.n("MicroMsg.SearchResultAdapter", e16, "", new Object[0]);
            return null;
        }
    }

    public boolean v(int i16) {
        int iL;
        return this.f388954r && i16 == (iL = l()) && i16 < iL + m();
    }

    public boolean w(String str) {
        List list = this.f388958v;
        if (list == null || str == null) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(str)) {
                return false;
            }
        }
        return true;
    }

    public final void x(Runnable runnable) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            x3.h(new k(this, runnable));
        } else {
            runnable.run();
            notifyDataSetChanged();
        }
    }

    public void y(boolean z16) {
        this.f388960x = z16;
        if (z16) {
            this.f388955s.V2();
        }
    }
}
