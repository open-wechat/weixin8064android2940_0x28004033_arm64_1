package com.tencent.mm.ui.chatting;

import com.tencent.mm.autogen.events.NewChattingUIStatusEvent;

/* loaded from: classes7.dex */
public class wa {

    /* renamed from: c, reason: collision with root package name */
    public static wa f193274c;

    /* renamed from: a, reason: collision with root package name */
    public int f193275a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f193276b = 0;

    public static wa a() {
        if (f193274c == null) {
            f193274c = new wa();
        }
        return f193274c;
    }

    public void b(int i16) {
        int i17 = this.f193275a;
        if (i17 > 0) {
            this.f193275a = i17 - 1;
            return;
        }
        if (i16 != this.f193276b) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OrzChattingLifecycle", "notifyChattingStatus [%d]", Integer.valueOf(i16));
            NewChattingUIStatusEvent newChattingUIStatusEvent = new NewChattingUIStatusEvent();
            newChattingUIStatusEvent.f51874g.getClass();
            newChattingUIStatusEvent.e();
        }
        if (i16 == 1 || i16 == 4) {
            this.f193276b = i16;
        }
    }
}
