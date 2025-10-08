package mg3;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.service.a1;
import java.util.ArrayList;
import pp2.x4;

/* loaded from: classes2.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f304885d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.c f304886e;

    /* renamed from: f */
    public final /* synthetic */ g f304887f;

    /* renamed from: g */
    public final /* synthetic */ int f304888g;

    public e(d dVar, com.tencent.mm.plugin.finder.feed.model.c cVar, g gVar, int i16) {
        this.f304885d = dVar;
        this.f304886e = cVar;
        this.f304887f = gVar;
        this.f304888g = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/ting/BizProfileTabAudioAdapter$onBindVideoItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x4 x4Var = (x4) n0.c(x4.class);
        Context context = this.f304885d.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((a1) x4Var).da(context, this.f304886e, this.f304887f.f304891d, this.f304888g);
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/ting/BizProfileTabAudioAdapter$onBindVideoItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
