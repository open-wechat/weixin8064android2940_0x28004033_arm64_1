package com.tencent.mm.plugin.emoji.ui;

import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f92530d;

    public e0(EmojiCustomUI emojiCustomUI, ArrayList arrayList) {
        this.f92530d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = 0;
        while (true) {
            ArrayList arrayList = this.f92530d;
            if (i16 >= arrayList.size()) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiCustomUI", "delete md5List md5:%s", arrayList.get(i16));
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            EmojiInfo emojiInfoX1 = r4.f().c().X1((String) arrayList.get(i16));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10613, arrayList.get(i16), emojiInfoX1.field_groupId, emojiInfoX1.field_designerID, emojiInfoX1.field_activityid);
            i16++;
        }
    }
}
