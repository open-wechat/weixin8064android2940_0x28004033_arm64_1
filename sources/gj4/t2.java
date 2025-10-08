package gj4;

import com.tencent.mm.vfs.b7;
import com.tencent.mm.vfs.r6;

/* loaded from: classes6.dex */
public class t2 implements b7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f247520a;

    public t2(String str) {
        this.f247520a = str;
    }

    @Override // com.tencent.mm.vfs.b7
    public boolean a(r6 r6Var, String str) {
        return !str.equals(this.f247520a);
    }
}
