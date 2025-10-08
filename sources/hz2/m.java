package hz2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchLoginFirst;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchLoginFirstChooseSceneUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KidsWatchLoginFirst f265835d;

    public m(KidsWatchLoginFirst kidsWatchLoginFirst) {
        this.f265835d = kidsWatchLoginFirst;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginFirst$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.KidsWatchLoginFirst", "login button clicked", null);
        ez2.b bVar = ez2.b.f224689d;
        KidsWatchLoginFirst kidsWatchLoginFirst = this.f265835d;
        kidsWatchLoginFirst.f134651n = bVar;
        Intent intent = new Intent();
        String str = kidsWatchLoginFirst.f134645e;
        if (str == null) {
            kotlin.jvm.internal.o.o("loginUrl");
            throw null;
        }
        intent.putExtra("intent.key.login.url", str);
        intent.putExtra("intent.key.device.name", kidsWatchLoginFirst.f134646f);
        intent.putExtra("intent.key.ok.session.list", kidsWatchLoginFirst.f134647g);
        intent.putExtra("intent.key.kids.cnt", kidsWatchLoginFirst.f134649i);
        intent.putExtra("intent.key.need.show.syncmsg.btn", kidsWatchLoginFirst.f134650m);
        intent.setFlags(268435456);
        intent.setClass(kidsWatchLoginFirst, KidsWatchLoginFirstChooseSceneUI.class);
        Context context = a3.f181960a;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginFirst$initView$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginFirst$initView$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginFirst$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
