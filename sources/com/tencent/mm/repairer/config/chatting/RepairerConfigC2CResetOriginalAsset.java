package com.tencent.mm.repairer.config.chatting;

import android.content.Context;
import com.tencent.mm.repairer.group.RepairerGroupChatting;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ur4.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/chatting/RepairerConfigC2CResetOriginalAsset;", "Lur4/a;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigC2CResetOriginalAsset extends a {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_C2CResetOriginalAsset";
    }

    @Override // ur4.g
    public String c() {
        return "C2C\u4f1a\u8bdd-\u91cd\u7f6e\u539f\u56fe/\u539f\u89c6\u9891/\u539f\u6587\u4ef6";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupChatting.class;
    }

    @Override // ur4.a
    public void g(Context context) {
        o.g(context, "context");
        r4.H(a3.e()).remove("UseC2COriginalAssetPath");
        co.a.makeText(context, "\u5df2\u91cd\u7f6e", 0).show();
    }
}
