package com.tencent.mm.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class jh implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f195841d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mh f195842e;

    public jh(mh mhVar, int i16) {
        this.f195842e = mhVar;
        this.f195841d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/ServiceNotifySettingsUI$DefaultAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = (String) view.getTag();
        if (TextUtils.isEmpty(str)) {
            ie0.a.h(this, "com/tencent/mm/ui/ServiceNotifySettingsUI$DefaultAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Context context = view.getContext();
        int i16 = this.f195841d;
        tw4.e1.l(context, i16 == 1 ? R.string.f48469hd2 : R.string.f48472hd5, 0, i16 == 1 ? R.string.f48470hd3 : R.string.f46478x1, R.string.aq7, false, new hh(this, str), new ih(this), R.color.f36036su);
        ie0.a.h(this, "com/tencent/mm/ui/ServiceNotifySettingsUI$DefaultAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
