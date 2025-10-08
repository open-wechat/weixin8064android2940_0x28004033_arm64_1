package rs1;

import android.content.Context;
import com.tencent.mm.ipcinvoker.wx_extension.v;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import hx.w1;
import zc1.k0;

/* loaded from: classes6.dex */
public final class q implements v {

    /* renamed from: a */
    public final /* synthetic */ w1 f348957a;

    /* renamed from: b */
    public final /* synthetic */ Context f348958b;

    /* renamed from: c */
    public final /* synthetic */ String f348959c;

    /* renamed from: d */
    public final /* synthetic */ String f348960d;

    /* renamed from: e */
    public final /* synthetic */ int f348961e;

    public q(w1 w1Var, Context context, String str, String str2, int i16) {
        this.f348957a = w1Var;
        this.f348958b = context;
        this.f348959c = str;
        this.f348960d = str2;
        this.f348961e = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.downloader.game.dl.protobuf.GetCloudGameDownloadInfoResponse");
        js1.m mVar = (js1.m) fVar;
        w1 w1Var = this.f348957a;
        if (i16 != 0 || i17 != 0) {
            if (w1Var != null) {
                w1Var.a("cgiGetGameDownloadDetainConfig CGI return, errType = " + i16 + ", errCode = " + str);
                return;
            }
            return;
        }
        m2.j("GameDetainManager", "response .open_type  = " + mVar.f283862d, null);
        int i18 = mVar.f283862d;
        if (i18 == 1) {
            if (!x8.K0(mVar.f283863e) && mVar.f283864f != null) {
                k0.b(new o(this.f348958b, this.f348957a, mVar, this.f348959c, this.f348960d, this.f348961e));
                return;
            } else {
                if (w1Var != null) {
                    w1Var.a("gamelog response .open_type  = 1  h5_url is null");
                    return;
                }
                return;
            }
        }
        if (i18 != 2) {
            if (w1Var != null) {
                w1Var.a("open_type illegal open_type  = " + mVar.f283862d);
                return;
            }
            return;
        }
        if (mVar.f283864f != null) {
            k0.b(new p(this.f348958b, this.f348957a, mVar, this.f348959c, this.f348960d, this.f348961e));
        } else if (w1Var != null) {
            w1Var.a("gamelog response .open_type  = 2  app_info is null");
        }
    }
}
