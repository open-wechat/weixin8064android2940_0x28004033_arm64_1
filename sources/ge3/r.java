package ge3;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import r53.i3;
import rg0.j1;
import s53.h0;
import tw4.e1;
import wq4.nd4;

/* loaded from: classes6.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u f237804d;

    public r(u uVar) {
        this.f237804d = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/patmsg/ui/PatSuffixSettingDialog$initContentView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u uVar = this.f237804d;
        EditText editText = (EditText) uVar.findViewById(R.id.kpy);
        if (editText != null) {
            Editable text = editText.getText();
            kotlin.jvm.internal.o.f(text, "getText(...)");
            uVar.getClass();
            nd4 nd4Var = new nd4();
            String strO = x8.o(text.toString());
            kotlin.jvm.internal.o.f(strO, "escapeStringForUCC(...)");
            int length = strO.length() - 1;
            int i16 = 0;
            boolean z16 = false;
            while (i16 <= length) {
                boolean z17 = kotlin.jvm.internal.o.i(strO.charAt(!z16 ? i16 : length), 32) <= 0;
                if (z16) {
                    if (!z17) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z17) {
                    i16++;
                } else {
                    z16 = true;
                }
            }
            nd4Var.f405597d = strO.subSequence(i16, length + 1).toString();
            ((lv0.f) ((u1) ((i3) j1.s(i3.class))).Fa()).b(new h0(222, nd4Var));
            Context context = uVar.f237808f;
            uVar.f237816q = e1.P(context, "", context.getString(R.string.gy7), false, false, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/patmsg/ui/PatSuffixSettingDialog$initContentView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
