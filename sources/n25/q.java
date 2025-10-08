package n25;

import android.content.Context;
import android.view.View;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ux4.f f308507d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f308508e;

    public q(ux4.f fVar, Context context) {
        this.f308507d = fVar;
        this.f308508e = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/msgviewfactory/view/ChattingFinderProductView$onUpdateViewModel$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sn0.f0 f0Var = sn0.g0.U0;
        ux4.f fVar = this.f308507d;
        i8 i8VarN = f0Var.n(fVar.getString(fVar.f25376d + 1), fVar.getLong(fVar.f25376d + 0));
        if (i8VarN == null) {
            m2.e("ChattingFinderProductView", "click product view can not find msg: " + fVar.getLong(fVar.f25376d + 0), null);
            ie0.a.h(this, "com/tencent/mm/ui/msgviewfactory/view/ChattingFinderProductView$onUpdateViewModel$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String str = "ChattingFinderProductView";
        Context context = this.f308508e;
        kotlinx.coroutines.l.d(new LifecycleScope(str, context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null, 0, 4, null), null, null, new p(context, fVar, i8VarN, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/ui/msgviewfactory/view/ChattingFinderProductView$onUpdateViewModel$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
