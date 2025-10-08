package y14;

import com.tencent.mm.storage.w6;
import kotlin.jvm.internal.o;
import wq4.x16;

/* loaded from: classes4.dex */
public final class e implements sj0.c {

    /* renamed from: d, reason: collision with root package name */
    public final x16 f428743d;

    /* renamed from: e, reason: collision with root package name */
    public final String f428744e;

    /* renamed from: f, reason: collision with root package name */
    public final w6 f428745f;

    public e(x16 mediaObj, String str, w6 fromscene) {
        o.g(mediaObj, "mediaObj");
        o.g(fromscene, "fromscene");
        this.f428743d = mediaObj;
        this.f428744e = str;
        this.f428745f = fromscene;
    }

    @Override // sj0.c
    public String m() {
        x16 x16Var = this.f428743d;
        String str = x16Var.f413921h;
        boolean z16 = str == null || str.length() == 0;
        w6 w6Var = this.f428745f;
        if (z16) {
            return x16Var.f413917d + '_' + w6Var.f183870a;
        }
        return x16Var.f413921h + '_' + w6Var.f183870a;
    }
}
