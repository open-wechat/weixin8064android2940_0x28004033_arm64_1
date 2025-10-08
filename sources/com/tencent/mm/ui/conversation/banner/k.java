package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.contact.SelectContactUI;
import com.tencent.mm.ui.contact.h5;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;

/* loaded from: classes7.dex */
public class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f194625d;

    public k(l lVar) {
        this.f194625d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/banner/ChattingRecommendBanner$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l lVar = this.f194625d;
        Intent intent = new Intent((Context) lVar.f438412g.get(), (Class<?>) SelectContactUI.class);
        h5.e();
        intent.putExtra("list_attr", h5.f193825a & (-257));
        intent.putExtra("list_type", 10);
        intent.putExtra("received_card_name", lVar.f194640m);
        intent.putExtra("recommend_friends", true);
        intent.putExtra("titile", ((Context) lVar.f438412g.get()).getString(R.string.f45901fx));
        Context context = (Context) lVar.f438412g.get();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/ui/conversation/banner/ChattingRecommendBanner$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/conversation/banner/ChattingRecommendBanner$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        n8.b().o().b(lVar.f194640m);
        n8.b().o().b(lVar.f194641n);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11003, lVar.f194640m, 2, 0);
        ie0.a.h(this, "com/tencent/mm/ui/conversation/banner/ChattingRecommendBanner$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
