package jc3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.newtips.NormalIconNewTipPreference;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x3;
import d30.l0;

/* loaded from: classes9.dex */
public class f implements l0 {

    /* renamed from: a */
    public final /* synthetic */ NormalIconNewTipPreference f279125a;

    public f(NormalIconNewTipPreference normalIconNewTipPreference) {
        this.f279125a = normalIconNewTipPreference;
    }

    @Override // d30.l0
    public void a(String str, Bitmap bitmap, String str2) {
        x3.h(new e(this, str, (!this.f279125a.Z1 || bitmap == null || bitmap.isRecycled()) ? bitmap != null ? x.o0(bitmap, false, bitmap.getWidth() * 0.1f) : null : x.o0(bitmap, false, bitmap.getWidth() / 2), bitmap));
    }
}
