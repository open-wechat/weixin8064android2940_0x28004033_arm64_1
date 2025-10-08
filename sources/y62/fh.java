package y62;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.Collections;
import wq4.b70;
import wq4.d70;

/* loaded from: classes3.dex */
public final class fh implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ th f430642d;

    public fh(th thVar) {
        this.f430642d = thVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Editable text;
        b70 b70VarJ0;
        d70 d70Var;
        Context context;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController$initCustomGiftTab$2$customTextEditView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        th thVar = this.f430642d;
        EditText editText = thVar.B;
        thVar.getClass();
        if (editText != null) {
            editText.requestFocus();
        }
        InputMethodManager inputMethodManager = (InputMethodManager) ((editText == null || (context = editText.getContext()) == null) ? null : context.getSystemService("input_method"));
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(editText, 0);
        }
        z52.h hVar = thVar.f431790J;
        int integer = (hVar == null || (b70VarJ0 = hVar.J0()) == null || (d70Var = (d70) b70VarJ0.getCustom(1)) == null) ? 0 : d70Var.getInteger(1);
        md2.k4.f304092a.Y2(editText, null, integer, integer, false, com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_1, new sh(thVar, editText));
        if (editText != null) {
            z52.h hVar2 = thVar.f431790J;
            editText.setText(hVar2 != null ? hVar2.I0() : "");
        }
        if (editText != null) {
            Editable text2 = editText.getText();
            editText.setSelection(text2 != null ? text2.length() : 0);
        }
        th.X3(editText, thVar);
        View view2 = thVar.D;
        if (view2 != null) {
            String string = (editText == null || (text = editText.getText()) == null) ? null : text.toString();
            view2.setEnabled(!kotlin.jvm.internal.o.b(string, thVar.f431790J != null ? r7.I0() : null));
        }
        View view3 = thVar.f431795q;
        if (view3 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController", "showCustomTextEditorInput", "(Landroid/widget/EditText;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController", "showCustomTextEditorInput", "(Landroid/widget/EditText;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view4 = thVar.f431804z;
        if (view4 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController", "showCustomTextEditorInput", "(Landroid/widget/EditText;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController", "showCustomTextEditorInput", "(Landroid/widget/EditText;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController$initCustomGiftTab$2$customTextEditView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
