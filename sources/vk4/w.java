package vk4;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c9;
import com.tencent.mm.sdk.platformtools.d9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.Arrays;
import tq4.lf;
import vn.w0;

/* loaded from: classes6.dex */
public final class w implements zc1.n0 {

    /* renamed from: f, reason: collision with root package name */
    public static final v f384093f = new v(null);

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f384094g = oh5.h.a(u.f384092d);

    /* renamed from: d, reason: collision with root package name */
    public final Context f384095d;

    /* renamed from: e, reason: collision with root package name */
    public String f384096e;

    public w(Context mContext) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        this.f384095d = mContext;
        this.f384096e = "";
    }

    @Override // zc1.n0
    public String identity() {
        return " MicroMessenger/";
    }

    @Override // zc1.n0
    public String version() {
        PackageInfo packageInfoA;
        if (!TextUtils.isEmpty(this.f384096e)) {
            return this.f384096e;
        }
        try {
            packageInfoA = zc1.b.a(this.f384095d, a3.f181961b);
        } catch (Exception unused) {
            packageInfoA = null;
        }
        if (packageInfoA != null) {
            this.f384096e += com.tencent.mm.sdk.platformtools.a0.a(null, lf.f366626g);
            this.f384096e += '.' + packageInfoA.versionCode;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.f384096e);
            sb6.append('(');
            String str = String.format("0x%08X", Arrays.copyOf(new Object[]{Integer.valueOf(lf.f366626g)}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            sb6.append(str);
            sb6.append("; MicroMessenger/Prefetcher 2.0)");
            this.f384096e = sb6.toString();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(this.f384096e);
            sb7.append(" WeChat/");
            sb7.append(w0.q() ? "arm64" : "arm32");
            this.f384096e = sb7.toString();
            String str2 = d9.f182035a;
            c9 c9Var = ga5.a.f236988a;
            this.f384096e += " Weixin";
            if (com.tencent.mm.sdk.platformtools.a0.c()) {
                this.f384096e += " GPVersion/1";
            }
        }
        String strConcat = this.f384096e;
        if (oj.A()) {
            boolean z16 = x8.f182599a;
            if (strConcat == null) {
                strConcat = "";
            }
            if (!strConcat.contains("Android Tablet")) {
                strConcat = strConcat.concat(" Android Tablet");
            }
        }
        kotlin.jvm.internal.o.f(strConcat, "appendTabletTag(...)");
        this.f384096e = strConcat;
        return strConcat;
    }
}
