package tz4;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.storage.d8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.qd;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f368440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f368441e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d8 f368442f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ nx4.c f368443g;

    public c(Activity activity, i8 i8Var, d8 d8Var, nx4.c cVar) {
        this.f368440d = activity;
        this.f368441e = i8Var;
        this.f368442f = d8Var;
        this.f368443g = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/asyncitem/ChattingItemText$ChattingItemTextFrom$Companion$initAutoTranslationTail$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((qd) this.f368442f).f192163f = gn.d.f254624a.a(this.f368440d, this.f368441e);
        this.f368443g.G();
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/asyncitem/ChattingItemText$ChattingItemTextFrom$Companion$initAutoTranslationTail$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
