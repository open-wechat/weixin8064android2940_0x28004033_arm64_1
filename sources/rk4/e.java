package rk4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.e0;
import com.tencent.mm.udr.r0;
import kotlin.jvm.internal.o;
import wv4.i;

/* loaded from: classes6.dex */
public final class e implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f346798a;

    public e(g gVar) {
        this.f346798a = gVar;
    }

    @Override // wv4.i
    public void a(int i16, int i17, String projectId, String str, int i18) {
        o.g(projectId, "projectId");
        m2.e("WebViewThirdPartyDisclaimHelper", "%s udr check fail. resource name: %s, version: %d, errNo: %d, errCode: %d", projectId, str, Integer.valueOf(i18), Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // wv4.i
    public void c(String projectId, String name, int i16) {
        o.g(projectId, "projectId");
        o.g(name, "name");
        this.f346798a.b(((r0) ((e0) n0.c(e0.class))).ma("ilinkres_aea21419", "WebViewHostShowRuleJson"));
    }
}
