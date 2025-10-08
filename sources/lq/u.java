package lq;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r4;
import java.io.IOException;
import wq4.nf0;

/* loaded from: classes4.dex */
public abstract class u {
    public static final void a(String groupId) {
        kotlin.jvm.internal.o.g(groupId, "groupId");
        nf0 nf0VarH = bq.t.g().h();
        if (nf0VarH.f405625d.contains(groupId)) {
            return;
        }
        nf0VarH.f405625d.add(groupId);
        bq.t tVarG = bq.t.g();
        tVarG.getClass();
        try {
            byte[] byteArray = tVarG.h().toByteArray();
            uu4.x xVarE = r4.f().e();
            xVarE.getClass();
            xVarE.replace(new uu4.w("cache_type_user_data", byteArray));
        } catch (IOException e16) {
            m2.n("MicroMsg.EmojiStorageCache", e16, "save user data error", new Object[0]);
        }
    }
}
