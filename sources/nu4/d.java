package nu4;

import android.content.Context;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final c[] f314777a;

    public d(Context context) {
        j jVar = new j(context);
        this.f314777a = new c[]{jVar.f314785a, jVar.f314786b};
        new HashMap();
    }

    public c a(int i16, Class cls) {
        if (i16 >= 0) {
            c[] cVarArr = this.f314777a;
            if (i16 < cVarArr.length) {
                return cVarArr[i16];
            }
        }
        return null;
    }
}
