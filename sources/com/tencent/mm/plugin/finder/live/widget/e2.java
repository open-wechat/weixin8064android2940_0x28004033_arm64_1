package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.xi2;
import wq4.zo1;

/* loaded from: classes3.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f111644d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f2 f111645e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zo1 f111646f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(View view, f2 f2Var, zo1 zo1Var) {
        super(0);
        this.f111644d = view;
        this.f111645e = f2Var;
        this.f111646f = zo1Var;
    }

    @Override // di5.a
    public Object invoke() {
        zo1 zo1Var;
        View view = this.f111644d;
        if (view != null) {
            MMRoundCornerImageView mMRoundCornerImageView = (MMRoundCornerImageView) view.findViewById(R.id.a_s);
            TextView textView = (TextView) view.findViewById(R.id.obc);
            TextView textView2 = (TextView) view.findViewById(R.id.f40666cu2);
            ImageView imageView = (ImageView) view.findViewById(R.id.f40027a85);
            View viewFindViewById = view.findViewById(R.id.cum);
            kotlin.jvm.internal.o.d(textView);
            com.tencent.mm.ui.sj.a(textView);
            f2 f2Var = this.f111645e;
            mMRoundCornerImageView.setImageDrawable(f2Var.f111741a.getResources().getDrawable(R.drawable.bhp));
            zo1 zo1Var2 = this.f111646f;
            if (zo1Var2 != null) {
                oe2.p1 p1Var = oe2.p1.f319052a;
                fj0.d dVarA = p1Var.a();
                oe2.w wVar = new oe2.w(zo1Var2.getString(3), null, 2, null);
                ij0.h hVar = ij0.i.f270484o;
                dVarA.c(wVar, mMRoundCornerImageView, new ij0.f().a());
                boolean z16 = true;
                textView.setText(zo1Var2.getString(1));
                xi2 xi2Var = (xi2) zo1Var2.getCustom(2);
                textView2.setText(xi2Var != null ? xi2Var.getString(0) : null);
                xi2 xi2Var2 = (xi2) zo1Var2.getCustom(2);
                if (xi2Var2 != null) {
                    int integer = xi2Var2.getInteger(1);
                    kotlin.jvm.internal.o.d(imageView);
                    xi2 xi2Var3 = (xi2) zo1Var2.getCustom(2);
                    String string = xi2Var3 != null ? xi2Var3.getString(2) : null;
                    imageView.setVisibility(0);
                    if (integer <= 0) {
                        imageView.setVisibility(8);
                    } else if (integer == 1) {
                        if (string == null || string.length() == 0) {
                            imageView.setImageResource(R.raw.icons_filled_star_identify_sold);
                        } else {
                            p1Var.e().c(new oe2.z3(string, com.tencent.mm.plugin.finder.storage.f40.f119621e), imageView, p1Var.h(oe2.o1.C));
                        }
                    } else if (integer == 2) {
                        if (string == null || string.length() == 0) {
                            imageView.setImageResource(R.raw.icons_filled_star_identify_enterprise_sold);
                        } else {
                            p1Var.e().c(new oe2.z3(string, com.tencent.mm.plugin.finder.storage.f40.f119621e), imageView, p1Var.h(oe2.o1.C));
                        }
                    } else if (integer != 100) {
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(8);
                    }
                }
                xi2 xi2Var4 = (xi2) zo1Var2.getCustom(2);
                String string2 = xi2Var4 != null ? xi2Var4.getString(0) : null;
                if (string2 != null && string2.length() != 0) {
                    z16 = false;
                }
                if (z16) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    zo1Var = zo1Var2;
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAdGuideWidget$setInfo$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAdGuideWidget$setInfo$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    zo1Var = zo1Var2;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAdGuideWidget$setInfo$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAdGuideWidget$setInfo$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                f2Var.a(view.findViewById(R.id.i_f), zo1Var);
                view.setOnClickListener(new d2(zo1Var, f2Var));
            }
        }
        return oh5.f0.f319900a;
    }
}
