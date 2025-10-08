package oe1;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.appbrand.widget.sms.EditVerifyCodeView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class c implements View.OnKeyListener {

    /* renamed from: d */
    public final /* synthetic */ EditVerifyCodeView f318878d;

    public c(EditVerifyCodeView editVerifyCodeView) {
        this.f318878d = editVerifyCodeView;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/sms/EditVerifyCodeView$3", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        if (i16 != 67 || keyEvent.getAction() != 1) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/appbrand/widget/sms/EditVerifyCodeView$3", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
            return false;
        }
        EditVerifyCodeView editVerifyCodeView = this.f318878d;
        StringBuilder sb6 = editVerifyCodeView.f86834e;
        String string = sb6.toString();
        m2.j("MicroMsg.EditVerifyCodeView", "del before str:" + ((Object) sb6), null);
        int length = string.length();
        if (length != 0) {
            if (length > 0 && length <= 6) {
                int i17 = length - 1;
                sb6.delete(i17, length);
                TextView[] textViewArr = editVerifyCodeView.f86836g;
                textViewArr[i17].setVisibility(4);
                textViewArr[i17].setText("");
                editVerifyCodeView.f86835f[i17].setVisibility(0);
            }
            m2.j("MicroMsg.EditVerifyCodeView", "del after str:" + ((Object) sb6), null);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/appbrand/widget/sms/EditVerifyCodeView$3", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return true;
    }
}
