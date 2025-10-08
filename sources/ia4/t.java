package ia4;

import android.os.Message;
import android.view.View;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class t implements n3 {

    /* renamed from: d */
    public final /* synthetic */ l0 f268999d;

    public t(l0 l0Var) {
        this.f268999d = l0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        kotlin.jvm.internal.o.g(it, "it");
        if (it.what == 5000) {
            l0 l0Var = this.f268999d;
            com.tencent.mm.plugin.transvoice.model.g gVar = l0Var.f268967f;
            gVar.f165416n = 1;
            gVar.f165417o = System.currentTimeMillis();
            l0Var.f268967f.f165421s = 0;
            e4 e4Var = l0Var.H;
            if (e4Var != null) {
                e4Var.d();
            }
            com.tencent.mm.plugin.transvoice.model.e eVar = l0Var.f268982w;
            if (eVar != null) {
                eVar.b(false, false);
            }
            if (!x8.K0(l0Var.f268984x0)) {
                MMEditText mMEditText = l0Var.f268972n;
                if (mMEditText != null) {
                    mMEditText.setFocusable(true);
                }
                MMEditText mMEditText2 = l0Var.f268972n;
                if (mMEditText2 != null) {
                    mMEditText2.setFocusableInTouchMode(true);
                }
            }
            MMEditText mMEditText3 = l0Var.f268972n;
            if (mMEditText3 != null) {
                mMEditText3.setText(l0Var.f268984x0);
            }
            View view = l0Var.f268974p;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog$init$14", "handleMessage", "(Landroid/os/Message;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog$init$14", "handleMessage", "(Landroid/os/Message;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return true;
    }
}
