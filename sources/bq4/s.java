package bq4;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.model.c3;
import com.tencent.mm.pluginsdk.model.d2;
import com.tencent.mm.pluginsdk.model.i0;
import com.tencent.mm.pluginsdk.ui.otherway.v;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import ph5.c0;

/* loaded from: classes6.dex */
public final class s extends b {

    /* renamed from: e, reason: collision with root package name */
    public final String f17449e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f17450f;

    /* renamed from: g, reason: collision with root package name */
    public final String f17451g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(d2 params, a aVar) {
        super(params, aVar);
        kotlin.jvm.internal.o.g(params, "params");
        this.f17449e = "MicroMsg.OpenWayControllerLocalApp";
        r7 r7Var = q7.f199827a;
        r6 r6VarI0 = vj0.b.i0("share_file_temp");
        this.f17451g = "";
        r6VarI0.l();
        r6VarI0.H();
        if (c0.i(3, 1, 2, 4).contains(Integer.valueOf(params.f178984g))) {
            String strO = w6.o(this.f17412d);
            if (strO == null || strO.length() == 0) {
                String str = params.f178980c;
                if (x8.K0(str)) {
                    int i16 = params.f178984g;
                    if (i16 == 1) {
                        str = "jpg";
                    } else if (i16 == 2) {
                        str = "mp4";
                    }
                }
                StringBuilder sb6 = new StringBuilder();
                String str2 = this.f17412d;
                z7 z7VarA = z7.a(str2 != null ? str2 : "");
                String str3 = z7VarA.f199965f;
                if (str3 != null) {
                    String strK = e8.k(str3, false, false);
                    if (!str3.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                String str4 = z7VarA.f199965f;
                int iLastIndexOf = str4.lastIndexOf("/");
                sb6.append(iLastIndexOf >= 0 ? str4.substring(iLastIndexOf + 1) : str4);
                sb6.append('.');
                sb6.append(str);
                String strO2 = new r6(r6VarI0, sb6.toString()).o();
                kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
                this.f17451g = strO2;
                return;
            }
        }
        this.f17450f = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    @Override // bq4.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b() {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bq4.s.b():void");
    }

    @Override // bq4.b
    public void c(Context context, com.tencent.mm.pluginsdk.ui.otherway.u info) {
        i0 i0Var;
        ResolveInfo resolveInfo;
        ActivityInfo activityInfo;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(info, "info");
        v vVar = info.f180578d;
        String str = (vVar == null || (resolveInfo = vVar.f180591d) == null || (activityInfo = resolveInfo.activityInfo) == null) ? null : activityInfo.packageName;
        if (str == null) {
            str = "";
        }
        r1 r1Var = new r1(context);
        v vVar2 = info.f180578d;
        r1Var.g(context.getString(R.string.g_7, vVar2 != null ? vVar2.f180592e : null));
        r1Var.a(true);
        r1Var.m(R.string.f45976i4);
        r1Var.l(new m(this, context, info, str));
        r1Var.i(new n(this, info));
        r1Var.o();
        c3 c3Var = this.f17409a.f178988k;
        if (c3Var == null || (i0Var = c3Var.f178972c) == null) {
            return;
        }
        ((y60.f) i0Var).b(info);
    }
}
