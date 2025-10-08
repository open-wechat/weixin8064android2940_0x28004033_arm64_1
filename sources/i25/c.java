package i25;

import android.view.View;
import com.tencent.mm.ui.mmec.NewCardPackageTipPreference;
import kotlin.jvm.internal.o;
import s65.n0;

/* loaded from: classes9.dex */
public final class c extends n0 {

    /* renamed from: a */
    public final /* synthetic */ NewCardPackageTipPreference f266489a;

    public c(NewCardPackageTipPreference newCardPackageTipPreference) {
        this.f266489a = newCardPackageTipPreference;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        o.g(view, "view");
        if (z16) {
            this.f266489a.e1(1);
        }
    }
}
