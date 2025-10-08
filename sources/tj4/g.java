package tj4;

import android.os.Bundle;
import com.tencent.mm.plugin.webview.stub.z0;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.y0;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y2 f365072d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0 f365073e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f365074f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(y2 y2Var, z0 z0Var, y0 y0Var) {
        super(0);
        this.f365072d = y2Var;
        this.f365073e = z0Var;
        this.f365074f = y0Var;
    }

    @Override // di5.a
    public Object invoke() {
        y0 y0Var = this.f365074f;
        y2 y2Var = this.f365072d;
        try {
            Bundle bundleB = y2.b(y2Var.f247333a);
            z0 z0Var = this.f365073e;
            if (z0Var != null) {
                z0Var.Ta();
            }
            if (z0Var != null) {
                z0Var.b(bundleB);
            }
            y0Var.j5(y2Var, y2Var.f247564i + ":ok", null);
        } catch (Exception e16) {
            m2.e("MicroMsg.WebViewNativePageUtil", "closeWindow ex " + e16.getMessage(), null);
            y0Var.j5(y2Var, y2Var.f247564i + ":fail", null);
        }
        return f0.f319900a;
    }
}
