package tv2;

import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes12.dex */
public class r0 implements com.tencent.mm.plugin.webview.model.m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f367272a;

    public r0(u0 u0Var) {
        this.f367272a = u0Var;
    }

    @Override // com.tencent.mm.plugin.webview.model.m0
    public void a(boolean z16, int i16, int i17, String str, String str2) {
        if (this.f367272a.f367284d.equals(str)) {
            x3.h(new q0(this, i17));
        }
    }
}
