package tz2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.storage.h3;
import com.tencent.mm.ui.contact.privacy.SelectPrivacyContactsFromRangeUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import nt0.w1;

/* loaded from: classes.dex */
public class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h3 f368283d;

    /* renamed from: e */
    public final /* synthetic */ v f368284e;

    public n(v vVar, h3 h3Var) {
        this.f368284e = vVar;
        this.f368283d = h3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/widget/LabelAdapter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("");
        h3 h3Var = this.f368283d;
        sb6.append(h3Var.field_labelID);
        String string = sb6.toString();
        String str = h3Var.field_labelName;
        v vVar = this.f368284e;
        vVar.getClass();
        HashSet hashSet = new HashSet();
        ArrayList arrayListO2 = kz2.r.aa().o2(string);
        if (arrayListO2 != null && arrayListO2.size() > 0) {
            hashSet.addAll(arrayListO2);
        }
        String strS = w1.s();
        if (hashSet.contains(strS)) {
            hashSet.remove(strS);
        }
        Context context = vVar.f368293h;
        Intent intent = new Intent(context, (Class<?>) SelectPrivacyContactsFromRangeUI.class);
        intent.putExtra("last_page_source_type", 1);
        intent.putExtra("list_type", 1);
        intent.putExtra("filter_type", "@all.contact.android");
        intent.putExtra("only_show_contact", true);
        if (context instanceof Activity) {
            intent.putExtra("key_label_click_source", ((Activity) context).getIntent().getIntExtra("key_label_click_source", 0));
        }
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 22);
        if (hashSet.size() > 0) {
            intent.putExtra("titile", str + "(" + hashSet.size() + ")");
        } else {
            intent.putExtra("titile", str);
        }
        intent.putExtra("list_type", 1);
        intent.putExtra("already_select_contact", (String[]) hashSet.toArray(new String[0]));
        Activity activity = (Activity) context;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(TXLiteAVCode.WARNING_AUDIO_RECORDING_WRITE_FAIL));
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.k(activity, arrayList2.toArray(), "com/tencent/mm/plugin/label/ui/widget/LabelAdapter", "gotoSingleLebalContact", "(Ljava/lang/String;Ljava/lang/String;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/widget/LabelAdapter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
