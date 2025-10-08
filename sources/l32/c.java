package l32;

import android.app.Activity;
import android.view.View;
import bv4.n0;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.Html5Info;
import dz0.pa;
import java.util.ArrayList;
import wq4.f14;

/* loaded from: classes2.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w f295534d;

    public c(w wVar) {
        this.f295534d = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC$initViews$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pa paVar = (pa) mVarC;
        Activity context = this.f295534d.getContext();
        f14 f14Var = new f14();
        FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
        finderJumpInfo.setJumpinfo_type(2);
        Html5Info html5Info = new Html5Info();
        html5Info.setUrl("https://support.weixin.qq.com/cgi-bin/mmsupportacctnodeweb-bin/pages/Lfe1Jj8m4vhEGHxK");
        html5Info.setStyle(1);
        finderJumpInfo.setHtml5_info(html5Info);
        f14Var.set(1, finderJumpInfo);
        pa.Mf(paVar, context, f14Var, null, null, 8, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC$initViews$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
