package qp;

import android.content.Context;
import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338597d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338597d = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() {
        w6.f(lq.s.f299225a.c());
        w6.f(vj0.b.e() + "emoji/cover/");
        vp.c.f385284b.clear();
        for (EmojiInfo emojiInfo : bq.t.g().a()) {
            if (!ru1.m.l(emojiInfo)) {
                emojiInfo.field_state = 4;
                r4.f().c().P3(emojiInfo);
            }
        }
        ArrayList<EmojiGroupInfo> arrayListD = bq.t.g().d();
        kotlin.jvm.internal.o.f(arrayListD, "getEmojiGroupInfoList(...)");
        for (EmojiGroupInfo emojiGroupInfo : arrayListD) {
            emojiGroupInfo.field_sync = 1;
            r4.f().b().update(emojiGroupInfo, new String[0]);
        }
        bq.t.g().l(true);
        jq.z zVar = jq.k0.f281943q;
        zVar.b(false).b(true);
        zVar.a(false).b(true);
        ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).getClass();
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).da().b();
        co.a.makeText((Context) this.f338597d, (CharSequence) "done", 0).show();
        return oh5.f0.f319900a;
    }
}
