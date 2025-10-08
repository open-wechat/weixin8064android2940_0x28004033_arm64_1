package d80;

import android.content.Context;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;

@cv4.b
/* loaded from: classes4.dex */
public final class r2 extends bv4.w implements e80.e1 {

    /* renamed from: d, reason: collision with root package name */
    public xh3.h f208905d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f208906e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final q2 f208907f = new q2();

    public void aa(RecordConfigProvider provider, boolean z16) {
        kotlin.jvm.internal.o.g(provider, "provider");
        kk3.c0.f290904a.c(provider);
        if (z16) {
            String str = provider.C;
            boolean z17 = true;
            if (!(str == null || str.length() == 0)) {
                String thumbPath = provider.C;
                kotlin.jvm.internal.o.f(thumbPath, "thumbPath");
                if (!wk5.i0.l(thumbPath, ResourcesUtils.JPG, false)) {
                    provider.C += ResourcesUtils.JPG;
                }
            }
            String str2 = provider.B;
            if (str2 != null && str2.length() != 0) {
                z17 = false;
            }
            if (z17) {
                return;
            }
            String outputVideoPath = provider.B;
            kotlin.jvm.internal.o.f(outputVideoPath, "outputVideoPath");
            if (wk5.i0.l(outputVideoPath, ".mp4", false)) {
                return;
            }
            provider.B += ".mp4";
        }
    }

    public final xh3.h da() {
        if (!rg0.j1.a()) {
            throw new IllegalStateException("getVideoEditorDataStorage() was called when account is not ready.");
        }
        if (this.f208905d == null) {
            xu4.a0 a0Var = rg0.j1.u().f345459f;
            kotlin.jvm.internal.o.f(a0Var, "getDataDB(...)");
            this.f208905d = new xh3.h(a0Var);
        }
        xh3.h hVar = this.f208905d;
        kotlin.jvm.internal.o.d(hVar);
        return hVar;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(context, "context");
        xu4.a0 a0Var = rg0.j1.u().f345459f;
        kotlin.jvm.internal.o.f(a0Var, "getDataDB(...)");
        this.f208905d = new xh3.h(a0Var);
        this.f208907f.alive();
        xh3.v.f423897a.b();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f208907f.dead();
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
    }
}
