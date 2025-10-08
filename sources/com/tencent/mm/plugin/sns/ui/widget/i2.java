package com.tencent.mm.plugin.sns.ui.widget;

import android.graphics.BitmapFactory;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.IOException;

/* loaded from: classes4.dex */
public final class i2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final i2 f161300d = new i2();

    public i2() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IOException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager$getEmoticonDrawable$1");
        String md52 = (String) obj;
        String retPath = (String) obj2;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager$getEmoticonDrawable$1");
        kotlin.jvm.internal.o.g(md52, "md5");
        kotlin.jvm.internal.o.g(retPath, "retPath");
        BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(retPath);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentMediaLoadManager", "emoticon load success:" + md52 + " retPath: " + retPath + " width: " + optionsJ0.outWidth + " height: " + optionsJ0.outHeight, null);
        n2.f161365d.onThumbFinish(md52);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager$getEmoticonDrawable$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager$getEmoticonDrawable$1");
        return f0Var;
    }
}
