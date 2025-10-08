package xp4;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class i4 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ j4 f425993d;

    public i4(j4 j4Var) {
        this.f425993d = j4Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        j4 j4Var = this.f425993d;
        Context context = j4Var.f426013d;
        j4Var.f426016g = tw4.e1.P(context, context.getString(R.string.yv), j4Var.f426013d.getString(R.string.zq), false, true, new h4(this));
        return false;
    }
}
