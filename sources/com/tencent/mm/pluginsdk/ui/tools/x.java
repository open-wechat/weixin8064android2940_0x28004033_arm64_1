package com.tencent.mm.pluginsdk.ui.tools;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public class x extends c75.r {

    /* renamed from: e */
    public final /* synthetic */ AppChooserUI f181499e;

    public x(AppChooserUI appChooserUI) {
        this.f181499e = appChooserUI;
    }

    @Override // c75.r
    public int e() {
        return R.layout.acu;
    }

    @Override // c75.r
    public void h(c75.s0 s0Var, c75.c cVar, int i16, int i17, boolean z16, List list) {
        com.tencent.mm.pluginsdk.ui.otherway.v vVar = (com.tencent.mm.pluginsdk.ui.otherway.v) cVar;
        View view = s0Var.itemView;
        int i18 = vVar.f180596i ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/tools/AppChooserUI$AppDefaultInfoItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/pluginsdk/ui/otherway/DisplayResolveInfo;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/tools/AppChooserUI$AppDefaultInfoItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/pluginsdk/ui/otherway/DisplayResolveInfo;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        AppChooseItemCheckedView appChooseItemCheckedView = (AppChooseItemCheckedView) s0Var.n(R.id.e1w);
        appChooseItemCheckedView.f180892d = true;
        appChooseItemCheckedView.a();
        appChooseItemCheckedView.getTitleTv().setText(vVar.f180592e);
        if (appChooseItemCheckedView.getIconImg() != null) {
            appChooseItemCheckedView.getIconImg().setImageDrawable(vVar.f180593f);
        }
        appChooseItemCheckedView.setChecked(this.f181499e.f180909r.a(vVar));
        s0Var.itemView.setOnClickListener(new w(this, vVar));
    }
}
