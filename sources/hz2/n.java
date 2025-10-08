package hz2;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchLoginFirst;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegGetInfoUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public final class n implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KidsWatchLoginFirst f265836d;

    public n(KidsWatchLoginFirst kidsWatchLoginFirst) {
        this.f265836d = kidsWatchLoginFirst;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        StringBuilder sb6 = new StringBuilder("reg button clicked, isShowRegBtn:");
        KidsWatchLoginFirst kidsWatchLoginFirst = this.f265836d;
        sb6.append(kidsWatchLoginFirst.f134648h);
        m2.j("MicroMsg.KidsWatchLoginFirst", sb6.toString(), null);
        Intent intent = new Intent();
        String str = kidsWatchLoginFirst.f134645e;
        if (str == null) {
            kotlin.jvm.internal.o.o("loginUrl");
            throw null;
        }
        intent.putExtra("intent.key.login.url", str);
        intent.putExtra("intent.key.device.name", kidsWatchLoginFirst.f134646f);
        intent.setFlags(268435456);
        intent.setClass(kidsWatchLoginFirst, KidsWatchRegGetInfoUI.class);
        Context context = a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginFirst$initView$3$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginFirst$initView$3$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        kidsWatchLoginFirst.f134651n = ez2.b.f224690e;
        gz2.g gVar = gz2.g.f257164a;
        gz2.c cVar = gz2.c.f257148e;
        String str2 = kidsWatchLoginFirst.f134645e;
        if (str2 != null) {
            gVar.a(cVar, str2, gz2.e.f257158e, gz2.d.f257153f, kidsWatchLoginFirst.f134649i, 0);
        } else {
            kotlin.jvm.internal.o.o("loginUrl");
            throw null;
        }
    }
}
