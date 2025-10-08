package tz2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.label.ui.ContactLabelEditUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.h3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h3 f368285d;

    /* renamed from: e */
    public final /* synthetic */ v f368286e;

    public o(v vVar, h3 h3Var) {
        this.f368286e = vVar;
        this.f368285d = h3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/widget/LabelAdapter$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("");
        h3 h3Var = this.f368285d;
        sb6.append(h3Var.field_labelID);
        String string = sb6.toString();
        String str = h3Var.field_labelName;
        v vVar = this.f368286e;
        vVar.getClass();
        m2.j("MicroMsg.LabelAdapter", "startActivity ContactEditLabel labelID:%s lebalName:%s", string, str);
        Intent intent = new Intent();
        intent.putExtra("label_id", string);
        intent.putExtra("label_name", str);
        intent.putExtra("label_source", "label_source_SNS");
        intent.putExtra("last_page_source_type", 1);
        intent.setClass(vVar.f368293h, ContactLabelEditUI.class);
        Context context = vVar.f368293h;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/label/ui/widget/LabelAdapter", "jumpToLabelEditUI", "(Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/label/ui/widget/LabelAdapter", "jumpToLabelEditUI", "(Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/widget/LabelAdapter$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
