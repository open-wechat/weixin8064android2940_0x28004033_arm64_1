package m04;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f301847d;

    /* renamed from: e */
    public final /* synthetic */ w f301848e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.storage.d3 f301849f;

    public u(View view, long j16, w wVar, com.tencent.mm.storage.d3 d3Var) {
        this.f301847d = view;
        this.f301848e = wVar;
        this.f301849f = d3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.sheet.ContactItemHolder$setContactInfo$$inlined$setThrottleOnClickListener$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/sheet/ContactItemHolder$setContactInfo$$inlined$setThrottleOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f301847d;
        view2.setClickable(false);
        view2.postDelayed(new t(view2), 1000L);
        String strH1 = this.f301849f.h1();
        kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
        w wVar = this.f301848e;
        wVar.getClass();
        SnsMethodCalculate.markStartTimeMs("jumpToUserProfileUI", "com.tencent.mm.plugin.sns.ui.sheet.ContactItemHolder");
        SnsMethodCalculate.markStartTimeMs("startProfile", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        Context context = wVar.f301860d;
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent = new Intent();
        intent.putExtra("Contact_User", strH1);
        intent.putExtra("Contact_Scene", 0);
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 15);
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.i(intent, context);
        SnsMethodCalculate.markEndTimeMs("startProfile", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        SnsMethodCalculate.markEndTimeMs("jumpToUserProfileUI", "com.tencent.mm.plugin.sns.ui.sheet.ContactItemHolder");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/sheet/ContactItemHolder$setContactInfo$$inlined$setThrottleOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.sheet.ContactItemHolder$setContactInfo$$inlined$setThrottleOnClickListener$1");
    }
}
