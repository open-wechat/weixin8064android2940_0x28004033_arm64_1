package nj4;

import android.app.Activity;
import android.webkit.PermissionRequest;
import com.tencent.mm.plugin.webview.luggage.d0;
import com.tencent.mm.plugin.webview.modeltools.o0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class m extends d0 {

    /* renamed from: b, reason: collision with root package name */
    public final o0 f311898b = new o0();

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f311899c;

    public m(n nVar) {
        this.f311899c = nVar;
    }

    @Override // com.tencent.xweb.s0
    public void l(PermissionRequest permissionRequest) {
        m2.j("LuggageMMWebChromeClientProxy", "onPermissionRequest", null);
        n nVar = this.f311899c;
        Activity activityA = mt4.a.a(nVar.getContext());
        if (activityA == null) {
            m2.e("MicroMsg.LuggageMMWebViewCoreImpl", "onPermissionRequest NULL activity", null);
        } else {
            this.f311898b.h(permissionRequest, activityA, nVar.getUrl());
        }
    }
}
