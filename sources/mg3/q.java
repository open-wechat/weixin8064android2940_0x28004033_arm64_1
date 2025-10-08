package mg3;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.service.a1;
import com.tencent.mm.plugin.profile.ui.tab.ting.BizProfileTabAudioWithAlbumFragment;
import gf5.jx;
import gf5.vc0;
import java.util.ArrayList;
import pp2.x4;

/* loaded from: classes13.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextView f304915d;

    /* renamed from: e */
    public final /* synthetic */ BizProfileTabAudioWithAlbumFragment f304916e;

    public q(TextView textView, BizProfileTabAudioWithAlbumFragment bizProfileTabAudioWithAlbumFragment) {
        this.f304915d = textView;
        this.f304916e = bizProfileTabAudioWithAlbumFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/ting/BizProfileTabAudioWithAlbumFragment$initTitle$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x4 x4Var = (x4) n0.c(x4.class);
        Context context = this.f304915d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        hg3.i iVarN = this.f304916e.N();
        ((a1) x4Var).getClass();
        byte[] bArr = iVarN.f261481f;
        if (bArr != null) {
            bv4.m mVarC = n0.c(j0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            jx from = new jx().parseFrom(bArr);
            kotlin.jvm.internal.o.f(from, "parseFrom(...)");
            j0.eh((j0) mVarC, context, from, vc0.TingScene_BizAudioTab, false, false, 16, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/ting/BizProfileTabAudioWithAlbumFragment$initTitle$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
