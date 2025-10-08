package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.RandomAccess;
import wq4.hd4;

/* loaded from: classes2.dex */
public final class c5 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final String f125939d;

    /* renamed from: e, reason: collision with root package name */
    public LinearLayout f125940e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f125941f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f125942g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f125943h;

    /* renamed from: i, reason: collision with root package name */
    public Button f125944i;

    /* renamed from: m, reason: collision with root package name */
    public e f125945m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        String stringExtra = getIntent().getStringExtra("KEY_PARAMS_USERNAME");
        this.f125939d = stringExtra == null ? "" : stringExtra;
    }

    public static final void B3(c5 c5Var, LinkedList linkedList, List list, int i16) {
        c5Var.getClass();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                hd4 hd4Var = new hd4();
                hd4Var.set(0, Long.valueOf(jLongValue));
                hd4Var.set(1, Integer.valueOf(i16));
                linkedList.add(hd4Var);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        View viewFindViewById = getActivity().findViewById(R.id.backBtn);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f125940e = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = getActivity().findViewById(R.id.a5q);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f125941f = (TextView) viewFindViewById2;
        View viewFindViewById3 = getActivity().findViewById(R.id.a5t);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f125942g = (TextView) viewFindViewById3;
        View viewFindViewById4 = getActivity().findViewById(R.id.a5s);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f125943h = (TextView) viewFindViewById4;
        View viewFindViewById5 = getActivity().findViewById(R.id.a5r);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f125944i = (Button) viewFindViewById5;
        TextView textView = this.f125942g;
        if (textView == null) {
            kotlin.jvm.internal.o.o("headerText");
            throw null;
        }
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        LinearLayout linearLayout = this.f125940e;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("backBtn");
            throw null;
        }
        linearLayout.setOnClickListener(new w4(this));
        TextView textView2 = this.f125941f;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("cancelText");
            throw null;
        }
        textView2.setOnClickListener(new x4(this));
        Button button = this.f125944i;
        if (button == null) {
            kotlin.jvm.internal.o.o("doneBtn");
            throw null;
        }
        button.setOnClickListener(new y4(this));
        TextView textView3 = this.f125943h;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("manageText");
            throw null;
        }
        textView3.setOnClickListener(new z4(this));
        TextView textView4 = this.f125941f;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("cancelText");
            throw null;
        }
        textView4.setTextSize(1, 17.0f);
        TextView textView5 = this.f125942g;
        if (textView5 == null) {
            kotlin.jvm.internal.o.o("headerText");
            throw null;
        }
        textView5.setTextSize(1, 17.0f);
        TextView textView6 = this.f125943h;
        if (textView6 == null) {
            kotlin.jvm.internal.o.o("manageText");
            throw null;
        }
        textView6.setTextSize(1, 17.0f);
        Button button2 = this.f125944i;
        if (button2 != null) {
            button2.setTextSize(1, 14.0f);
        } else {
            kotlin.jvm.internal.o.o("doneBtn");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        AppCompatActivity activity = getActivity();
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        RandomAccess dataListJustForAdapter = ((FinderAtFeedManageUIC) d05.z.f207384a.a(activity2).a(FinderAtFeedManageUIC.class)).D3().getDataListJustForAdapter();
        kotlin.jvm.internal.o.e(dataListJustForAdapter, "null cannot be cast to non-null type kotlin.collections.MutableList<com.tencent.mm.plugin.finder.model.BaseFinderFeed>");
        e eVar = new e(activity, kotlin.jvm.internal.m0.b(dataListJustForAdapter));
        this.f125945m = eVar;
        eVar.f126169g.alive();
        e eVar2 = this.f125945m;
        if (eVar2 == null) {
            kotlin.jvm.internal.o.o("stateMachine");
            throw null;
        }
        b5 b5Var = new b5(this);
        ArrayList arrayList = (ArrayList) eVar2.f126168f;
        if (arrayList.contains(b5Var)) {
            return;
        }
        arrayList.add(b5Var);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        e eVar = this.f125945m;
        if (eVar == null) {
            kotlin.jvm.internal.o.o("stateMachine");
            throw null;
        }
        ((ArrayList) eVar.f126168f).clear();
        e eVar2 = this.f125945m;
        if (eVar2 != null) {
            eVar2.f126169g.dead();
        } else {
            kotlin.jvm.internal.o.o("stateMachine");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
    }
}
