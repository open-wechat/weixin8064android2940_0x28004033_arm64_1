package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.convert.FinderLiveSwitchRoleConvertFactory;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.k91;

/* loaded from: classes.dex */
public final class yw extends f {

    /* renamed from: h, reason: collision with root package name */
    public final boolean f113732h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.l f113733i;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f113734m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f113735n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yw(Context context, boolean z16, di5.l switchRoleSucceeded) {
        super(context, false, md2.n4.f304134d, false, 10, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(switchRoleSucceeded, "switchRoleSucceeded");
        this.f113732h = z16;
        this.f113733i = switchRoleSucceeded;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.do_;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        rootView.findViewById(R.id.f40426bz2).setOnClickListener(new qw(this));
        View viewFindViewById = rootView.findViewById(R.id.qos);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f113734m = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.r9c);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f113735n = (TextView) viewFindViewById2;
        RecyclerView recyclerView = this.f113734m;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this.f111732d));
        } else {
            kotlin.jvm.internal.o.o("roleListView");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() {
        List list;
        TextView textView = this.f113735n;
        if (textView == null) {
            kotlin.jvm.internal.o.o(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            throw null;
        }
        com.tencent.mm.ui.sj.a(textView);
        zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
        if (v0Var == null || (list = v0Var.K3) == null) {
            list = ph5.p0.f327427d;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(new qd2.e((k91) it.next()));
        }
        arrayList.addAll(arrayList2);
        if (this.f113732h && list.size() < 3) {
            arrayList.add(new qd2.d());
        }
        RecyclerView recyclerView = this.f113734m;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("roleListView");
            throw null;
        }
        recyclerView.setAdapter(new rw(arrayList, new FinderLiveSwitchRoleConvertFactory(new sw(this, list), new tw(this, list))));
        super.u();
    }
}
