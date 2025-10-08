package xk1;

import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gj4.y2;
import java.util.HashMap;
import java.util.HashSet;
import wq4.sz2;
import yy0.j1;

/* loaded from: classes6.dex */
public final class c0 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f424360a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f424361b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y2 f424362c;

    public c0(d0 d0Var, String str, y2 y2Var) {
        this.f424360a = d0Var;
        this.f424361b = str;
        this.f424362c = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        d0 d0Var = this.f424360a;
        HashSet hashSet = d0Var.f424366b2;
        String str2 = this.f424361b;
        hashSet.remove(str2);
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        if (fVar instanceof sz2) {
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.GetA8KeyResp");
            sz2 sz2Var = (sz2) fVar;
            boolean zK0 = x8.K0(sz2Var.f410298d);
            y2 y2Var = this.f424362c;
            if (zK0) {
                m2.e(d0Var.B1(), "updatePageAuth fail fullurl is null", null);
                tj4.a.a(82);
                gj4.m mVarG0 = d0Var.g0();
                if (mVarG0 != null) {
                    mVarG0.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
                    return;
                }
                return;
            }
            if (i16 != 0 || i17 != 0) {
                tj4.a.a(82);
                gj4.m mVarG02 = d0Var.g0();
                if (mVarG02 != null) {
                    mVarG02.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
                    return;
                }
                return;
            }
            try {
                d0Var.Q.g(sz2Var.f410298d, new JsapiPermissionWrapper(j1.d(sz2Var.f410313v)), new GeneralControlWrapper(sz2Var.f410304m));
                String FullURL = sz2Var.f410298d;
                kotlin.jvm.internal.o.f(FullURL, "FullURL");
                d0Var.K1(str2, FullURL, com.tencent.mm.plugin.webview.permission.d.g(sz2Var.f410315x));
                tj4.a.c(109);
                HashMap map = new HashMap();
                String FullURL2 = sz2Var.f410298d;
                kotlin.jvm.internal.o.f(FullURL2, "FullURL");
                map.put("fullUrl", FullURL2);
                m2.j(d0Var.B1(), "updatePageAuth values:%s", map);
                tj4.a.a(81);
                gj4.m mVarG03 = d0Var.g0();
                if (mVarG03 != null) {
                    mVarG03.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
                }
            } catch (Exception unused) {
                tj4.a.a(82);
                gj4.m mVarG04 = d0Var.g0();
                if (mVarG04 != null) {
                    mVarG04.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
                }
            }
        }
    }
}
