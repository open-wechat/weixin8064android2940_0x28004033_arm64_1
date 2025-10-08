package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class c9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e9 f111417d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vi0.i0 f111418e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p9 f111419f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f111420g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d9 f111421h;

    public c9(e9 e9Var, vi0.i0 i0Var, p9 p9Var, int i16, d9 d9Var) {
        this.f111417d = e9Var;
        this.f111418e = i0Var;
        this.f111419f = p9Var;
        this.f111420g = i16;
        this.f111421h = d9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        String str2;
        y62.z zVar;
        androidx.lifecycle.j0 j0VarK4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$CameraOptFilterAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e9 e9Var = this.f111417d;
        View view2 = e9Var.f111666i;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$CameraOptFilterAdapter$onBindViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$CameraOptFilterAdapter$onBindViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        vi0.d.f381963a.d(vi0.b.f381952g, this.f111418e.f382027g);
        p9 p9Var = this.f111419f;
        ArrayList arrayList3 = p9Var.f112800j;
        int i16 = this.f111420g;
        vi0.i0 i0Var = (vi0.i0) ph5.n0.Y(arrayList3, i16);
        if (i0Var != null) {
            zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
            if ((v0Var == null || (j0VarK4 = v0Var.K4()) == null) ? false : kotlin.jvm.internal.o.b(j0VarK4.getValue(), Boolean.TRUE)) {
                if (i16 != 0 && (zVar = (y62.z) p9Var.f112792b.T0(y62.z.class)) != null) {
                    zVar.f432295m = 3;
                    RelativeLayout relativeLayout = zVar.f432296n;
                    if (relativeLayout != null) {
                        relativeLayout.setVisibility(0);
                        relativeLayout.animate().translationY(0.0f).setDuration(200L).setListener(null).start();
                    }
                }
                ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$CameraOptFilterAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            e9 e9Var2 = p9Var.f112802l;
            View view3 = e9Var2 != null ? e9Var2.f111663f : null;
            if (view3 != null) {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(4);
                Collections.reverse(arrayList4);
                ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$CameraOptFilterAdapter$onBindViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$CameraOptFilterAdapter$onBindViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            p9Var.f112802l = e9Var;
            View view4 = e9Var != null ? e9Var.f111663f : null;
            if (view4 == null) {
                str2 = "(Landroid/view/View;)V";
            } else {
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                str2 = "(Landroid/view/View;)V";
                ie0.a.d(view4, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$CameraOptFilterAdapter$onBindViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$CameraOptFilterAdapter$onBindViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            di5.l lVar = p9Var.f112803m;
            if (lVar != null) {
                ((v8) lVar).invoke(i0Var);
            }
            this.f111421h.notifyDataSetChanged();
            if (i16 == 0) {
                kotlinx.coroutines.q2 q2Var = p9Var.f112807q;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
                p9Var.f112794d.setVisibility(4);
            } else {
                p9Var.f112791a.post(new b9(p9Var));
            }
            str = str2;
        } else {
            str = "(Landroid/view/View;)V";
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$CameraOptFilterAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", str);
    }
}
