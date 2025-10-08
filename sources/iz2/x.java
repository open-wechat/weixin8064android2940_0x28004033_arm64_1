package iz2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegRebindUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import rg0.j1;
import tw4.e1;

/* loaded from: classes12.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchRegRebindUI f275230d;

    public x(KidsWatchRegRebindUI kidsWatchRegRebindUI) {
        this.f275230d = kidsWatchRegRebindUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegRebindUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = KidsWatchRegRebindUI.f134691r;
        StringBuilder sb6 = new StringBuilder("startExtReg, ");
        KidsWatchRegRebindUI kidsWatchRegRebindUI = this.f275230d;
        String str = kidsWatchRegRebindUI.f134694g;
        if (str == null) {
            kotlin.jvm.internal.o.o("nickName");
            throw null;
        }
        sb6.append(str);
        sb6.append(", ");
        sb6.append(kidsWatchRegRebindUI.f134700p);
        sb6.append(", ");
        sb6.append(kidsWatchRegRebindUI.f134697m);
        sb6.append(", 4");
        m2.j("MicroMsg.KidsWatchRegRebindUI", sb6.toString(), null);
        j1.d().a(5888, kidsWatchRegRebindUI);
        String str2 = kidsWatchRegRebindUI.f134694g;
        if (str2 == null) {
            kotlin.jvm.internal.o.o("nickName");
            throw null;
        }
        String str3 = kidsWatchRegRebindUI.f134693f;
        if (str3 == null) {
            kotlin.jvm.internal.o.o("mobile");
            throw null;
        }
        boolean z16 = kidsWatchRegRebindUI.f134700p;
        String str4 = kidsWatchRegRebindUI.f134692e;
        if (str4 == null) {
            kotlin.jvm.internal.o.o("loginUrl");
            throw null;
        }
        String str5 = kidsWatchRegRebindUI.f134695h;
        if (str5 == null) {
            kotlin.jvm.internal.o.o("headImgFileID");
            throw null;
        }
        String str6 = kidsWatchRegRebindUI.f134696i;
        if (str6 == null) {
            kotlin.jvm.internal.o.o("headImgAesKey");
            throw null;
        }
        gz2.h hVar = new gz2.h(str2, str3, 4, z16, str4, str5, str6);
        hVar.K(kidsWatchRegRebindUI.f134697m);
        j1.d().g(hVar);
        kidsWatchRegRebindUI.f134699o = e1.P(kidsWatchRegRebindUI, kidsWatchRegRebindUI.getString(R.string.yv), kidsWatchRegRebindUI.getString(R.string.g8h), true, true, new z(hVar, kidsWatchRegRebindUI));
        ie0.a.h(this, "com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegRebindUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
