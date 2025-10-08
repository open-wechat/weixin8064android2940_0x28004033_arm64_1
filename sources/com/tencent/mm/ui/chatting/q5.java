package com.tencent.mm.ui.chatting;

import android.view.View;
import com.tencent.mm.ui.chatting.viewitems.gt;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public abstract class q5 implements View.OnClickListener {

    /* renamed from: f */
    public static final ThreadLocal f190061f = new ThreadLocal();

    /* renamed from: d */
    public final nx4.c f190062d;

    /* renamed from: e */
    public final gt f190063e;

    public q5(nx4.c cVar) {
        this.f190063e = null;
        this.f190062d = cVar;
    }

    public abstract void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var);

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.tencent.mm.storage.i8 i8VarB;
        gt gtVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChattingListEventListener$ChattingListClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        gt gtVar2 = (gt) view.getTag();
        nx4.c cVar = this.f190062d;
        if (gtVar2 == null) {
            i8VarB = null;
        } else {
            try {
                i8VarB = gt.b(gtVar2.f191146d, cVar);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("ItemDataTag", th6, "getCurrentMsg err", new Object[0]);
                i8VarB = gtVar2.f180291a;
            }
        }
        if (i8VarB == null && (gtVar = this.f190063e) != null) {
            i8VarB = gtVar.f180291a;
        }
        if (i8VarB == null) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingListEventListener$ChattingListClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        ThreadLocal threadLocal = f190061f;
        threadLocal.set(i8VarB);
        a(view, cVar, i8VarB);
        threadLocal.set(null);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingListEventListener$ChattingListClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public q5(nx4.c cVar, gt gtVar) {
        this.f190063e = null;
        this.f190062d = cVar;
        this.f190063e = gtVar;
    }
}
