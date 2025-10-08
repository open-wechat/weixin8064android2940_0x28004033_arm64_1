package vp1;

import com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class t implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WXRTEditText f385352d;

    public t(WXRTEditText wXRTEditText) {
        this.f385352d = wXRTEditText;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        WXRTEditText wXRTEditText = this.f385352d;
        wp1.c cVar = wXRTEditText.S;
        if (cVar != null && cVar.a() == 1) {
            int i16 = wXRTEditText.S.f394169f;
            wXRTEditText.B();
            wXRTEditText.y(i16, false);
        }
        return true;
    }
}
