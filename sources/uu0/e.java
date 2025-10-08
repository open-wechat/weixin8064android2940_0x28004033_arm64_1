package uu0;

import android.content.Context;
import bv4.w;
import com.tencent.mm.sdk.platformtools.q3;

@cv4.b
/* loaded from: classes6.dex */
public class e extends w {

    /* renamed from: d, reason: collision with root package name */
    public static q3 f375660d;

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        q3 q3Var = f375660d;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(null);
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        q3 q3Var = f375660d;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(null);
        }
    }
}
