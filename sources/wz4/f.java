package wz4;

import android.content.Context;
import android.view.View;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f418579d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qn4.c f418580e;

    public f(i8 i8Var, qn4.c cVar) {
        this.f418579d = i8Var;
        this.f418580e = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingAskShareMvvmView$onItemClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k25.b bVar = k25.b.f285850a;
        Context context = view.getContext();
        o.f(context, "getContext(...)");
        bVar.a(context, this.f418579d, this.f418580e);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingAskShareMvvmView$onItemClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
