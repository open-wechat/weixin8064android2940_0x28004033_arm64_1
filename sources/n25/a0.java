package n25;

import android.content.Context;
import android.view.View;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f308418d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f308419e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i8 f308420f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qn4.c f308421g;

    public a0(b0 b0Var, Context context, i8 i8Var, qn4.c cVar) {
        this.f308418d = b0Var;
        this.f308419e = context;
        this.f308420f = i8Var;
        this.f308421g = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/msgviewfactory/view/ChattingLiteAppView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f308419e;
        kotlin.jvm.internal.o.f(context, "$context");
        this.f308418d.getClass();
        k25.b.f285850a.a(context, this.f308420f, this.f308421g);
        ie0.a.h(this, "com/tencent/mm/ui/msgviewfactory/view/ChattingLiteAppView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
