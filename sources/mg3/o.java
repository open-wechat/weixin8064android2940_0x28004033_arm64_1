package mg3;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.service.a1;
import gf5.jx;
import gf5.vc0;
import java.util.ArrayList;
import pp2.x4;
import wq4.e54;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f304910d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ss0 f304911e;

    public o(j jVar, ss0 ss0Var) {
        this.f304910d = jVar;
        this.f304911e = ss0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/ting/BizProfileTabAudioWithAlbumFragment$initCollectionList$1$2$onBindViewHolder$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x4 x4Var = (x4) n0.c(x4.class);
        Context context = this.f304910d.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ss0 albumInfo = this.f304911e;
        kotlin.jvm.internal.o.f(albumInfo, "$albumInfo");
        ((a1) x4Var).getClass();
        e54 e54Var = new e54();
        e54Var.f397934d = albumInfo.getString(14);
        e54Var.f397941n = 9;
        e54Var.K = true;
        byte[] byteArray = e54Var.toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        jx from = new jx().parseFrom(byteArray);
        kotlin.jvm.internal.o.f(from, "parseFrom(...)");
        bv4.m mVarC = n0.c(j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        j0.eh((j0) mVarC, context, from, vc0.TingScene_BizAudioTab, false, false, 16, null);
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/ting/BizProfileTabAudioWithAlbumFragment$initCollectionList$1$2$onBindViewHolder$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
