package com.tencent.mm.plugin.setting.ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import je0.c;
import zp3.r;
import zp3.s;
import zp3.t;
import zp3.u;

/* loaded from: classes9.dex */
public class SwitchAccountGridView extends LinearLayout {

    /* renamed from: d */
    public boolean f152298d;

    /* renamed from: e */
    public boolean f152299e;

    /* renamed from: f */
    public boolean f152300f;

    /* renamed from: g */
    public boolean f152301g;

    /* renamed from: h */
    public String f152302h;

    /* renamed from: i */
    public String f152303i;

    /* renamed from: m */
    public final List f152304m;

    /* renamed from: n */
    public final List f152305n;

    /* renamed from: o */
    public final List f152306o;

    /* renamed from: p */
    public s f152307p;

    /* renamed from: q */
    public t f152308q;

    public SwitchAccountGridView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f152304m = new ArrayList();
        this.f152305n = new ArrayList();
        this.f152306o = new ArrayList();
        getResources().getDimensionPixelOffset(R.dimen.g);
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0219  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.util.Map r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 888
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.widget.SwitchAccountGridView.a(java.util.Map):void");
    }

    public void b() {
        List list;
        List list2;
        removeAllViews();
        List list3 = this.f152304m;
        int iMin = Math.min(5, ((ArrayList) list3).size());
        int i16 = 0;
        while (true) {
            list = this.f152306o;
            list2 = this.f152305n;
            if (i16 >= iMin) {
                break;
            }
            if (!this.f152298d) {
                View view = (View) ((ArrayList) list).get(i16);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList);
                a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList.get(0)).floatValue());
                a.f(view, "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                ((u) ((ArrayList) list2).get(i16)).f446781b.setVisibility(4);
            } else if (((String) ((ArrayList) list3).get(i16)).equals(this.f152302h)) {
                View view2 = (View) ((ArrayList) list).get(i16);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = c.f279565a;
                arrayList2.add(Float.valueOf(0.5f));
                Collections.reverse(arrayList2);
                a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
                a.f(view2, "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            } else {
                ((u) ((ArrayList) list2).get(i16)).f446781b.setVisibility(0);
            }
            View view3 = ((u) ((ArrayList) list2).get(i16)).f446783d;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = c.f279565a;
            arrayList3.add(4);
            Collections.reverse(arrayList3);
            a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            a.f(view3, "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (!x8.K0(this.f152302h) && ((String) ((ArrayList) list3).get(i16)).equals(this.f152302h)) {
                if (this.f152299e) {
                    ((ImageView) ((u) ((ArrayList) list2).get(i16)).f446783d.findViewById(R.id.cnz)).setImageResource(R.drawable.afw);
                    ((TextView) ((u) ((ArrayList) list2).get(i16)).f446783d.findViewById(R.id.co1)).setText(getContext().getResources().getString(R.string.lbe));
                } else {
                    ((ImageView) ((u) ((ArrayList) list2).get(i16)).f446783d.findViewById(R.id.cnz)).setImageResource(R.drawable.afs);
                    ((TextView) ((u) ((ArrayList) list2).get(i16)).f446783d.findViewById(R.id.co1)).setText(getContext().getResources().getString(R.string.iyz));
                }
                View viewFindViewById = ((u) ((ArrayList) list2).get(i16)).f446783d.findViewById(R.id.di);
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
                a.f(viewFindViewById, "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewFindViewById2 = ((u) ((ArrayList) list2).get(i16)).f446783d.findViewById(R.id.cnz);
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                a.d(viewFindViewById2, arrayList5.toArray(), "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList5.get(0)).intValue());
                a.f(viewFindViewById2, "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = ((u) ((ArrayList) list2).get(i16)).f446783d;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                a.d(view4, arrayList6.toArray(), "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList6.get(0)).intValue());
                a.f(view4, "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (!x8.K0(this.f152303i) && ((String) ((ArrayList) list3).get(i16)).equals(this.f152303i)) {
                ((TextView) ((u) ((ArrayList) list2).get(i16)).f446783d.findViewById(R.id.co1)).setText(getContext().getResources().getString(R.string.gic));
                View viewFindViewById3 = ((u) ((ArrayList) list2).get(i16)).f446783d.findViewById(R.id.cnz);
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(8);
                Collections.reverse(arrayList7);
                a.d(viewFindViewById3, arrayList7.toArray(), "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList7.get(0)).intValue());
                a.f(viewFindViewById3, "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewFindViewById4 = ((u) ((ArrayList) list2).get(i16)).f446783d.findViewById(R.id.di);
                ArrayList arrayList8 = new ArrayList();
                arrayList8.add(0);
                Collections.reverse(arrayList8);
                a.d(viewFindViewById4, arrayList8.toArray(), "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList8.get(0)).intValue());
                a.f(viewFindViewById4, "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view5 = ((u) ((ArrayList) list2).get(i16)).f446783d;
                ArrayList arrayList9 = new ArrayList();
                arrayList9.add(0);
                Collections.reverse(arrayList9);
                a.d(view5, arrayList9.toArray(), "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList9.get(0)).intValue());
                a.f(view5, "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (this.f152299e) {
                if (x8.K0(this.f152302h) || !((String) ((ArrayList) list3).get(i16)).equals(this.f152302h)) {
                    View view6 = (View) ((ArrayList) list).get(i16);
                    ArrayList arrayList10 = new ArrayList();
                    arrayList10.add(Float.valueOf(0.5f));
                    Collections.reverse(arrayList10);
                    a.d(view6, arrayList10.toArray(), "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view6.setAlpha(((Float) arrayList10.get(0)).floatValue());
                    a.f(view6, "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                } else {
                    View view7 = (View) ((ArrayList) list).get(i16);
                    ArrayList arrayList11 = new ArrayList();
                    arrayList11.add(Float.valueOf(1.0f));
                    Collections.reverse(arrayList11);
                    a.d(view7, arrayList11.toArray(), "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view7.setAlpha(((Float) arrayList11.get(0)).floatValue());
                    a.f(view7, "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
            }
            if (!x8.K0(this.f152303i)) {
                if (((String) ((ArrayList) list3).get(i16)).equals(this.f152303i)) {
                    View view8 = (View) ((ArrayList) list).get(i16);
                    ArrayList arrayList12 = new ArrayList();
                    arrayList12.add(Float.valueOf(1.0f));
                    Collections.reverse(arrayList12);
                    a.d(view8, arrayList12.toArray(), "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view8.setAlpha(((Float) arrayList12.get(0)).floatValue());
                    a.f(view8, "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                } else {
                    View view9 = (View) ((ArrayList) list).get(i16);
                    ArrayList arrayList13 = new ArrayList();
                    arrayList13.add(Float.valueOf(0.5f));
                    Collections.reverse(arrayList13);
                    a.d(view9, arrayList13.toArray(), "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view9.setAlpha(((Float) arrayList13.get(0)).floatValue());
                    a.f(view9, "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView", "refreshGrid", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = getContext().getResources().getDimensionPixelOffset(R.dimen.c9);
            addView((View) ((ArrayList) list).get(i16), layoutParams);
            i16++;
        }
        if (getChildCount() >= 5 || this.f152298d || this.f152299e || !x8.K0(this.f152303i)) {
            return;
        }
        ((u) ((ArrayList) list2).get(((ArrayList) list2).size() - 1)).f446781b.setVisibility(4);
        addView((View) ((ArrayList) list).get(((ArrayList) list).size() - 1), new LinearLayout.LayoutParams(-1, -2));
    }

    public int getAccountCount() {
        return ((ArrayList) this.f152304m).size();
    }

    public void setDeleteState(boolean z16) {
        this.f152298d = z16;
    }

    public void setLastLoginWxUsername(String str) {
        this.f152302h = str;
    }

    public void setLoginState(boolean z16) {
        this.f152300f = z16;
    }

    public void setLogoutState(boolean z16) {
        this.f152299e = z16;
    }

    public void setOnAnimatorEndListener(r rVar) {
    }

    public void setOnClickAvatarListener(s sVar) {
        this.f152307p = sVar;
    }

    public void setOnDeleteAvatarListener(t tVar) {
        this.f152308q = tVar;
    }

    public void setSwitchToWxUsername(String str) {
        this.f152303i = str;
    }

    public void setUseSystemDecoder(boolean z16) {
        this.f152301g = z16;
    }
}
