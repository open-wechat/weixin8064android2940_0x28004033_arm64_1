package ru1;

import bq.v;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;

/* loaded from: classes10.dex */
public class l implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmojiInfo f349663a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EmojiInfo f349664b;

    public l(EmojiInfo emojiInfo, EmojiInfo emojiInfo2) {
        this.f349663a = emojiInfo;
        this.f349664b = emojiInfo2;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.EmojiUtils", "gameToCustom: %s, %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            return null;
        }
        EmojiInfo emojiInfo = this.f349663a;
        emojiInfo.field_catalog = 81;
        EmojiInfo emojiInfo2 = this.f349664b;
        emojiInfo2.field_catalog = 81;
        int iC2 = r4.f().c().c2();
        emojiInfo.field_reserved3 = iC2 + 1;
        emojiInfo2.field_reserved3 = iC2 + 2;
        r4.f().c().P3(emojiInfo);
        r4.f().c().F3(emojiInfo2);
        v vVar = v.f17352a;
        vVar.a(false);
        vVar.c().putBoolean("game_to_custom", true);
        return null;
    }
}
