package wx4;

import android.os.Bundle;
import android.view.View;
import android.view.ViewPropertyAnimator;
import bv4.n0;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.service.m4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collection;
import java.util.LinkedList;
import vt.i0;
import wt.e0;

/* loaded from: classes3.dex */
public final class n extends m4 {

    /* renamed from: v, reason: collision with root package name */
    public long f418056v;

    /* renamed from: w, reason: collision with root package name */
    public Boolean f418057w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(wh1.w pageAdapter) {
        super(pageAdapter);
        kotlin.jvm.internal.o.g(pageAdapter, "pageAdapter");
        this.f418056v = -1L;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void P1() {
        this.f87783u = false;
        m2.j("MicroMsg.ImageFloatBallHelper", "onReceivedFinishWhenSwitchBallEvent", null);
        wh1.w wVar = this.f87776n;
        if (wVar != null) {
            wVar.q(false);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public boolean i2(Runnable runnable) {
        boolean zI2 = super.i2(runnable);
        if (zI2) {
            wh1.w wVar = this.f87776n;
            if (wVar instanceof s) {
                s sVar = wVar instanceof s ? (s) wVar : null;
                View view = sVar != null ? sVar.f418069o : null;
                s sVar2 = wVar instanceof s ? (s) wVar : null;
                w2(view, sVar2 != null ? sVar2.f418070p : null);
            }
        }
        return zI2;
    }

    public final void w2(View view, View view2) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        if (view2 == null || (viewPropertyAnimatorAnimate = view2.animate()) == null) {
            return;
        }
        viewPropertyAnimatorAnimate.alpha(0.0f);
        viewPropertyAnimatorAnimate.setDuration(300L);
        viewPropertyAnimatorAnimate.withEndAction(new m(view2));
        viewPropertyAnimatorAnimate.start();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d, zh1.t
    public void x(int i16, String str) {
        super.x(i16, str);
    }

    public final void x2(int i16, long j16, long j17, String str) {
        LinkedList linkedList;
        boolean z16;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j16);
        sb6.append('_');
        sb6.append(j17);
        super.x(i16, sb6.toString());
        U1(1);
        r rVar = r.f418064d;
        BallInfo ballInfo = this.f87720d;
        kotlin.jvm.internal.o.f(ballInfo, "ballInfo");
        String str2 = str == null ? "" : str;
        if (str2.length() == 0) {
            m2.s("MicroMsg.ImageFloatBallMgr", "addImageFloatBall talker is empty", null);
        }
        if (!r.f418066f) {
            ((i0) ((e0) n0.c(e0.class))).da().s(rVar);
            r.f418066f = true;
        }
        LinkedList<q> linkedList2 = r.f418065e;
        if ((linkedList2 instanceof Collection) && linkedList2.isEmpty()) {
            linkedList = linkedList2;
            z16 = false;
        } else {
            for (q qVar : linkedList2) {
                linkedList = linkedList2;
                if (qVar.f418061a == j16 && kotlin.jvm.internal.o.b(qVar.f418063c, str2)) {
                    z16 = true;
                    break;
                }
                linkedList2 = linkedList;
            }
            linkedList = linkedList2;
            z16 = false;
        }
        if (z16) {
            m2.e("MicroMsg.ImageFloatBallMgr", "addImageFloatBall exists", null);
        } else {
            linkedList.add(new q(j16, ballInfo, str2));
        }
        Bundle bundle = this.f87720d.G;
        if (bundle == null) {
            m2.e("MicroMsg.ImageFloatBallHelper", "onCreate, ballInfo.extra is null", null);
            return;
        }
        bundle.putLong("img_gallery_msg_id", j16);
        this.f87720d.G.putLong("img_gallery_msg_svr_id", j17);
        this.f87720d.G.putString("img_gallery_talker", str);
        this.f87720d.G.putString("img_gallery_chatroom_name", str);
    }
}
