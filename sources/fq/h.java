package fq;

import android.view.View;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes3.dex */
public final class h implements d4 {

    /* renamed from: d */
    public final /* synthetic */ i f232689d;

    /* renamed from: e */
    public final /* synthetic */ View f232690e;

    public h(i iVar, View view) {
        this.f232689d = iVar;
        this.f232690e = view;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        this.f232689d.f232692e = true;
        return this.f232690e.performClick();
    }
}
