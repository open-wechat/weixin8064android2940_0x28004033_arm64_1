package hz2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchLoginCardChooseUI;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchLoginFirst;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchLoginCardChooseUI f265830d;

    public h(KidsWatchLoginCardChooseUI kidsWatchLoginCardChooseUI) {
        this.f265830d = kidsWatchLoginCardChooseUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginCardChooseUI$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("KidsWatchLoginCardChooseUI", "click switch count button", null);
        Intent intent = new Intent();
        KidsWatchLoginCardChooseUI kidsWatchLoginCardChooseUI = this.f265830d;
        String str = kidsWatchLoginCardChooseUI.f134637e;
        if (str == null) {
            kotlin.jvm.internal.o.o("loginUrl");
            throw null;
        }
        intent.putExtra("intent.key.login.url", str);
        intent.putExtra("intent.key.device.name", kidsWatchLoginCardChooseUI.f134638f);
        intent.putExtra("intent.key.ok.session.list", kidsWatchLoginCardChooseUI.f134639g);
        intent.putExtra("intent.key.ok.reg.btn", kidsWatchLoginCardChooseUI.f134640h);
        intent.putExtra("intent.key.kids.cnt", kidsWatchLoginCardChooseUI.f134641i);
        intent.putExtra("intent.key.enter.login.first", 2);
        intent.putExtra("intent.key.need.show.syncmsg.btn", kidsWatchLoginCardChooseUI.f134642m);
        intent.setFlags(268435456);
        intent.setClass(a3.f181960a, KidsWatchLoginFirst.class);
        Context context = a3.f181960a;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginCardChooseUI$initView$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginCardChooseUI$initView$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginCardChooseUI$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
