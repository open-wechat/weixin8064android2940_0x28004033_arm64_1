package com.tencent.mm.plugin.finder.activity.uic;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.qa;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import md2.k4;

/* loaded from: classes.dex */
public final class w0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f96474d;

    public w0(c1 c1Var) {
        this.f96474d = c1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/uic/FinderActivityPostUIC$initView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c1 c1Var = this.f96474d;
        AppCompatActivity activity = c1Var.getActivity();
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.P3).getValue()).p()).intValue();
        ((f12.a1) ((qa) bv4.n0.c(qa.class))).getClass();
        Date date = new Date(k4.f304092a.P0());
        Calendar calendar = Calendar.getInstance();
        ArrayList arrayList2 = new ArrayList();
        int i16 = 1;
        int i17 = (date.getHours() < 23 || date.getMinutes() < 55) ? 0 : 1;
        int i18 = i17;
        while (i18 < iIntValue) {
            calendar.setTime(date);
            calendar.set(5, calendar.get(5) + i18);
            int i19 = calendar.get(5);
            int i26 = calendar.get(2) + i16;
            if (i18 == i17) {
                arrayList2.add(a3.f181960a.getResources().getString(R.string.fd_));
            } else if (i18 == i17 + 1) {
                arrayList2.add(a3.f181960a.getResources().getString(R.string.e0g, Integer.valueOf(i26), Integer.valueOf(i19)) + ' ' + a3.f181960a.getResources().getString(R.string.fda));
            } else if (i18 == i17 + 2) {
                arrayList2.add(a3.f181960a.getResources().getString(R.string.e0g, Integer.valueOf(i26), Integer.valueOf(i19)) + ' ' + a3.f181960a.getResources().getString(R.string.f47989fd1));
            } else {
                int i27 = calendar.get(7);
                arrayList2.add(a3.f181960a.getResources().getString(R.string.e0g, Integer.valueOf(i26), Integer.valueOf(i19)) + ' ' + w2.q(activity, i27 + (-2) >= 0 ? i27 - 1 : 7, oa.b.CAMPAIGN));
            }
            i18++;
            i16 = 1;
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            m2.j("getNoticePicker", (String) it.next(), null);
        }
        qa qaVar = (qa) bv4.n0.c(qa.class);
        int size = arrayList2.size();
        ((f12.a1) qaVar).getClass();
        k4 k4Var = k4.f304092a;
        ArrayList arrayListX0 = k4.x0(k4Var, size, R.string.cmx, true, null, 8, null);
        oh5.l lVar = new oh5.l(arrayList2, arrayListX0);
        com.tencent.mm.ui.widget.picker.b0 b0Var = new com.tencent.mm.ui.widget.picker.b0(c1Var.getActivity(), arrayList2, arrayListX0);
        Calendar calendar2 = Calendar.getInstance();
        ((f12.a1) ((qa) bv4.n0.c(qa.class))).getClass();
        calendar2.setTimeInMillis(k4Var.P0());
        b0Var.j(c1Var.f96371y, c1Var.f96372z);
        String string = c1Var.getActivity().getResources().getString(R.string.dbj);
        Button button = b0Var.f198842i;
        if (button != null) {
            button.setText(string);
        }
        b0Var.f198851u = new b1(b0Var, c1Var, lVar);
        View viewInflate = LayoutInflater.from(c1Var.getActivity()).inflate(R.layout.aes, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        b0Var.g(viewInflate);
        int color = c1Var.getActivity().getResources().getColor(R.color.f35366a6);
        Button button2 = b0Var.f198843m;
        if (button2 != null) {
            button2.setTextColor(color);
        }
        Button button3 = b0Var.f198842i;
        if (button3 != null) {
            button3.setBackgroundResource(R.drawable.f37860jk);
        }
        b0Var.l();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/uic/FinderActivityPostUIC$initView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
