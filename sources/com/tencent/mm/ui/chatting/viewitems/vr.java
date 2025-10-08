package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class vr implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q24.o f192914e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wr f192915f;

    public vr(wr wrVar, com.tencent.mm.storage.i8 i8Var, q24.o oVar) {
        this.f192915f = wrVar;
        this.f192913d = i8Var;
        this.f192914e = oVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemVoiceRemindConfirm$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        tw4.e1.n(this.f192915f.f192999s.g(), R.string.k_9, R.string.k_a, new ur(this), null);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemVoiceRemindConfirm$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
