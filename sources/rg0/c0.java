package rg0;

import com.tencent.mm.vfs.b7;
import com.tencent.mm.vfs.r6;

/* loaded from: classes8.dex */
public class c0 implements b7 {

    /* renamed from: a */
    public final /* synthetic */ String f345473a;

    public c0(d0 d0Var, String str) {
        this.f345473a = str;
    }

    @Override // com.tencent.mm.vfs.b7
    public boolean a(r6 r6Var, String str) {
        String str2 = this.f345473a;
        return str.startsWith(str2) && !str.equals(str2);
    }
}
