package mg3;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.service.a1;
import com.tencent.mm.plugin.profile.ui.tab.ting.BizProfileTabAudioWithAlbumFragment;
import java.util.ArrayList;
import java.util.List;
import pp2.x4;

/* loaded from: classes13.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f304902d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.c f304903e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BizProfileTabAudioWithAlbumFragment f304904f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f304905g;

    public k(d dVar, com.tencent.mm.plugin.finder.feed.model.c cVar, BizProfileTabAudioWithAlbumFragment bizProfileTabAudioWithAlbumFragment, int i16) {
        this.f304902d = dVar;
        this.f304903e = cVar;
        this.f304904f = bizProfileTabAudioWithAlbumFragment;
        this.f304905g = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/ting/BizProfileTabAudioWithAlbumFragment$initAudioList$1$2$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x4 x4Var = (x4) n0.c(x4.class);
        Context context = this.f304902d.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        List list = this.f304904f.N().f261476a;
        kotlin.jvm.internal.o.d(list);
        ((a1) x4Var).da(context, this.f304903e, list, this.f304905g);
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/ting/BizProfileTabAudioWithAlbumFragment$initAudioList$1$2$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
