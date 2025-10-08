package rz2;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.searchLabel.LabelSearchUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LabelSearchUI f351165d;

    public f(LabelSearchUI labelSearchUI) {
        this.f351165d = labelSearchUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/searchLabel/LabelSearchUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = LabelSearchUI.f134896u;
        LabelSearchUI labelSearchUI = this.f351165d;
        labelSearchUI.getClass();
        Intent intent = new Intent();
        ArrayList arrayListP1 = x8.P1((String[]) ((LinkedList) labelSearchUI.f134904o.f351149e).toArray(new String[0]));
        if (arrayListP1 == null) {
            arrayListP1 = new ArrayList();
        }
        String string = labelSearchUI.getResources().getString(R.string.g9w, Integer.valueOf(arrayListP1.size()));
        if (labelSearchUI.f134908s) {
            co.a.makeText(labelSearchUI, string, 0).show();
        }
        intent.putExtra("contact_choose_label_list", x8.c1(arrayListP1, ","));
        labelSearchUI.setResult(-1, intent);
        labelSearchUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/searchLabel/LabelSearchUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
