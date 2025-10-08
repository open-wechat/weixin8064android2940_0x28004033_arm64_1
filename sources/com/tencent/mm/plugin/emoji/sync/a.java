package com.tencent.mm.plugin.emoji.sync;

import bq.t;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f92244d;

    public a(b bVar) {
        this.f92244d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList<EmojiGroupInfo> arrayListD = t.g().d();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_emoji_group_sync_min_count, 20);
        for (EmojiGroupInfo emojiGroupInfo : arrayListD) {
            if (emojiGroupInfo.field_sync != 2 && !x8.D0(emojiGroupInfo.field_productID, String.valueOf(17))) {
                Object bVar = x8.D0(emojiGroupInfo.field_productID, String.valueOf(17)) ? new fu1.b("com.tencent.xin.emoticon.tusiji") : new fu1.a(emojiGroupInfo.field_productID);
                if (emojiGroupInfo.field_idx < iSa) {
                    arrayList2.add(bVar);
                } else {
                    arrayList.add(bVar);
                }
            }
        }
        b bVar2 = this.f92244d;
        bVar2.f92245a.e();
        bVar2.f92245a.a(arrayList2);
        bVar2.f92245a.b(arrayList);
        k kVar = bVar2.f92245a;
        if (kVar.f92261c) {
            return;
        }
        kVar.f();
    }
}
