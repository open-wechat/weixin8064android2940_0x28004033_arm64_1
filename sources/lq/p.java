package lq;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes10.dex */
public final class p implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f299219a;

    public p(r rVar) {
        this.f299219a = rVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        r rVar = this.f299219a;
        m2.j(rVar.f299224d, "checkExchange: cgi result: " + i16 + ", " + i17, null);
        boolean z16 = true;
        if (i16 == 0 && i17 == 0) {
            String field_groupId = rVar.f299222b.field_groupId;
            kotlin.jvm.internal.o.f(field_groupId, "field_groupId");
            u.a(field_groupId);
            rVar.f299223c.a(true);
        } else {
            String str = fVar.f66522c;
            e eVar = (e) rVar;
            d dVar = new d(eVar);
            eVar.f299223c.a(false);
            Context context = eVar.f299221a;
            if (i17 == 4) {
                String string = context.getString(R.string.bxz);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                eVar.a(string, dVar);
            } else if (i17 == 8) {
                String string2 = context.getString(R.string.bum);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                eVar.a(string2, dVar);
            } else if (i17 != 9) {
                if (str != null && str.length() != 0) {
                    z16 = false;
                }
                if (z16) {
                    String string3 = context.getString(R.string.buj);
                    kotlin.jvm.internal.o.f(string3, "getString(...)");
                    eVar.a(string3, dVar);
                } else {
                    eVar.a(str, dVar);
                }
            } else {
                String string4 = context.getString(R.string.bul);
                kotlin.jvm.internal.o.f(string4, "getString(...)");
                eVar.a(string4, dVar);
            }
        }
        return f0.f319900a;
    }
}
