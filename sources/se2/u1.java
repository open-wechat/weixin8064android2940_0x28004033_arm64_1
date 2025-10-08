package se2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.Arrays;
import java.util.LinkedList;
import wq4.as1;
import wq4.mm1;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class u1 {

    /* renamed from: a, reason: collision with root package name */
    public final i0 f355118a;

    /* renamed from: b, reason: collision with root package name */
    public final ViewGroup f355119b;

    /* renamed from: c, reason: collision with root package name */
    public final View f355120c;

    /* renamed from: d, reason: collision with root package name */
    public final View f355121d;

    /* renamed from: e, reason: collision with root package name */
    public final String f355122e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageView f355123f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f355124g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f355125h;

    /* renamed from: i, reason: collision with root package name */
    public RecyclerView f355126i;

    /* renamed from: j, reason: collision with root package name */
    public View f355127j;

    /* renamed from: k, reason: collision with root package name */
    public TextView f355128k;

    /* renamed from: l, reason: collision with root package name */
    public c0 f355129l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f355130m;

    public u1(i0 visitorCardPlugin, ViewGroup doneWinnerListContainer, View cardContainer, View card) {
        kotlin.jvm.internal.o.g(visitorCardPlugin, "visitorCardPlugin");
        kotlin.jvm.internal.o.g(doneWinnerListContainer, "doneWinnerListContainer");
        kotlin.jvm.internal.o.g(cardContainer, "cardContainer");
        kotlin.jvm.internal.o.g(card, "card");
        this.f355118a = visitorCardPlugin;
        this.f355119b = doneWinnerListContainer;
        this.f355120c = cardContainer;
        this.f355121d = card;
        this.f355122e = "VisitorLotteryCardDoneWidget";
    }

    public final void a(mm1 mm1Var) {
        as1 as1Var;
        LinkedList list = null;
        tr1 tr1Var = mm1Var != null ? (tr1) mm1Var.getCustom(1) : null;
        TextView textView = this.f355124g;
        ViewGroup viewGroup = this.f355119b;
        if (textView != null) {
            String string = viewGroup.getContext().getResources().getString(R.string.dsc);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            Object[] objArr = new Object[1];
            objArr[0] = tr1Var != null ? Integer.valueOf(tr1Var.getInteger(10)) : null;
            String str = String.format(string, Arrays.copyOf(objArr, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            textView.setText(str);
        }
        TextView textView2 = this.f355125h;
        if (textView2 != null) {
            String string2 = viewGroup.getContext().getResources().getString(R.string.f47535dr4);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            Object[] objArr2 = new Object[1];
            objArr2[0] = tr1Var != null ? Integer.valueOf(tr1Var.getInteger(7)) : null;
            String str2 = String.format(string2, Arrays.copyOf(objArr2, 1));
            kotlin.jvm.internal.o.f(str2, "format(...)");
            textView2.setText(str2);
        }
        c0 c0Var = this.f355129l;
        if (c0Var != null) {
            if (mm1Var != null && (as1Var = (as1) mm1Var.getCustom(4)) != null) {
                list = as1Var.getList(0);
            }
            c0Var.w(list, tr1Var);
        }
        c0 c0Var2 = this.f355129l;
        if (c0Var2 != null) {
            c0Var2.notifyDataSetChanged();
        }
    }
}
