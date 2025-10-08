package com.tencent.mm.plugin.card.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class n4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q4 f89714d;

    public n4(q4 q4Var) {
        this.f89714d = q4Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CellAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String strSubstring = (String) view.getTag();
        if (!TextUtils.isEmpty(strSubstring)) {
            if (strSubstring.contains(";")) {
                strSubstring = strSubstring.substring(0, strSubstring.indexOf(";"));
            }
            String str = strSubstring;
            q4 q4Var = this.f89714d;
            Context context = q4Var.f89760e;
            tw4.e1.J(context, true, str, "", context.getString(R.string.as2), q4Var.f89760e.getString(R.string.baz), new m4(this, str), null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CellAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
