package ef4;

import android.view.View;
import android.widget.CheckBox;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckBox f221048d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f221049e;

    public p(CheckBox checkBox, s sVar) {
        this.f221048d = checkBox;
        this.f221049e = sVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/BuyGoodsBottomDialog$updateCheckBox$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CheckBox checkBox = this.f221048d;
        boolean zIsChecked = checkBox.isChecked();
        s sVar = this.f221049e;
        if (zIsChecked) {
            checkBox.setChecked(false);
            sVar.f221082e.B3(4);
            ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/BuyGoodsBottomDialog$updateCheckBox$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            checkBox.setChecked(true);
            sVar.f221082e.B3(3);
            ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/BuyGoodsBottomDialog$updateCheckBox$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
