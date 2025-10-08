package eu0;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.modelbiz.ui.BizProfileCardFragment;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import sv.h;
import xj.i;

/* loaded from: classes8.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizProfileCardFragment f223967d;

    public a(BizProfileCardFragment bizProfileCardFragment) {
        this.f223967d = bizProfileCardFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/modelbiz/ui/BizProfileCardFragment$initBanBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BizProfileCardFragment bizProfileCardFragment = this.f223967d;
        Context context = bizProfileCardFragment.getContext();
        com.tencent.wechat.mm.biz.b bVar = bizProfileCardFragment.f66750n;
        if (context != null && bVar != null) {
            i iVar = (i) n0.c(i.class);
            String str = bVar.f203056o;
            o.f(str, "getBanUrl(...)");
            ((h) iVar).sa(context, str);
        }
        ie0.a.h(this, "com/tencent/mm/modelbiz/ui/BizProfileCardFragment$initBanBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
