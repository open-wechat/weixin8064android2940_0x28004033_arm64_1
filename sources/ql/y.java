package ql;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;

/* loaded from: classes.dex */
public abstract class y {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f337901a;

    static {
        boolean z16;
        if (!a3.q()) {
            m2.j("MicroMsg.NotificationSwitchHelper", "isHalfScreenChatEnabled not main process", null);
        } else if (oj.Q()) {
            m2.j("MicroMsg.NotificationSwitchHelper", "isHalfScreenChatEnabled isFoldableDevice ignore", null);
        } else {
            if (!oj.A()) {
                z16 = true;
                f337901a = z16;
                m2.j("MicroMsg.NotificationSwitchHelper", "isHalfScreenChatDeviceSupport: " + z16, null);
            }
            m2.j("MicroMsg.NotificationSwitchHelper", "isHalfScreenChatEnabled isTablet ignore", null);
        }
        z16 = false;
        f337901a = z16;
        m2.j("MicroMsg.NotificationSwitchHelper", "isHalfScreenChatDeviceSupport: " + z16, null);
    }
}
