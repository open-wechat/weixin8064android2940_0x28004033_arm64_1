package gm2;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import di5.q;

/* loaded from: classes.dex */
public final class e implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f254564d;

    public e(q qVar) {
        this.f254564d = qVar;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            this.f254564d.invoke(Integer.valueOf(i16), Integer.valueOf(i17), str);
            return 0;
        }
        m2.e("MicroMsg.TingFinderMentionRouter", "onTingFinderMentionReply error!, errType = " + i16 + ", errCode = " + i17, null);
        return 0;
    }
}
