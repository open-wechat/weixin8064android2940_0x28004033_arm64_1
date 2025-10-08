package com.tencent.mm.plugin.profile.ui.tab;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.pluginsdk.ui.ProfileHdHeadImg;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class b2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v2 f145175d;

    public b2(v2 v2Var) {
        this.f145175d = v2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateAvatar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v vVar = ((d0) this.f145175d.f145395c).f145184a;
        String strH1 = vVar.f145374m.h1();
        Intent intent = new Intent(vVar.f145371g, (Class<?>) ProfileHdHeadImg.class);
        intent.putExtra(gl.d4.COL_USERNAME, strH1);
        intent.putExtra("brand_icon_url", vVar.f145375n);
        MMActivity mMActivity = vVar.f145371g;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(mMActivity, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderController", "doEnterAvatar", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mMActivity.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(mMActivity, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderController", "doEnterAvatar", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateAvatar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
