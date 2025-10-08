package mg3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.tab.ting.BaseAudioFragment;
import com.tencent.mm.plugin.profile.ui.tab.ting.BizProfileTabAudioWithAlbumFragment;
import com.tencent.mm.ui.tools.l6;
import java.util.List;

/* loaded from: classes13.dex */
public final class l extends c2 {

    /* renamed from: d */
    public final /* synthetic */ List f304906d;

    /* renamed from: e */
    public final /* synthetic */ BizProfileTabAudioWithAlbumFragment f304907e;

    public l(List list, BizProfileTabAudioWithAlbumFragment bizProfileTabAudioWithAlbumFragment) {
        this.f304906d = list;
        this.f304907e = bizProfileTabAudioWithAlbumFragment;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f304906d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        d holder = (d) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.plugin.finder.feed.model.c cVar = (com.tencent.mm.plugin.finder.feed.model.c) this.f304906d.get(i16);
        TextView textView = holder.f304882d;
        if (textView != null) {
            textView.setText(cVar.f101866a);
        }
        TextView textView2 = holder.f304884f;
        if (textView2 != null) {
            textView2.setText(BaseAudioFragment.f145335h.a(cVar.f101868c));
        }
        vu0.a.b().g(cVar.f101867b, holder.f304883e);
        holder.itemView.setOnClickListener(new k(holder, cVar, this.f304907e, i16));
        l6.a(holder.itemView);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.cxj, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new d(viewInflate);
    }
}
