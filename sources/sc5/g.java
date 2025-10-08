package sc5;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.live.TXLivePluginDef;

/* loaded from: classes8.dex */
public abstract class g implements a {
    @Override // sc5.a
    public f a(Context context) {
        tc5.j jVar = (tc5.j) this;
        if (!"0".equals(jVar.b(context, "supported"))) {
            return f.a(-10);
        }
        String strB = jVar.b(context, "oaid");
        return TextUtils.isEmpty(strB) ? f.a(TXLivePluginDef.ErrorCode.CODE_PARAMNOTFOUND) : new f(strB, 0);
    }
}
