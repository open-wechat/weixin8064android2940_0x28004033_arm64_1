package j15;

import android.content.Intent;
import com.tencent.mm.ui.rc;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: a */
    public final d f276078a = new d();

    public final c a(String activityClsName) {
        kotlin.jvm.internal.o.g(activityClsName, "activityClsName");
        this.f276078a.f276082d.w(activityClsName);
        return this;
    }

    public final c b(Class cls) {
        kotlin.jvm.internal.o.g(cls, "cls");
        l15.a aVar = this.f276078a.f276082d;
        aVar.getClass();
        aVar.f295156e = cls;
        return this;
    }

    public final c c(boolean z16) {
        this.f276078a.f276082d.x(z16);
        return this;
    }

    public final c d(Intent intent) {
        this.f276078a.f276082d.f295155d = intent != null ? intent.getExtras() : null;
        return this;
    }

    public final c e(boolean z16) {
        this.f276078a.f276082d.A(z16);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f() {
        /*
            Method dump skipped, instructions count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j15.c.f():void");
    }

    public final void g(int i16) {
        this.f276078a.f276082d.B(i16);
        f();
    }

    public final void h(rc rcVar) {
        this.f276078a.f276080b = rcVar;
        f();
    }
}
