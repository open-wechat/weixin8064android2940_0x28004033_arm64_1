package h52;

import android.view.View;
import com.tencent.mm.autogen.events.CancelScanTranslationEvent;
import dl.s1;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ x f259150d;

    public s(x xVar) {
        this.f259150d = xVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/commentimage/menu/FinderCommentImageTransAndOcrLogic$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x xVar = this.f259150d;
        ((j) xVar.f259160d).a();
        xVar.b();
        CancelScanTranslationEvent cancelScanTranslationEvent = new CancelScanTranslationEvent();
        int i16 = xVar.f259161e ? 6 : 5;
        s1 s1Var = cancelScanTranslationEvent.f51374g;
        s1Var.f214039a = i16;
        s1Var.f214040b = xVar.f259163g;
        cancelScanTranslationEvent.e();
        xVar.c();
        xVar.f259163g = 0;
        xVar.f259164h = null;
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/commentimage/menu/FinderCommentImageTransAndOcrLogic$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
