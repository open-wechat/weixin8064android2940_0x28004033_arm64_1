package fd2;

import android.app.Activity;
import android.graphics.Rect;
import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.webview.ui.tools.widget.a1;
import com.tencent.mm.plugin.webview.ui.tools.widget.m1;
import com.tencent.mm.plugin.webview.ui.tools.widget.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.rtmp.ui.TXCloudVideoView;
import java.lang.ref.WeakReference;
import s00.x0;
import xb0.o2;
import yb0.q2;

/* loaded from: classes6.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ u f227887d;

    /* renamed from: e */
    public final /* synthetic */ n1 f227888e;

    /* renamed from: f */
    public final /* synthetic */ String f227889f;

    public m(u uVar, n1 n1Var, String str) {
        this.f227887d = uVar;
        this.f227888e = n1Var;
        this.f227889f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = this.f227887d;
        int i16 = nk.b(uVar.f227904d).y;
        int iH = uVar.h();
        TXCloudVideoView tXCloudVideoView = (TXCloudVideoView) ((oh5.n) uVar.f227910m).getValue();
        Rect rect = uVar.f227907g;
        if (tXCloudVideoView != null) {
            tXCloudVideoView.getGlobalVisibleRect(rect);
        }
        boolean zN = uVar.n();
        n1 n1Var = this.f227888e;
        int i17 = uVar.f227905e;
        Rect rect2 = uVar.f227908h;
        if (zN) {
            rect2.set(i17, 0, ((int) ((iH * 0.5f) - i17)) + i17, i16);
        } else {
            rect2.set(0, i17, iH, ((int) (((1.0f - n1Var.f177254a) * (i16 - uVar.f227906f)) - i17)) + i17);
        }
        StringBuilder sb6 = new StringBuilder("[calculateViewRect] wh=");
        sb6.append(uVar.h());
        sb6.append(':');
        Activity activity = uVar.f227904d;
        sb6.append(nk.b(activity).y);
        sb6.append(" targetRect=");
        sb6.append(rect2);
        sb6.append(" sourceRect=");
        sb6.append(rect);
        m2.j("LiveRestrictVideoTransition", sb6.toString(), null);
        Object objAa = ((o2) ((q2) n0.c(q2.class))).aa(activity, this.f227889f, null, n1Var);
        m1 m1Var = (m1) objAa;
        m1Var.P.add(new a1(m1Var, uVar));
        MMFinderUI mMFinderUI = activity instanceof MMFinderUI ? (MMFinderUI) activity : null;
        if (mMFinderUI != null) {
            mMFinderUI.addOnConfigurationChangedListener(uVar.f227914q);
        }
        uVar.f227909i = new WeakReference(objAa);
        m1Var.show();
        ((v4) ((x0) n0.c(x0.class))).Ke(1);
        ((r05.d) objAa).f341338o = new l(uVar);
    }
}
