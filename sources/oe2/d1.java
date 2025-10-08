package oe2;

import android.graphics.Matrix;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.q04;

/* loaded from: classes2.dex */
public final class d1 extends l1 {

    /* renamed from: h */
    public final String f318914h;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ d1(q04 q04Var, f40 f40Var, String str, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 4) != 0) {
            str = nt0.w1.s();
            kotlin.jvm.internal.o.f(str, "getUsernameFromUserInfo(...)");
        }
        this(q04Var, f40Var, str);
    }

    @Override // oe2.l1, oe2.q3
    public String M() {
        q04 q04Var = this.f318991e;
        String string = q04Var.getString(25);
        if (string == null || string.length() == 0) {
            return super.M();
        }
        String string2 = q04Var.getString(25);
        kotlin.jvm.internal.o.d(string2);
        return string2;
    }

    @Override // oe2.l1, sj0.d
    public Matrix a(float f16, float f17) {
        return null;
    }

    @Override // oe2.l1, oe2.q3
    public String l() {
        q04 q04Var = this.f318991e;
        String string = q04Var.getString(26);
        if (string == null || string.length() == 0) {
            return super.l();
        }
        String string2 = q04Var.getString(26);
        kotlin.jvm.internal.o.d(string2);
        return string2;
    }

    @Override // oe2.l1, sj0.c
    public String m() {
        return this.f318914h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(q04 mediaObj, f40 type, String username) {
        super(mediaObj, type, username, null, 8, null);
        kotlin.jvm.internal.o.g(mediaObj, "mediaObj");
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(username, "username");
        StringBuilder sb6 = new StringBuilder("finder_image_");
        sb6.append(type.f119640d);
        sb6.append('_');
        String strM = M();
        boolean z16 = x8.f182599a;
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        sb6.append(com.tencent.mm.sdk.platformtools.z2.b(strM.getBytes()));
        this.f318914h = sb6.toString();
    }
}
