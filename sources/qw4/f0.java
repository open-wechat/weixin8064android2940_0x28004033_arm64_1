package qw4;

import com.tencent.mm.sdk.platformtools.d4;
import tw4.d5;

/* loaded from: classes7.dex */
public class f0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f340716d;

    public f0(i0 i0Var) {
        this.f340716d = i0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        d5 d5Var = this.f340716d.f340740g;
        if (d5Var == null) {
            return false;
        }
        d5Var.dismiss();
        return false;
    }
}
