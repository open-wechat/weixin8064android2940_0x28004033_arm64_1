package mg3;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.tab.ting.BizProfileTabAudioWithAlbumFragment;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.tools.l6;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.List;
import wq4.ss0;

/* loaded from: classes3.dex */
public final class p extends c2 {

    /* renamed from: d */
    public final /* synthetic */ List f304912d;

    /* renamed from: e */
    public final /* synthetic */ WxRecyclerView f304913e;

    /* renamed from: f */
    public final /* synthetic */ BizProfileTabAudioWithAlbumFragment f304914f;

    public p(List list, WxRecyclerView wxRecyclerView, BizProfileTabAudioWithAlbumFragment bizProfileTabAudioWithAlbumFragment) {
        this.f304912d = list;
        this.f304913e = wxRecyclerView;
        this.f304914f = bizProfileTabAudioWithAlbumFragment;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f304912d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) throws Resources.NotFoundException {
        j holder = (j) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        ss0 ss0Var = (ss0) this.f304912d.get(i16);
        holder.f304900e.setText(ss0Var.getString(1));
        holder.f304901f.setText(this.f304913e.getContext().getResources().getString(R.string.hnl, Integer.valueOf(ss0Var.getInteger(4))));
        l6.a(holder.itemView);
        pg pgVarA = qg.a(a3.f181960a);
        int dimensionPixelSize = (pgVarA.f196354a - holder.itemView.getContext().getResources().getDimensionPixelSize(R.dimen.dl)) / 2;
        int dimensionPixelOffset = holder.itemView.getContext().getResources().getDimensionPixelOffset(R.dimen.cl);
        if (dimensionPixelSize > dimensionPixelOffset) {
            dimensionPixelSize = dimensionPixelOffset;
        }
        ImageView imageView = holder.f304899d;
        if (dimensionPixelSize > 0) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = dimensionPixelSize;
            layoutParams.height = dimensionPixelSize;
            imageView.setLayoutParams(layoutParams);
        }
        vu0.a.b().g(ss0Var.getString(3), imageView);
        View view = holder.itemView;
        kotlin.jvm.internal.o.d(view);
        lq1.a.h(view, "biz_home_aduio_colle_content");
        lq1.a.k(view, 40, 29426);
        lq1.a.a(view, new n(ss0Var, this.f304914f));
        view.setOnClickListener(new o(holder, ss0Var));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.cxi, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new j(viewInflate);
    }
}
