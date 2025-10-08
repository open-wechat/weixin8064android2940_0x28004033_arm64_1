package com.tencent.mm.plugin.webview.luggage;

import android.os.Bundle;
import com.tencent.mm.pluginsdk.ui.tools.b9;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public class f3 implements b9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w3 f172178a;

    public f3(w3 w3Var) {
        this.f172178a = w3Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.b9
    public void a(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("image_path", str);
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, p3.class, new e3(this));
    }
}
