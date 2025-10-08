package vi2;

import android.content.Intent;
import com.tencent.mm.ui.v9;

/* loaded from: classes.dex */
public final class q4 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f382364d;

    public q4(di5.l lVar) {
        this.f382364d = lVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PostRealNameAuthUIC", "[checkRealName] requestCode:" + i16 + ", resultCode:" + i17, null);
        if (i16 == 30001) {
            di5.l lVar = this.f382364d;
            if (i17 == -1) {
                lVar.invoke(Boolean.TRUE);
            } else {
                lVar.invoke(Boolean.FALSE);
            }
        }
    }
}
