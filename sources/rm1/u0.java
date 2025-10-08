package rm1;

import com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardNewBaseUI f347089d;

    public u0(CardNewBaseUI cardNewBaseUI) {
        this.f347089d = cardNewBaseUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.CardNewBaseUI", "remove location in task", null);
        CardNewBaseUI.L6(this.f347089d, -3, false, 2, null);
    }
}
