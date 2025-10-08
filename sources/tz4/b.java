package tz4;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.storage.d8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.wp;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f368430d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f368431e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d8 f368432f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ nx4.c f368433g;

    public b(Activity activity, i8 i8Var, d8 d8Var, nx4.c cVar) {
        this.f368430d = activity;
        this.f368431e = i8Var;
        this.f368432f = d8Var;
        this.f368433g = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/asyncitem/ChattingItemText$ChattingItemTextFrom$Companion$initAutoTranslationTail$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((wp) this.f368432f).f192992e = gn.d.f254624a.a(this.f368430d, this.f368431e);
        this.f368433g.G();
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/asyncitem/ChattingItemText$ChattingItemTextFrom$Companion$initAutoTranslationTail$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
