package vl4;

import android.text.Spannable;
import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import java.util.ArrayList;
import vl4.h;

/* loaded from: classes13.dex */
public abstract class v<V, C extends h> {
    public abstract void a(WXRTEditText wXRTEditText, Object obj);

    public abstract int b();

    public abstract tl4.t c(WXRTEditText wXRTEditText);

    public abstract ArrayList d(Spannable spannable, tl4.t tVar, u uVar);

    public boolean e(int i16, int... iArr) {
        for (int i17 : iArr) {
            if ((i16 & i17) == i17) {
                return true;
            }
        }
        return false;
    }
}
