package pa4;

import com.tencent.mm.sdk.platformtools.r4;
import wq4.c96;

/* loaded from: classes9.dex */
public final class b0 implements o0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c96 f326173a;

    public b0(c96 c96Var) {
        this.f326173a = c96Var;
    }

    @Override // o0.a
    public Object apply(Object obj) {
        Integer num = (Integer) obj;
        c0.f326179d = false;
        c96 c96Var = this.f326173a;
        if (num != null && num.intValue() == 0) {
            c0 c0Var = c0.f326176a;
            String cdnUrl = c96Var.f396253p;
            kotlin.jvm.internal.o.f(cdnUrl, "cdnUrl");
            c0.a(c0Var, c0Var.g(cdnUrl), new a0(c96Var));
            String cdnUrl2 = c96Var.f396253p;
            kotlin.jvm.internal.o.f(cdnUrl2, "cdnUrl");
            c0Var.i(cdnUrl2, 4);
            return null;
        }
        c0 c0Var2 = c0.f326176a;
        String cdnUrl3 = c96Var.f396253p;
        kotlin.jvm.internal.o.f(cdnUrl3, "cdnUrl");
        String cdnUrl4 = c96Var.f396253p;
        kotlin.jvm.internal.o.f(cdnUrl4, "cdnUrl");
        r4.H("MMKV_NAME_XUPDATE_MERGE_TRYTIME").putInt(cdnUrl3, r4.H("MMKV_NAME_XUPDATE_MERGE_TRYTIME").getInt(cdnUrl4, 0) + 1);
        String cdnUrl5 = c96Var.f396253p;
        kotlin.jvm.internal.o.f(cdnUrl5, "cdnUrl");
        if (r4.H("MMKV_NAME_XUPDATE_MERGE_TRYTIME").getInt(cdnUrl5, 0) < 2) {
            String cdnUrl6 = c96Var.f396253p;
            kotlin.jvm.internal.o.f(cdnUrl6, "cdnUrl");
            c0Var2.i(cdnUrl6, 0);
            return null;
        }
        e0 e0Var = e0.f326186d;
        String newApkMd5 = c96Var.f396247g;
        kotlin.jvm.internal.o.f(newApkMd5, "newApkMd5");
        e0Var.f(newApkMd5);
        String cdnUrl7 = c96Var.f396253p;
        kotlin.jvm.internal.o.f(cdnUrl7, "cdnUrl");
        c0Var2.i(cdnUrl7, 2);
        return null;
    }
}
