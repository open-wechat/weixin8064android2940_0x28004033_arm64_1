package mg3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.tab.ting.BaseAudioFragment;
import com.tencent.mm.ui.tools.l6;
import java.util.List;

/* loaded from: classes13.dex */
public final class g extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f304891d;

    /* renamed from: e, reason: collision with root package name */
    public final String f304892e;

    /* renamed from: f, reason: collision with root package name */
    public final String f304893f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f304894g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f304895h;

    /* renamed from: i, reason: collision with root package name */
    public di5.a f304896i;

    public g(List dataList, String str, String str2, Integer num) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        this.f304891d = dataList;
        this.f304892e = str;
        this.f304893f = str2;
        this.f304894g = num;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f304891d.size() + 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (i16 < this.f304891d.size()) {
            return 0;
        }
        return this.f304895h ? 1 : 2;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        if (!(holder instanceof d)) {
            if (holder instanceof b) {
                di5.a aVar = this.f304896i;
                if (aVar != null) {
                    aVar.invoke();
                    return;
                }
                return;
            }
            if (holder instanceof c) {
                c cVar = (c) holder;
                cVar.f304880d.setVisibility(i16 == 0 ? 0 : 8);
                cVar.f304881e.setVisibility(i16 == 0 ? 8 : 0);
                return;
            }
            return;
        }
        d dVar = (d) holder;
        com.tencent.mm.plugin.finder.feed.model.c cVar2 = (com.tencent.mm.plugin.finder.feed.model.c) this.f304891d.get(i16);
        TextView textView = dVar.f304882d;
        if (textView != null) {
            textView.setText(cVar2.f101866a);
        }
        TextView textView2 = dVar.f304884f;
        if (textView2 != null) {
            textView2.setText(BaseAudioFragment.f145335h.a(cVar2.f101868c));
        }
        vu0.a.b().g(cVar2.f101867b, dVar.f304883e);
        dVar.itemView.setOnClickListener(new e(dVar, cVar2, this, i16));
        l6.a(dVar.itemView);
        View view = dVar.itemView;
        kotlin.jvm.internal.o.d(view);
        lq1.a.h(view, "biz_home_aduio_content");
        lq1.a.k(view, 40, 29426);
        lq1.a.a(view, new f(cVar2, this));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.cxj, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new d(viewInflate);
        }
        if (i16 != 1) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.f44796a24, parent, false);
            kotlin.jvm.internal.o.d(viewInflate2);
            return new c(viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a19, parent, false);
        kotlin.jvm.internal.o.d(viewInflate3);
        return new b(viewInflate3);
    }
}
