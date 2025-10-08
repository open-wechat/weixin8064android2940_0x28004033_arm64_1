package com.tencent.mm.plugin.ringtone.uic;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class d1 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f149049d;

    /* renamed from: e, reason: collision with root package name */
    public WxRecyclerAdapter f149050e;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayoutManager f149051f;

    /* renamed from: g, reason: collision with root package name */
    public c75.w f149052g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f149049d = oh5.h.a(new a1(this));
    }

    public final WxRecyclerView B3() {
        Object value = ((oh5.n) this.f149049d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WxRecyclerView) value;
    }

    public final void C3() {
        View view;
        View view2;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        Object objA = d05.z.f207384a.a(activity).a(v.class);
        kotlin.jvm.internal.o.f(objA, "get(...)");
        View viewFindViewById = null;
        this.f149050e = q80.r0.T2((q80.r0) objA, false, 1, null);
        B3().setAdapter(this.f149050e);
        View viewInflate = ad.b(getContext()).inflate(R.layout.cgw, (ViewGroup) B3(), false);
        if (viewInflate != null) {
            viewInflate.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            viewInflate.getLayoutParams().height = lk.a(viewInflate.getContext(), 84);
        }
        WeImageView weImageView = (WeImageView) viewInflate.findViewById(R.id.dgo);
        if (oj.C()) {
            weImageView.setImageDrawable(gk.e(getContext(), R.raw.icon_filled_endline_night, getContext().getResources().getColor(R.color.FG_4)));
        } else {
            weImageView.setImageDrawable(gk.e(getContext(), R.raw.icon_filled_endline, getContext().getResources().getColor(R.color.FG_4)));
        }
        weImageView.setVisibility(8);
        WxRecyclerAdapter wxRecyclerAdapter = this.f149050e;
        c75.w wVarK = wxRecyclerAdapter != null ? wxRecyclerAdapter.K(viewInflate, 0, false) : null;
        this.f149052g = wVarK;
        WeImageView weImageView2 = (wVarK == null || (view2 = ((c75.a0) wVarK).f20314d) == null) ? null : (WeImageView) view2.findViewById(R.id.dgo);
        if (weImageView2 != null) {
            weImageView2.setVisibility(8);
        }
        c75.w wVar = this.f149052g;
        if (wVar != null && (view = ((c75.a0) wVar).f20314d) != null) {
            viewFindViewById = view.findViewById(R.id.im8);
        }
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        View view3 = viewFindViewById;
        ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/ringtone/uic/RingtoneFinderAuthorMainUIC", "showLoadingMore", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/ringtone/uic/RingtoneFinderAuthorMainUIC", "showLoadingMore", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 == 6) {
            getActivity().setResult(6, getIntent());
            getActivity().finish();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        B3().setItemAnimator(null);
        B3().f(new b1(this));
        this.f149051f = new LinearLayoutManager(getActivity());
        B3().setLayoutManager(this.f149051f);
        WxRecyclerView wxRecyclerViewB3 = B3();
        c1 c1Var = new c1();
        c1Var.e(1, 10);
        wxRecyclerViewB3.setRecycledViewPool(c1Var);
        kotlinx.coroutines.l.d(getMainScope(), null, null, new z0(this, null), 3, null);
        C3();
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((b3) d05.z.f207384a.a(activity).a(b3.class)).f149037f = 1;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        List data;
        super.onPause();
        WxRecyclerAdapter wxRecyclerAdapter = this.f149050e;
        if (wxRecyclerAdapter == null || (data = wxRecyclerAdapter.getData()) == null) {
            return;
        }
        Iterator it = data.iterator();
        while (it.hasNext()) {
            ((vl3.g) ((vl3.f) it.next())).f384326e = false;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        WxRecyclerAdapter wxRecyclerAdapter = this.f149050e;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyDataSetChanged();
        }
    }
}
