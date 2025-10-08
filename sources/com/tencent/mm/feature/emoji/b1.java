package com.tencent.mm.feature.emoji;

import android.content.Context;

@cv4.b(dependencies = {g1.class})
/* loaded from: classes10.dex */
public final class b1 extends bv4.w implements com.tencent.mm.feature.emoji.api.d6 {
    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (com.tencent.mm.app.h5.a(context) != com.tencent.mm.app.h5.f50837i) {
            com.tencent.mm.smiley.g.b();
        }
        if (com.tencent.mm.app.h5.a(context) == com.tencent.mm.app.h5.f50836h) {
            pu4.i iVar = pu4.i.f330806a;
            ah0.v.K("StickerFileManager_cleanFile", true, pu4.h.f330805d);
        }
    }
}
