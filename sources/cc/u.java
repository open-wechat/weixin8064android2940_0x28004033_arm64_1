package cc;

import android.content.Context;
import com.tencent.kinda.framework.WxCrossServices;

@cv4.b
/* loaded from: classes10.dex */
public class u extends bv4.w {
    @Override // bv4.w
    public void onCreate(Context context) {
        WxCrossServices.tryLoadLibrary();
    }
}
