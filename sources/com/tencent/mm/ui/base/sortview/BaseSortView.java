package com.tencent.mm.ui.base.sortview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.VerticalScrollBar;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import je0.c;
import tw4.o9;
import vw4.f;
import vw4.g;
import vw4.h;
import vw4.i;
import vw4.j;
import vw4.l;
import vw4.m;
import vw4.n;

/* loaded from: classes7.dex */
public abstract class BaseSortView extends LinearLayout implements o9 {

    /* renamed from: d */
    public VerticalScrollBar f186273d;

    /* renamed from: e */
    public ListView f186274e;

    /* renamed from: f */
    public View f186275f;

    /* renamed from: g */
    public m f186276g;

    /* renamed from: h */
    public AdapterView.OnItemClickListener f186277h;

    /* renamed from: i */
    public AdapterView.OnItemLongClickListener f186278i;

    /* renamed from: m */
    public AdapterView.OnItemSelectedListener f186279m;

    /* renamed from: n */
    public List f186280n;

    /* renamed from: o */
    public int f186281o;

    /* renamed from: p */
    public boolean f186282p;

    /* renamed from: q */
    public boolean f186283q;

    /* renamed from: r */
    public j f186284r;

    public BaseSortView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f186280n = new ArrayList();
        this.f186276g = new m(getItemViewCreator());
        b();
        this.f186273d = getScrollBar();
        this.f186274e = getListView();
        this.f186275f = getNoResultView();
        this.f186282p = true;
        d(true);
        this.f186274e.setAdapter((ListAdapter) this.f186276g);
        VerticalScrollBar verticalScrollBar = this.f186273d;
        if (verticalScrollBar != null) {
            verticalScrollBar.setOnScrollBarTouchListener(this);
        }
        this.f186276g.registerDataSetObserver(new f(this));
        this.f186274e.setOnItemClickListener(new g(this));
        this.f186274e.setOnItemLongClickListener(new h(this));
        this.f186274e.setOnItemSelectedListener(new i(this));
    }

    @Override // tw4.o9
    public void Q0(String str) {
        int iJ1 = x8.j1((Integer) ((HashMap) this.f186276g.f387045e).get(str), -1);
        if (iJ1 >= 0) {
            this.f186274e.setSelection(iJ1);
        }
    }

    public void a(String str) {
        boolean z16;
        if (this.f186281o != 1) {
            m2.s("MicroMsg.BaseSortView", "Can't doFilter successfully out of the search mode.", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (x8.K0(str)) {
            z16 = false;
        } else {
            arrayList.clear();
            Iterator it = ((ArrayList) this.f186280n).iterator();
            while (it.hasNext()) {
                n nVar = (n) it.next();
                if (c(str, nVar)) {
                    arrayList.add(nVar);
                }
            }
            z16 = true;
        }
        f(this.f186274e, z16 && arrayList.size() > 0);
        f(this.f186275f, z16 && arrayList.size() <= 0);
        e(arrayList);
    }

    public abstract View b();

    public abstract boolean c(String str, n nVar);

    public void d(boolean z16) {
        this.f186283q = z16;
        VerticalScrollBar verticalScrollBar = this.f186273d;
        if (verticalScrollBar != null) {
            verticalScrollBar.setVisibility(z16 ? 0 : 8);
        }
    }

    public void e(List list) {
        List list2;
        if (this.f186281o == 0 && (list2 = this.f186280n) != list) {
            ((ArrayList) list2).clear();
            if (list != null) {
                ((ArrayList) this.f186280n).addAll(list);
            }
        }
        this.f186276g.c(list);
    }

    public void f(View view, boolean z16) {
        if (view != null) {
            int i16 = z16 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/ui/base/sortview/BaseSortView", "updateViewStatus", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/ui/base/sortview/BaseSortView", "updateViewStatus", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public m getAdapter() {
        return this.f186276g;
    }

    public j getDataSetObserver() {
        return this.f186284r;
    }

    public List<n> getDatas() {
        return this.f186276g.f387044d;
    }

    public abstract l getItemViewCreator();

    public abstract ListView getListView();

    public int getMode() {
        return this.f186281o;
    }

    public abstract View getNoResultView();

    public AdapterView.OnItemClickListener getOnItemClickListener() {
        return this.f186277h;
    }

    public AdapterView.OnItemLongClickListener getOnItemLongClickListener() {
        return this.f186278i;
    }

    public AdapterView.OnItemSelectedListener getOnItemSelectedListener() {
        return this.f186279m;
    }

    public abstract VerticalScrollBar getScrollBar();

    public void setDataSetObserver(j jVar) {
        this.f186284r = jVar;
    }

    public void setMode(int i16) {
        if (i16 == 1) {
            this.f186281o = 1;
            a("");
        } else {
            this.f186281o = 0;
            f(this.f186275f, false);
            f(this.f186274e, true);
            e(this.f186280n);
        }
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.f186277h = onItemClickListener;
    }

    public void setOnItemLongClickListener(AdapterView.OnItemLongClickListener onItemLongClickListener) {
        this.f186278i = onItemLongClickListener;
    }

    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f186279m = onItemSelectedListener;
    }
}
