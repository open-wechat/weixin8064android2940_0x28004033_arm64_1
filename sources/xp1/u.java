package xp1;

import android.text.Spannable;
import com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText;
import java.util.ArrayList;
import xp1.h;

/* loaded from: classes13.dex */
public abstract class u<V, C extends h> {
    public abstract void a(WXRTEditText wXRTEditText, Object obj);

    public abstract int b();

    public abstract vp1.p c(WXRTEditText wXRTEditText);

    public abstract ArrayList d(Spannable spannable, vp1.p pVar, r rVar);

    public boolean e(int i16, int... iArr) {
        for (int i17 : iArr) {
            if ((i16 & i17) == i17) {
                return true;
            }
        }
        return false;
    }
}
