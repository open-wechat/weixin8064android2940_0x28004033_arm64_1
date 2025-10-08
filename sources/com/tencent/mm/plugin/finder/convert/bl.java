package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import wq4.p82;

/* loaded from: classes3.dex */
public final class bl implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d52.b f97450d;

    /* renamed from: e */
    public final /* synthetic */ ImageView f97451e;

    public bl(d52.b bVar, ImageView imageView) {
        this.f97450d = bVar;
        this.f97451e = imageView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String username;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderLiveMsgConvert$initAvatarClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d52.b bVar = this.f97450d;
        FinderContact finderContactB = bVar.f208196d.b();
        if (finderContactB == null || (username = finderContactB.getUsername()) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderLiveMsgConvert$initAvatarClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("finder_username", username);
        intent.putExtra("key_entrance_type", 0);
        intent.putExtra("key_enter_profile_type", 0);
        intent.putExtra("emFinderWxMsgFromIsThank", bVar.f208196d.p() == 18);
        p82 p82VarN = bVar.f208196d.n();
        intent.putExtra("mention_finder", p82VarN != null ? p82VarN.toByteArray() : null);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.a1 a1Var = b32.a1.f11528a;
        Context context = this.f97451e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        a1Var.t(context, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderLiveMsgConvert$initAvatarClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
