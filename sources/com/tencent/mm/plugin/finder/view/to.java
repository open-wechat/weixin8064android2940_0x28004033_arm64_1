package com.tencent.mm.plugin.finder.view;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class to {

    /* renamed from: a, reason: collision with root package name */
    public final Context f125096a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.l f125097b;

    /* renamed from: c, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.v1 f125098c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f125099d;

    /* renamed from: e, reason: collision with root package name */
    public WxRecyclerAdapter f125100e;

    /* renamed from: f, reason: collision with root package name */
    public final ap f125101f;

    public to(Context context, di5.l selectListener) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(selectListener, "selectListener");
        this.f125096a = context;
        this.f125097b = selectListener;
        this.f125099d = new ArrayList();
        this.f125101f = new ap(new so(this));
    }

    public final void a(List dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        Context context = this.f125096a;
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(context);
        boolean z16 = false;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ap9, (ViewGroup) new FrameLayout(context), false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.f41993i83);
        if (textView != null) {
            com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        }
        WxRecyclerView wxRecyclerView = (WxRecyclerView) viewInflate.findViewById(R.id.f41991i81);
        c75.s sVar = new c75.s() { // from class: com.tencent.mm.plugin.finder.view.LiveChargeBottomSheet$createSelectView$2$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                to toVar = this.this$0;
                return new oo(toVar, new po(toVar));
            }
        };
        ArrayList arrayList = this.f125099d;
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(sVar, arrayList, false);
        wxRecyclerAdapter.f20416o = new qo(this);
        this.f125100e = wxRecyclerAdapter;
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(wxRecyclerView.getContext()));
        wxRecyclerView.setAdapter(this.f125100e);
        ((WeImageView) viewInflate.findViewById(R.id.f41990i80)).setOnClickListener(new ro(this));
        v1Var.k(viewInflate);
        v1Var.B.setBackgroundResource(R.drawable.b8l);
        v1Var.q();
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(dataList, 10));
        Iterator it = dataList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new no(((Number) it.next()).intValue()));
        }
        arrayList.addAll(arrayList2);
        arrayList.add(new no(0));
        WxRecyclerAdapter wxRecyclerAdapter2 = this.f125100e;
        if (wxRecyclerAdapter2 != null) {
            wxRecyclerAdapter2.notifyDataSetChanged();
        }
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null && j45.t.b(mMActivity)) {
            z16 = true;
        }
        if (z16) {
            Dialog dialog = v1Var.f198616d;
            kotlin.jvm.internal.o.f(dialog, "getDialog(...)");
            q7.a(dialog, context);
        }
        this.f125098c = v1Var;
    }
}
