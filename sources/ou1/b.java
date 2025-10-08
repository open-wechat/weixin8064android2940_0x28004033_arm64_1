package ou1;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.b0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import ht4.e0;
import nt0.w1;
import tw4.e1;
import uu4.l;

/* loaded from: classes10.dex */
public final class b implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f322481a;

    public b(g gVar) {
        this.f322481a = gVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        g gVar = this.f322481a;
        gVar.getClass();
        ((b0) n0.c(b0.class)).getClass();
        l lVarC = r4.f().c();
        EmojiInfo emojiInfo = gVar.f322489e;
        if (lVarC.X1(emojiInfo.field_md5) == null) {
            m2.j(gVar.C, "doAddAction: db info is null", null);
            e0 e0Var = EmojiInfo.f183366z2;
            emojiInfo.field_catalog = 65;
            ((b0) n0.c(b0.class)).getClass();
            r4.f().c().R0(emojiInfo);
        }
        int i16 = emojiInfo.field_catalog;
        e0 e0Var2 = EmojiInfo.f183366z2;
        o3 o3Var = gVar.f322493i;
        if (i16 == 17) {
            o3Var.z();
        } else {
            Context context = gVar.f322488d;
            if (i16 == 81) {
                o3Var.z();
                e1.S(context, context.getString(R.string.f45980i8));
            } else {
                ((b0) n0.c(b0.class)).ma().V(context, emojiInfo, gVar.B, w1.s());
                o3Var.z();
            }
        }
        gVar.b();
        di5.a aVar = gVar.f322505x;
        if (aVar != null) {
            aVar.invoke();
        }
        nu1.a.b(gVar.f322489e, 1, gVar.f322507z, gVar.A, gVar.f322492h);
    }
}
