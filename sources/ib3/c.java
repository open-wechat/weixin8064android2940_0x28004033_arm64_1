package ib3;

import android.graphics.Bitmap;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class c extends t0.g {

    /* renamed from: a */
    public final /* synthetic */ i f269192a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i iVar) {
        super(100);
        this.f269192a = iVar;
    }

    @Override // t0.g
    public void entryRemoved(boolean z16, Object obj, Object obj2, Object obj3) {
        b key = (b) obj;
        Object oldValue = (Bitmap) obj2;
        o.g(key, "key");
        o.g(oldValue, "oldValue");
        super.entryRemoved(z16, key, oldValue, (Bitmap) obj3);
        if (z16) {
            a aVarA = this.f269192a.a(key.f269190a);
            aVarA.f269187d.remove(Long.valueOf(key.f269191b));
        }
    }
}
