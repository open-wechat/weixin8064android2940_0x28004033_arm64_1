package in;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mx4.a f271164d;

    public i0(mx4.a aVar) {
        this.f271164d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatting/viewfactory/ContactItemView$updateViewModel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        mx4.a aVar = this.f271164d;
        di5.l lVar = aVar.f307686h;
        if (lVar != null) {
            lVar.invoke(aVar);
        }
        m2.j("MicroMsg.ContactItemView", "onClick, viewModel: " + aVar, null);
        ie0.a.h(this, "com/tencent/mm/chatting/viewfactory/ContactItemView$updateViewModel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
