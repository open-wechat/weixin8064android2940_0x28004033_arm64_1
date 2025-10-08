package w60;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.feature.openmsg.ui.OpenMsgUI;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import oq4.l;
import t60.k;
import u60.n;

/* loaded from: classes.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ OpenMsgUI f389121d;

    public g(OpenMsgUI openMsgUI) {
        this.f389121d = openMsgUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/openmsg/ui/OpenMsgUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k kVar = (k) n0.c(k.class);
        AppCompatActivity context = this.f389121d.getContext();
        o.f(context, "getContext(...)");
        ((n) kVar).getClass();
        e eVar = e.f389116a;
        Intent intent = new Intent();
        intent.putExtra("rawUrl", "https://support.weixin.qq.com/cgi-bin/mmsupportacctnodeweb-bin/pages/5ovo5GKYRLqp7KJZ");
        l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/feature/openmsg/ui/OpenMsgUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
