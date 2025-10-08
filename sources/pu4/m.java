package pu4;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class m implements r {

    /* renamed from: d */
    public final /* synthetic */ n f330816d;

    public m(n nVar) {
        this.f330816d = nVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        n nVar = this.f330816d;
        m2.j(nVar.f330817h, "result: ", null);
        nVar.e(((Bundle) obj).getBoolean("task_result"));
    }
}
