package com.tencent.mm.pluginsdk.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class MultiSelectContactView extends LinearLayout {

    /* renamed from: x */
    public static final /* synthetic */ int f179491x = 0;

    /* renamed from: d */
    public final RecyclerView f179492d;

    /* renamed from: e */
    public final ArrayList f179493e;

    /* renamed from: f */
    public final HashSet f179494f;

    /* renamed from: g */
    public final View f179495g;

    /* renamed from: h */
    public g2 f179496h;

    /* renamed from: i */
    public h2 f179497i;

    /* renamed from: m */
    public i2 f179498m;

    /* renamed from: n */
    public final LayoutInflater f179499n;

    /* renamed from: o */
    public final Boolean f179500o;

    /* renamed from: p */
    public ArrayList f179501p;

    /* renamed from: q */
    public int f179502q;

    /* renamed from: r */
    public final int f179503r;

    /* renamed from: s */
    public boolean f179504s;

    /* renamed from: t */
    public MMEditText f179505t;

    /* renamed from: u */
    public LinearLayout f179506u;

    /* renamed from: v */
    public String f179507v;

    /* renamed from: w */
    public ImageView f179508w;

    public MultiSelectContactView(Context context, AttributeSet attributeSet) {
        int i16;
        super(context, attributeSet);
        this.f179493e = new ArrayList();
        this.f179500o = Boolean.FALSE;
        this.f179501p = new ArrayList();
        this.f179502q = 0;
        this.f179503r = getResources().getDimensionPixelSize(R.dimen.am);
        this.f179504s = false;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f179499n = layoutInflaterFrom;
        layoutInflaterFrom.inflate(R.layout.c5j, (ViewGroup) this, true);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hh0.a.f261594x);
            i16 = typedArrayObtainStyledAttributes.getInt(1, 0);
            this.f179500o = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(0, false));
            typedArrayObtainStyledAttributes.recycle();
        } else {
            i16 = 0;
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.k12);
        this.f179492d = recyclerView;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.Q(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(new z1(this));
        this.f179494f = new HashSet();
        View viewFindViewById = findViewById(R.id.m7g);
        this.f179495g = viewFindViewById;
        setBackgroundColor(context.getResources().getColor(R.color.c));
        if (i16 == 1) {
            viewFindViewById.setBackgroundColor(context.getResources().getColor(R.color.a9e));
            viewFindViewById.setPadding(0, 0, 0, 0);
            recyclerView.setBackground(null);
        } else if (i16 == 2) {
            viewFindViewById.setBackgroundColor(context.getResources().getColor(R.color.d));
            viewFindViewById.setPadding(0, 0, 0, 0);
            recyclerView.setBackground(null);
        }
        setOnClickListener(new y1(this));
    }

    public final void a(String str, boolean z16) throws Resources.NotFoundException {
        this.f179494f.add(str);
        this.f179493e.add(str);
        RecyclerView recyclerView = this.f179492d;
        int itemCount = recyclerView.getAdapter().getItemCount();
        int i16 = itemCount - 2;
        recyclerView.getAdapter().notifyItemInserted(i16);
        if (!this.f179500o.booleanValue()) {
            i16 = itemCount - 1;
        }
        RecyclerView recyclerView2 = this.f179492d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView2, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/MultiSelectContactView", "addContact", "(Ljava/lang/String;Z)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView2.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView2, "com/tencent/mm/pluginsdk/ui/MultiSelectContactView", "addContact", "(Ljava/lang/String;Z)V", "Undefined", "scrollToPosition", "(I)V");
        j();
        h();
        i();
        g2 g2Var = this.f179496h;
        if (g2Var != null) {
            g2Var.I3(0, str);
        }
    }

    public final void b() {
        RecyclerView recyclerView = this.f179492d;
        if (recyclerView.getChildCount() == 1) {
            return;
        }
        View childAt = recyclerView.getChildAt(recyclerView.getChildCount() - 2);
        if (!this.f179504s || childAt == null) {
            return;
        }
        this.f179504s = false;
        View viewFindViewById = childAt.findViewById(R.id.jbx);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/MultiSelectContactView", "clearDelStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/pluginsdk/ui/MultiSelectContactView", "clearDelStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void c() {
        getInputText().setText("");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        getInputText().clearFocus();
        b();
    }

    public void d(String str) throws Resources.NotFoundException {
        if (x8.K0(str)) {
            return;
        }
        b();
        if (this.f179494f.contains(str)) {
            g(str, false, false);
        } else {
            a(str, true);
        }
    }

    public void e(List list) throws Resources.NotFoundException {
        ArrayList arrayList = this.f179493e;
        arrayList.clear();
        HashSet hashSet = this.f179494f;
        hashSet.clear();
        arrayList.addAll(list);
        hashSet.addAll(list);
        RecyclerView recyclerView = this.f179492d;
        recyclerView.getAdapter().notifyDataSetChanged();
        int itemCount = recyclerView.getAdapter().getItemCount();
        int i16 = this.f179500o.booleanValue() ? itemCount - 2 : itemCount - 1;
        RecyclerView recyclerView2 = this.f179492d;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        ie0.a.d(recyclerView2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/MultiSelectContactView", "multiSelectChanged", "(Ljava/util/List;)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView2.Z0(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(recyclerView2, "com/tencent/mm/pluginsdk/ui/MultiSelectContactView", "multiSelectChanged", "(Ljava/util/List;)V", "Undefined", "scrollToPosition", "(I)V");
        j();
        h();
        i();
    }

    public void f() throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f179493e);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            g((String) it.next(), false, false);
        }
    }

    public final void g(String str, boolean z16, boolean z17) throws Resources.NotFoundException {
        g2 g2Var;
        if (this.f179501p.contains(str)) {
            return;
        }
        ArrayList arrayList = this.f179493e;
        int iIndexOf = arrayList.indexOf(str);
        if (iIndexOf >= 0 && iIndexOf < arrayList.size()) {
            this.f179494f.remove(arrayList.remove(iIndexOf));
            this.f179492d.getAdapter().notifyItemRemoved(iIndexOf);
        }
        j();
        h();
        i();
        if (!z16 || (g2Var = this.f179496h) == null) {
            return;
        }
        g2Var.I3(1, str);
    }

    public EditText getInputText() {
        return this.f179505t;
    }

    public String getSearchContent() {
        return getInputText() != null ? getInputText().getText().toString() : "";
    }

    public View getSearchIcon() {
        return this.f179508w;
    }

    public final void h() throws Resources.NotFoundException {
        int iE = lk.e(getContext(), R.dimen.h7);
        if (this.f179492d.getAdapter().getItemCount() > 1) {
            iE = lk.e(getContext(), R.dimen.cn) + this.f179503r;
        }
        if (getInputText() == null || getInputText().getLayoutParams().height == iE) {
            return;
        }
        getInputText().getLayoutParams().height = iE;
        getInputText().setHeight(iE);
        getInputText().invalidate();
        LinearLayout linearLayout = this.f179506u;
        if (linearLayout != null) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) linearLayout.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).height = iE;
            this.f179506u.setLayoutParams(layoutParams);
            this.f179506u.invalidate();
        }
    }

    public final void i() {
        boolean zBooleanValue = this.f179500o.booleanValue();
        ArrayList arrayList = this.f179493e;
        this.f179502q = zBooleanValue ? arrayList.size() : arrayList.size() + 1;
        int size = arrayList.size();
        int i16 = this.f179503r;
        int iB = size == 0 ? is4.a.B(getContext()) - (i16 * 2) : Math.max(i16 * 2, this.f179492d.getWidth() - (this.f179502q * i16));
        if (getInputText() == null || getInputText().getLayoutParams().width == iB) {
            return;
        }
        getInputText().getLayoutParams().width = iB;
        getInputText().setWidth(iB);
        getInputText().invalidate();
    }

    public final void j() {
        if (getSearchIcon() != null) {
            View searchIcon = getSearchIcon();
            int i16 = this.f179492d.getAdapter().getItemCount() <= 1 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(searchIcon, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/MultiSelectContactView", "updateSearchIconVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            searchIcon.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(searchIcon, "com/tencent/mm/pluginsdk/ui/MultiSelectContactView", "updateSearchIconVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public void setDefaultHint(String str) {
        this.f179507v = str;
    }

    public void setForBidDelContactList(ArrayList<String> arrayList) {
        this.f179501p = arrayList;
    }

    public void setOnContactDeselectListener(g2 g2Var) {
        this.f179496h = g2Var;
    }

    public void setOnSearchTextChangeListener(h2 h2Var) {
        this.f179497i = h2Var;
    }

    public void setOnSearchTextFouceChangeListener(i2 i2Var) {
        this.f179498m = i2Var;
    }
}
