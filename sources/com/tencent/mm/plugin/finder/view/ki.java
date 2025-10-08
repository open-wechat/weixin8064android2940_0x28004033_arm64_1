package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.qs3;

/* loaded from: classes.dex */
public abstract class ki {

    /* renamed from: a */
    public com.tencent.mm.ui.widget.dialog.v1 f124501a;

    /* renamed from: b */
    public String f124502b = "";

    /* renamed from: c */
    public final ArrayList f124503c = new ArrayList();

    public final ki a(String title, List dataList, int i16) {
        gi giVar;
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(dataList, "dataList");
        this.f124502b = title;
        ArrayList arrayList = this.f124503c;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(dataList, 10));
        Iterator it = dataList.iterator();
        while (it.hasNext()) {
            qs3 source = (qs3) it.next();
            kotlin.jvm.internal.o.g(source, "source");
            arrayList2.add(new cm(source));
        }
        arrayList.addAll(arrayList2);
        if (i16 >= 0 && i16 < arrayList.size() && (giVar = (gi) ph5.n0.Y(arrayList, i16)) != null) {
            giVar.f124253e = true;
        }
        return this;
    }

    public final com.tencent.mm.ui.widget.dialog.v1 b() {
        com.tencent.mm.ui.widget.dialog.v1 v1Var = this.f124501a;
        if (v1Var != null) {
            return v1Var;
        }
        kotlin.jvm.internal.o.o("bottomSheet");
        throw null;
    }

    public final void c(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f124501a = new com.tencent.mm.ui.widget.dialog.v1(context);
        com.tencent.mm.ui.widget.dialog.v1 v1VarB = b();
        v1VarB.j(R.layout.b9d);
        v1VarB.f198618f.setBackground(null);
        v1VarB.f198618f.findViewById(R.id.euy).setOnClickListener(new hi(this));
        TextView textView = (TextView) v1VarB.f198618f.findViewById(R.id.mzj);
        WxRecyclerView wxRecyclerView = (WxRecyclerView) v1VarB.f198618f.findViewById(R.id.mzi);
        textView.setText(this.f124502b);
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.view.FinderSingleSelectBottomSheet$getAdapter$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                em emVar = (em) this.this$0;
                emVar.getClass();
                return new bm(new dm(emVar));
            }
        }, this.f124503c, false);
        wxRecyclerAdapter.f20416o = new ii(this);
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        wxRecyclerView.setAdapter(wxRecyclerAdapter);
        b().m(new ji(this));
        b().q();
    }
}
