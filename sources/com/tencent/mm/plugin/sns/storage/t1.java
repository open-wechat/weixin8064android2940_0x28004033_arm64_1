package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class t1 {
    public t1(kotlin.jvm.internal.i iVar) {
    }

    public final String a(String username) {
        SnsMethodCalculate.markStartTimeMs("getUserCoverPath", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage$Companion");
        kotlin.jvm.internal.o.g(username, "username");
        String strD = f6.d(l4.ga(), username);
        kotlin.jvm.internal.o.f(strD, "getMediaFilePath(...)");
        String str = strD + username + "bg_";
        SnsMethodCalculate.markEndTimeMs("getUserCoverPath", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage$Companion");
        return str;
    }
}
