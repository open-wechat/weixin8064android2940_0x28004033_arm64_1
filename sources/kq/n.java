package kq;

import bv4.n0;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.List;
import wq4.af0;
import wq4.th6;
import wq4.zf0;

/* loaded from: classes10.dex */
public class n extends k {
    public n(EmojiInfo emojiInfo, boolean z16, List list, int i16, th6 th6Var, zf0 zf0Var, List list2, i iVar) {
        super(emojiInfo, z16, iVar);
        new q(emojiInfo, z16, list, i16, th6Var, zf0Var, list2, new l(this));
    }

    public static void d(n nVar, af0 af0Var) {
        nVar.getClass();
        if (af0Var == null) {
            return;
        }
        String str = af0Var.f394722p;
        EmojiInfo emojiInfo = nVar.f293521a;
        emojiInfo.field_activityid = str;
        emojiInfo.field_linkId = af0Var.f394727u;
        ((gz.g) ((qt1.s) n0.c(qt1.s.class))).da().c().F3(emojiInfo);
    }
}
