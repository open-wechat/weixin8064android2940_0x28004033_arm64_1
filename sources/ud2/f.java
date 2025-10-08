package ud2;

import android.graphics.Color;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final i f372226a = new i(null, 0, 0, null, 0, 0, null, 0, 0, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 524287, null);

    public final j a() {
        c1 c1Var = c1.f372194a;
        i iVar = this.f372226a;
        j jVar = new j(c1.b(c1Var, iVar.a() + iVar.f372272o + iVar.f372273p, 0, 2, null));
        jVar.f372290d = iVar;
        return jVar;
    }

    public final f b(int i16) {
        this.f372226a.f372272o = i16;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ud2.f c(int r12, ud2.e r13) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ud2.f.c(int, ud2.e):ud2.f");
    }

    public final f d(int i16) {
        this.f372226a.f372273p = i16;
        return this;
    }

    public final f e(String str) {
        i iVar = this.f372226a;
        if (!(str == null || str.length() == 0)) {
            try {
                iVar.f372270m = Color.parseColor(str);
            } catch (Exception e16) {
                iVar.f372270m = 0;
                m2.e("FinderLiveFansSpan", e16 + ",serverColor:" + str, null);
            }
        }
        return this;
    }
}
