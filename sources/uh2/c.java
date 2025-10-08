package uh2;

import android.view.Choreographer;
import android.view.View;
import com.tencent.mm.plugin.finder.nearby.ui.bullet.PlayTogetherBulletView;
import com.tencent.mm.sdk.platformtools.m2;
import kh0.i;
import kotlin.jvm.internal.o;
import s65.n0;

/* loaded from: classes2.dex */
public final class c extends n0 {

    /* renamed from: a */
    public final /* synthetic */ PlayTogetherBulletView f372992a;

    public c(PlayTogetherBulletView playTogetherBulletView) {
        this.f372992a = playTogetherBulletView;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        o.g(view, "view");
        PlayTogetherBulletView playTogetherBulletView = this.f372992a;
        if (!z16) {
            i iVar = playTogetherBulletView.f115174e;
            if (iVar != null) {
                iVar.d();
                return;
            }
            return;
        }
        i iVar2 = playTogetherBulletView.f115174e;
        if (iVar2 != null) {
            m2.j("LinearBulletManager", "start: isStart=" + iVar2.f289454e, null);
            if (iVar2.f289454e) {
                return;
            }
            iVar2.f289454e = true;
            Choreographer.getInstance().postFrameCallback(iVar2.f289458i);
        }
    }
}
