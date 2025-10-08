package uz3;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import is4.a;
import uq3.q0;

/* loaded from: classes4.dex */
public class h implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f377127d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f377128e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f377129f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f377130g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.ui.item.n f377131h;

    public h(com.tencent.mm.plugin.sns.ui.item.n nVar, ViewGroup viewGroup, q0 q0Var, String str, int i16) {
        this.f377131h = nVar;
        this.f377127d = viewGroup;
        this.f377128e = q0Var;
        this.f377129f = str;
        this.f377130g = i16;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$4");
        ViewGroup viewGroup = this.f377127d;
        if (!viewGroup.isAttachedToWindow()) {
            SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$4");
            return true;
        }
        com.tencent.mm.plugin.sns.ui.item.n nVar = this.f377131h;
        int height = com.tencent.mm.plugin.sns.ui.item.n.G(nVar).H0.getHeight();
        int height2 = viewGroup.getHeight();
        if (height <= 0 || height2 <= 0) {
            m2.s("MiroMsg.CardAdTimeLineItem", "checkShowLivingAnim, contentH==0", null);
        } else {
            int iB = (height - height2) + a.b(nVar.f159342f, 8);
            com.tencent.mm.plugin.sns.ui.item.n.G(nVar).f159467i1.d(this.f377128e, this.f377129f, this.f377130g, iB);
            com.tencent.mm.plugin.sns.ui.item.n.G(nVar).f159467i1.setVisibility(0);
        }
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$4");
        return true;
    }
}
