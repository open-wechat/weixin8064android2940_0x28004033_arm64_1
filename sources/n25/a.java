package n25;

import android.content.Context;
import android.view.View;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.yi;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ex4.a f308417d;

    public a(ex4.a aVar) {
        this.f308417d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        i8 i8Var;
        String xml;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/msgviewfactory/view/ChattingCardView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ex4.a aVar = this.f308417d;
        if (aVar.getLong(aVar.f25376d + 0) == 0 || (i8Var = sn0.g0.U0.n(aVar.getString(aVar.f25376d + 1), aVar.getLong(aVar.f25376d + 0))) == null) {
            i8Var = new i8();
        }
        i8 i8Var2 = i8Var;
        Context context = view.getContext();
        String strY1 = i8Var2.Y1();
        if (strY1 == null) {
            strY1 = i8Var2.G0();
        }
        String str = strY1;
        rn4.a aVarK = aVar.k();
        if (aVarK == null || (xml = aVarK.toXml()) == null) {
            xml = "";
        }
        yi.b(context, str, xml, d3.E4(i8Var2.V0()), i8Var2.J0() == 0, i8Var2);
        ie0.a.h(this, "com/tencent/mm/ui/msgviewfactory/view/ChattingCardView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
