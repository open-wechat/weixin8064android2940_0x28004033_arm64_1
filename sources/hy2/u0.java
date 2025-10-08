package hy2;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public abstract class u0 {
    public static void a(String str, String str2, String str3, DialogInterface.OnClickListener onClickListener, String str4, DialogInterface.OnClickListener onClickListener2) {
        if (x8.K0(str2)) {
            m2.e("MicroMsg.Tinker.TinkerBootsUpdateDialogUI", "msg is null", null);
        } else {
            m2.j("MicroMsg.Tinker.TinkerBootsUpdateDialogUI", "try to show dialog", null);
            x3.h(new t0(str, str2, str3, str4, onClickListener, onClickListener2));
        }
    }
}
