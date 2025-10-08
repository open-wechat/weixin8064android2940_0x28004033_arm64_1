package wi2;

import android.content.Intent;
import b32.a1;
import bv4.n0;
import com.tencent.mm.ui.chatting.viewitems.lc$$a;
import oh5.f0;
import pp2.f5;
import pp2.x9;
import wq4.a94;
import wq4.d94;
import wq4.v84;

/* loaded from: classes2.dex */
public final class n implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ bj2.k f392214a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f392215b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f392216c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x9 f392217d;

    public n(bj2.k kVar, int i16, long j16, x9 x9Var) {
        this.f392214a = kVar;
        this.f392215b = i16;
        this.f392216c = j16;
        this.f392217d = x9Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String string;
        d94 d94Var;
        d94 d94Var2;
        d94 d94Var3;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        f0 f0Var = f0.f319900a;
        if (i16 == 0 && fVar.f66521b == 0) {
            v84 v84Var = (v84) ((a94) fVar.f66523d).getCustom(1);
            long j16 = 0;
            if (((v84Var == null || (d94Var3 = (d94) v84Var.getCustom(18)) == null) ? 0L : d94Var3.getLong(0)) != 0) {
                v84 v84Var2 = (v84) ((a94) fVar.f66523d).getCustom(1);
                if (v84Var2 != null && (d94Var2 = (d94) v84Var2.getCustom(18)) != null) {
                    j16 = d94Var2.getLong(0);
                }
                v84 v84Var3 = (v84) ((a94) fVar.f66523d).getCustom(1);
                if (v84Var3 == null || (d94Var = (d94) v84Var3.getCustom(18)) == null || (string = d94Var.getString(1)) == null) {
                    string = "";
                }
                this.f392214a.G3(j16, this.f392215b, this.f392216c, true, 6);
                x9 x9Var = this.f392217d;
                if (x9Var == null) {
                    return null;
                }
                lc$$a lc__a = (lc$$a) x9Var;
                Intent intent = lc__a.f191712a;
                intent.putExtra("KEY_OBJECT_ID", j16);
                intent.putExtra("KEY_OBJECT_NONCE_ID", string);
                intent.putExtra("FROM_SCENE_KEY", 6);
                ((f5) n0.c(f5.class)).getClass();
                a1.f11528a.y(lc__a.f191713b.g(), intent);
                return f0Var;
            }
        }
        this.f392214a.G3(0L, this.f392215b, this.f392216c, true, 6);
        return f0Var;
    }
}
