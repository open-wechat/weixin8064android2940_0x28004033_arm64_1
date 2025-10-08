package gz;

import bv4.n0;
import com.tencent.mm.storage.r4;

@cv4.b
/* loaded from: classes7.dex */
public class g extends bv4.w implements qt1.s {

    /* renamed from: d, reason: collision with root package name */
    public final uo4.b[] f257079d = {null};

    public uo4.a aa() {
        return ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).ma();
    }

    public r4 da() {
        ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        return r4.f();
    }

    public uo4.b fa() {
        uo4.b[] bVarArr = this.f257079d;
        if (bVarArr[0] == null) {
            synchronized (bVarArr) {
                uo4.b[] bVarArr2 = this.f257079d;
                if (bVarArr2[0] == null) {
                    bVarArr2[0] = new hs4.c();
                }
            }
        }
        return this.f257079d[0];
    }
}
