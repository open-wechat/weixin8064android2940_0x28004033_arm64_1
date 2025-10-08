package com.tencent.mm.app.plugin.exdevice;

import com.tencent.mm.autogen.events.ExDeviceOpInChattingUIEvent;
import com.tencent.mm.autogen.events.MMSwitchViewPushEvent;
import com.tencent.mm.sdk.event.q;
import dl.lj;
import dl.q6;
import m14.f;

/* loaded from: classes7.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f51062d;

    /* renamed from: e */
    public final /* synthetic */ String f51063e;

    /* renamed from: f */
    public final /* synthetic */ b f51064f;

    public a(b bVar, int i16, String str) {
        this.f51064f = bVar;
        this.f51062d = i16;
        this.f51063e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f51063e;
        int i16 = this.f51062d;
        if (1 == i16) {
            ExDeviceOpInChattingUIEvent exDeviceOpInChattingUIEvent = new ExDeviceOpInChattingUIEvent();
            q6 q6Var = exDeviceOpInChattingUIEvent.f51502g;
            q6Var.f213902a = 0;
            q6Var.f213903b = str;
            q6Var.f213904c = this.f51064f.f51065a.g();
            exDeviceOpInChattingUIEvent.e();
            if (str.equals("gh_43f2581f6fd6")) {
                ((f) q.f181913a.a(f.class)).B3(1);
            }
        }
        MMSwitchViewPushEvent mMSwitchViewPushEvent = new MMSwitchViewPushEvent();
        lj ljVar = mMSwitchViewPushEvent.f51834g;
        ljVar.f213519b = i16;
        ljVar.f213520c = 1;
        ljVar.f213518a = str;
        mMSwitchViewPushEvent.e();
    }
}
