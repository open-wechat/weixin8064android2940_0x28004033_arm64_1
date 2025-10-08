package n25;

import android.content.Context;
import android.view.View;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import wq4.ln2;

/* loaded from: classes3.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ux4.g f308520d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pp2.m f308521e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f308522f;

    public t(ux4.g gVar, pp2.m mVar, Context context) {
        this.f308520d = gVar;
        this.f308521e = mVar;
        this.f308522f = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/msgviewfactory/view/ChattingFinderShopWindowView$onUpdateViewModel$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sn0.f0 f0Var = sn0.g0.U0;
        ux4.g gVar = this.f308520d;
        i8 i8VarN = f0Var.n(gVar.getString(gVar.f25376d + 1), gVar.getLong(gVar.f25376d + 0));
        ln2 ln2Var = this.f308521e.f329506b;
        String str = "ChattingFinderShopWindowView";
        Object obj = this.f308522f;
        kotlinx.coroutines.l.d(new LifecycleScope(str, obj instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) obj : null, 0, 4, null), null, null, new s(i8VarN, this.f308522f, this.f308520d, ln2Var, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/ui/msgviewfactory/view/ChattingFinderShopWindowView$onUpdateViewModel$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
