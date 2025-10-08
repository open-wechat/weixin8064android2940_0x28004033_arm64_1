package vz4;

import android.view.View;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ nx4.c f387737d;

    /* renamed from: e */
    public final /* synthetic */ i8 f387738e;

    public q(nx4.c cVar, i8 i8Var) {
        this.f387737d = cVar;
        this.f387738e = i8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemAppMsgFileMvvm$ChattingItemAppMsgFileTo$filling$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v.f387768t.a(this.f387737d, this.f387738e);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemAppMsgFileMvvm$ChattingItemAppMsgFileTo$filling$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
