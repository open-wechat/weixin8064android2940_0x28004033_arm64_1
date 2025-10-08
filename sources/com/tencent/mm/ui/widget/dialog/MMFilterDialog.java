package com.tencent.mm.ui.widget.dialog;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class MMFilterDialog extends LinearLayout {

    /* renamed from: t */
    public static final /* synthetic */ int f198296t = 0;

    /* renamed from: d */
    public View f198297d;

    /* renamed from: e */
    public LinearLayout f198298e;

    /* renamed from: f */
    public LinearLayout f198299f;

    /* renamed from: g */
    public RecyclerView f198300g;

    /* renamed from: h */
    public n2 f198301h;

    /* renamed from: i */
    public RecyclerView f198302i;

    /* renamed from: m */
    public p2 f198303m;

    /* renamed from: n */
    public u2 f198304n;

    /* renamed from: o */
    public v2 f198305o;

    /* renamed from: p */
    public int f198306p;

    /* renamed from: q */
    public final List f198307q;

    /* renamed from: r */
    public Animation f198308r;

    /* renamed from: s */
    public Animation f198309s;

    public MMFilterDialog(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f198304n = u2.DivideEqual;
        this.f198305o = v2.Grey;
        this.f198306p = -1;
        this.f198307q = new ArrayList();
        b(context, attributeSet);
    }

    public final void a() {
        int i16 = this.f198306p;
        if (i16 >= 0) {
            this.f198303m.notifyItemChanged(i16, new Pair(q2.IsExpand, Boolean.FALSE));
        }
        this.f198306p = -1;
        if (this.f198298e.getVisibility() == 0) {
            View view = this.f198297d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/widget/dialog/MMFilterDialog", "collapseDropdown", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/widget/dialog/MMFilterDialog", "collapseDropdown", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f198309s.setAnimationListener(new j2(this));
            this.f198298e.startAnimation(this.f198309s);
        }
    }

    public final void b(Context context, AttributeSet attributeSet) {
        int dimensionPixelSize;
        View.inflate(getContext(), R.layout.bye, this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.svb);
        this.f198302i = recyclerView;
        recyclerView.getClass();
        p2 p2Var = new p2(this.f198307q, this.f198305o);
        this.f198303m = p2Var;
        p2Var.f198559d = new s2() { // from class: com.tencent.mm.ui.widget.dialog.MMFilterDialog$$a
            @Override // com.tencent.mm.ui.widget.dialog.s2
            public final void a(int i16, Object obj) {
                MMFilterDialog mMFilterDialog = this.f198310a;
                int i17 = mMFilterDialog.f198306p;
                if (i17 == i16) {
                    mMFilterDialog.a();
                    return;
                }
                q2 q2Var = q2.IsExpand;
                if (i17 >= 0) {
                    mMFilterDialog.f198303m.notifyItemChanged(i17, new Pair(q2Var, Boolean.FALSE));
                }
                mMFilterDialog.f198303m.notifyItemChanged(i16, new Pair(q2Var, Boolean.TRUE));
                mMFilterDialog.f198306p = i16;
                n2 n2Var = mMFilterDialog.f198301h;
                n2Var.f198523d = (m2) obj;
                n2Var.notifyDataSetChanged();
                if (mMFilterDialog.f198298e.getVisibility() != 0) {
                    mMFilterDialog.f198298e.setVisibility(0);
                    mMFilterDialog.f198298e.startAnimation(mMFilterDialog.f198308r);
                    if (mMFilterDialog.f198297d.getVisibility() != 0) {
                        View view = mMFilterDialog.f198297d;
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/widget/dialog/MMFilterDialog", "toggleDropdown", "(ILjava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/ui/widget/dialog/MMFilterDialog", "toggleDropdown", "(ILjava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        mMFilterDialog.f198297d.startAnimation(AnimationUtils.loadAnimation(mMFilterDialog.getContext(), R.anim.bc));
                    }
                }
            }
        };
        this.f198302i.setAdapter(p2Var);
        if (this.f198304n == u2.AlignLeft) {
            this.f198302i.setLayoutManager(new LinearLayoutManager(context, 0, false));
        } else {
            this.f198302i.setLayoutManager(new l2(null));
        }
        this.f198302i.N(new i2(this, getResources().getDimensionPixelSize(R.dimen.dv)));
        this.f198297d = findViewById(R.id.aai);
        this.f198299f = (LinearLayout) findViewById(R.id.af9);
        this.f198298e = (LinearLayout) findViewById(R.id.czs);
        RecyclerView recyclerView2 = (RecyclerView) findViewById(R.id.koq);
        this.f198300g = recyclerView2;
        recyclerView2.setHasFixedSize(true);
        this.f198300g.setLayoutManager(new LinearLayoutManager(context));
        n2 n2Var = new n2(null);
        this.f198301h = n2Var;
        n2Var.f198524e = new s2() { // from class: com.tencent.mm.ui.widget.dialog.MMFilterDialog$$b
            @Override // com.tencent.mm.ui.widget.dialog.s2
            public final void a(int i16, Object obj) {
                int i17 = MMFilterDialog.f198296t;
                MMFilterDialog mMFilterDialog = this.f198311a;
                mMFilterDialog.getClass();
                if (((m2) obj).d(i16)) {
                    mMFilterDialog.a();
                }
            }
        };
        this.f198300g.setAdapter(n2Var);
        this.f198301h.notifyDataSetChanged();
        this.f198308r = AnimationUtils.loadAnimation(getContext(), R.anim.dc);
        this.f198309s = AnimationUtils.loadAnimation(getContext(), R.anim.dg);
        this.f198297d.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.ui.widget.dialog.MMFilterDialog$$c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i16 = MMFilterDialog.f198296t;
                MMFilterDialog mMFilterDialog = this.f198312d;
                mMFilterDialog.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/ui/widget/dialog/MMFilterDialog", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", mMFilterDialog, array);
                mMFilterDialog.a();
                ie0.a.h(mMFilterDialog, "com/tencent/mm/ui/widget/dialog/MMFilterDialog", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        if (attributeSet == null || (dimensionPixelSize = context.obtainStyledAttributes(attributeSet, s55.a.f352109k).getDimensionPixelSize(0, -1)) <= 0) {
            return;
        }
        this.f198302i.getLayoutParams().height = dimensionPixelSize;
        ViewGroup.LayoutParams layoutParams = this.f198300g.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = dimensionPixelSize;
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i16) {
        this.f198299f.setBackgroundColor(i16);
        ((GradientDrawable) this.f198298e.getBackground()).setColor(i16);
    }

    public void setFilterItemList(List<m2> list) {
        List list2 = this.f198307q;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ((m2) it.next()).f198515a = null;
        }
        list2.clear();
        list2.addAll(list);
        Iterator it5 = list2.iterator();
        while (it5.hasNext()) {
            ((m2) it5.next()).f198515a = new MMFilterDialog$$d(this);
        }
        this.f198303m.notifyDataSetChanged();
    }

    public void setLayoutStyle(u2 u2Var) {
        if (this.f198304n == u2Var) {
            return;
        }
        this.f198304n = u2Var;
        if (u2Var == u2.AlignLeft) {
            this.f198302i.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        } else {
            this.f198302i.setLayoutManager(new l2(null));
        }
    }

    public void setSheetType(v2 v2Var) {
        if (this.f198305o == v2Var) {
            return;
        }
        this.f198305o = v2Var;
        p2 p2Var = this.f198303m;
        p2Var.f198562g = v2Var;
        p2Var.notifyDataSetChanged();
    }

    public MMFilterDialog(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f198304n = u2.DivideEqual;
        this.f198305o = v2.Grey;
        this.f198306p = -1;
        this.f198307q = new ArrayList();
        b(context, attributeSet);
    }
}
