package com.tencent.kinda.framework.module.impl;

import com.tencent.kinda.gen.KindaNotify;
import com.tencent.mm.autogen.events.KindaNotifyEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ji;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class KindaNotifyImpl implements KindaNotify {
    public static final String TAG = "MicroMsg.KindaNotifyImpl";

    @Override // com.tencent.kinda.gen.KindaNotify
    public void notify(String str, HashMap<String, String> map) {
        m2.j(TAG, "key:%s, value:%s", str, map.toString());
        KindaNotifyEvent kindaNotifyEvent = new KindaNotifyEvent();
        ji jiVar = kindaNotifyEvent.f51806g;
        jiVar.getClass();
        jiVar.f213281a = map;
        kindaNotifyEvent.e();
    }
}
