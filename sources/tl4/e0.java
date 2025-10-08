package tl4;

import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class e0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WXRTEditText f365643d;

    public e0(WXRTEditText wXRTEditText) {
        this.f365643d = wXRTEditText;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        WXRTEditText wXRTEditText = this.f365643d;
        ul4.c cVar = wXRTEditText.S;
        if (cVar != null && cVar.a() == 1) {
            int i16 = wXRTEditText.S.f374069f;
            wXRTEditText.C();
            wXRTEditText.y(i16, false);
        }
        return true;
    }
}
