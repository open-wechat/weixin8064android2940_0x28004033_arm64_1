package y02;

import b93.v;
import com.tencent.mm.pluginsdk.ui.tools.g3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import s83.c;
import wq4.ao0;

/* loaded from: classes6.dex */
public class a extends v {

    /* renamed from: x */
    public String f428609x;

    /* renamed from: y */
    public final ao0 f428610y;

    public a(c cVar) {
        super(cVar);
        this.f428609x = "";
        this.f428610y = new ao0();
    }

    @Override // b93.b, b93.e
    public boolean c(int i16) {
        if (x8.K0(this.f428609x) || w6.k(this.f428609x)) {
            return !(this instanceof g3);
        }
        return false;
    }

    @Override // b93.b
    public boolean x() {
        return x8.K0(this.f428609x) || w6.k(this.f428609x);
    }
}
