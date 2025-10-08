package um;

import com.tencent.mm.chatroom.ui.preference.StillNotifyMessagePreference;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m f374195d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar) {
        super(0);
        this.f374195d = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f374195d.J3()).h("room_still_notify_message");
        if (preferenceH instanceof StillNotifyMessagePreference) {
            return (StillNotifyMessagePreference) preferenceH;
        }
        return null;
    }
}
