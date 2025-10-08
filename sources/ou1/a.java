package ou1;

import bv4.n0;
import com.tencent.mm.feature.emoji.api.s5;
import com.tencent.mm.feature.emoji.b0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.widget.dialog.l3;
import ht4.e0;
import uu4.l;

/* loaded from: classes10.dex */
public final class a implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f322480a;

    public a(g gVar) {
        this.f322480a = gVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        g gVar = this.f322480a;
        gVar.getClass();
        ((b0) n0.c(b0.class)).getClass();
        l lVarC = r4.f().c();
        EmojiInfo emojiInfo = gVar.f322489e;
        if (lVarC.X1(emojiInfo.field_md5) == null) {
            m2.j(gVar.C, "sendEmoji: db info is null", null);
            e0 e0Var = EmojiInfo.f183366z2;
            emojiInfo.field_catalog = 65;
            ((b0) n0.c(b0.class)).getClass();
            r4.f().c().R0(emojiInfo);
        }
        new bx4.a().o(emojiInfo.getMd5());
        s5 s5Var = (s5) n0.c(s5.class);
        ((b0) s5Var).Ma(gVar.f322488d, emojiInfo.getMd5(), emojiInfo);
        gVar.f322493i.z();
        di5.a aVar = gVar.f322504w;
        if (aVar != null) {
            aVar.invoke();
        }
        nu1.a.b(gVar.f322489e, 2, gVar.f322507z, gVar.A, gVar.f322492h);
    }
}
