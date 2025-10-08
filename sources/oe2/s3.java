package oe2;

import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.q04;

/* loaded from: classes2.dex */
public final class s3 extends l1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(q04 mediaObj, f40 type) {
        super(mediaObj, type, null, null, 12, null);
        kotlin.jvm.internal.o.g(mediaObj, "mediaObj");
        kotlin.jvm.internal.o.g(type, "type");
    }

    @Override // oe2.l1, sj0.c
    public String m() {
        String string;
        StringBuilder sb6 = new StringBuilder("finder_image_");
        sb6.append(this.f318992f.f119640d);
        sb6.append('_');
        q04 q04Var = this.f318991e;
        if (x8.K0(q04Var.getString(9))) {
            String string2 = q04Var.getString(0);
            if (string2 == null) {
                string2 = "";
            }
            char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
            string = com.tencent.mm.sdk.platformtools.z2.b(string2.getBytes());
        } else {
            string = q04Var.getString(9);
        }
        sb6.append(string);
        return sb6.toString();
    }
}
