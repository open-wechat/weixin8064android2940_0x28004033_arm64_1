package com.tencent.mm.plugin.profile.ui.tab;

import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.vas.VASActivity;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class f0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f145216d;

    public f0(v vVar) {
        this.f145216d = vVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderController$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v vVar = this.f145216d;
        vVar.getClass();
        MMActivity mMActivity = vVar.f145371g;
        Intent intent = new Intent(mMActivity.getIntent());
        intent.removeExtra(VASActivity.KEY_IS_FRAGMENT_MODE);
        intent.removeExtra(VASActivity.KEY_LAUNCH_MODE);
        intent.removeExtra(VASActivity.KEY_CLS);
        intent.removeExtra(VASActivity.KEY_DISABLE_COMMON_AREA_CONTROL);
        intent.putExtra("Contact_Scene", x61.b0.CTRL_INDEX);
        oq4.l.j(mMActivity, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderController$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
