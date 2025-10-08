package ni0;

import android.os.Bundle;
import com.tencent.rtmp.TXLiveConstants;
import wk5.n0;

/* loaded from: classes9.dex */
public final class f {
    public f(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(int i16, Bundle bundle) {
        String string;
        return ((Boolean) ((oh5.n) g.f311553e).getValue()).booleanValue() && bundle != null && (string = bundle.getString(TXLiveConstants.EVT_DESCRIPTION)) != null && n0.y(string, "errCode:1003", false);
    }
}
