package ia4;

import android.view.View;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public final class j0 implements gw0.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f268962a;

    public j0(l0 l0Var) {
        this.f268962a = l0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    @Override // gw0.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.String[] r5, java.util.List r6) {
        /*
            r4 = this;
            java.lang.String r0 = "MicroMsg.TransVoiceDialog"
            java.lang.String r1 = "onRes."
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            ia4.l0 r0 = r4.f268962a
            r0.Z = r6
            com.tencent.mm.sdk.platformtools.q3 r6 = r0.L
            r1 = 5000(0x1388, float:7.006E-42)
            if (r6 == 0) goto L15
            r6.removeMessages(r1)
        L15:
            com.tencent.mm.sdk.platformtools.q3 r6 = r0.L
            if (r6 == 0) goto L1e
            r2 = 5000(0x1388, double:2.4703E-320)
            r6.sendEmptyMessageDelayed(r1, r2)
        L1e:
            r6 = 0
            r1 = 1
            if (r5 == 0) goto L33
            r2 = r5[r6]
            if (r2 == 0) goto L33
            int r2 = r2.length()
            if (r2 <= 0) goto L2e
            r2 = r1
            goto L2f
        L2e:
            r2 = r6
        L2f:
            if (r2 != r1) goto L33
            r2 = r1
            goto L34
        L33:
            r2 = r6
        L34:
            if (r2 == 0) goto L64
            r5 = r5[r6]
            java.lang.String r6 = "<set-?>"
            kotlin.jvm.internal.o.g(r5, r6)
            r0.f268984x0 = r5
            com.tencent.mm.plugin.transvoice.model.g r6 = r0.f268967f
            int r5 = r5.length()
            r6.f165418p = r5
            boolean r5 = r0.I
            if (r5 != 0) goto L64
            r0.I = r1
            com.tencent.mm.ui.widget.MMEditText r5 = r0.f268972n
            if (r5 != 0) goto L52
            goto L55
        L52:
            r5.setFocusable(r1)
        L55:
            com.tencent.mm.ui.widget.MMEditText r5 = r0.f268972n
            if (r5 != 0) goto L5a
            goto L5d
        L5a:
            r5.setFocusableInTouchMode(r1)
        L5d:
            com.tencent.mm.ui.widget.MMEditText r5 = r0.f268972n
            if (r5 == 0) goto L64
            r5.requestFocus()
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ia4.j0.a(java.lang.String[], java.util.List):void");
    }

    @Override // gw0.b
    public void b(List list) {
    }

    @Override // gw0.b
    public void c(String str, boolean z16, boolean z17) {
    }

    @Override // gw0.b
    public void d() {
    }

    @Override // gw0.b
    public void e(int i16) {
        m2.j("MicroMsg.TransVoiceDialog", "onRecognizeFinish.", null);
        l0 l0Var = this.f268962a;
        l0Var.I = false;
        com.tencent.mm.plugin.transvoice.model.g gVar = l0Var.f268967f;
        gVar.f165421s = 1;
        gVar.f165417o = System.currentTimeMillis();
        q3 q3Var = l0Var.L;
        if (q3Var != null) {
            q3Var.removeMessages(5000);
        }
        e4 e4Var = l0Var.H;
        if (e4Var != null) {
            e4Var.d();
        }
        l0.w(l0Var);
        View view = l0Var.f268974p;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog$startTrans$1", "onRecognizeFinish", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog$startTrans$1", "onRecognizeFinish", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // gw0.b
    public void f(int i16, int i17, int i18, long j16) {
        m2.j("MicroMsg.TransVoiceDialog", "onError, errType: %d, errCode: %d, localCode: %d, voiceid: %d.", Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i16), Long.valueOf(j16));
        com.tencent.mm.plugin.transvoice.model.g gVar = this.f268962a.f268967f;
        gVar.f165421s = 0;
        gVar.f165417o = System.currentTimeMillis();
    }

    @Override // gw0.b
    public void g() {
    }
}
