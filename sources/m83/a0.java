package m83;

import android.text.TextUtils;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.sdk.platformtools.e4;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class a0 implements com.tencent.mm.plugin.multitalk.model.b0 {

    /* renamed from: d, reason: collision with root package name */
    public final b0 f303364d;

    /* renamed from: e, reason: collision with root package name */
    public final b f303365e;

    /* renamed from: f, reason: collision with root package name */
    public final h1 f303366f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f303367g;

    /* renamed from: h, reason: collision with root package name */
    public ArrayList f303368h;

    public a0(b0 contentView, b statusManager) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        kotlin.jvm.internal.o.g(statusManager, "statusManager");
        this.f303364d = contentView;
        this.f303365e = statusManager;
        e3.sa().q().e(this);
        h1 h1Var = new h1(statusManager);
        this.f303366f = h1Var;
        e4 e4Var = h1Var.f303439b;
        if (e4Var != null) {
            e4Var.d();
        }
        e4 e4Var2 = h1Var.f303439b;
        if (e4Var2 != null) {
            e4Var2.quitSafely();
        }
        e4 e4Var3 = h1Var.f303439b;
        if (e4Var3 != null) {
            e4Var3.removeCallbacksAndMessages(null);
        }
        e4 e4Var4 = new e4(new g1(h1Var), true);
        h1Var.f303439b = e4Var4;
        e4Var4.c(20L, 20L);
        this.f303367g = r83.j.h();
        this.f303368h = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m83.a0.b():void");
    }

    @Override // com.tencent.mm.plugin.multitalk.model.b0
    public com.tencent.mm.plugin.multitalk.model.a0 c(String wxUserName) {
        kotlin.jvm.internal.o.g(wxUserName, "wxUserName");
        b0 b0Var = this.f303364d;
        if (TextUtils.isEmpty(b0Var.getF141535m()) || kotlin.jvm.internal.o.b(b0Var.getF141535m(), wxUserName)) {
            return b0Var;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.multitalk.model.b0
    public void d() {
    }

    @Override // com.tencent.mm.plugin.multitalk.model.b0
    public com.tencent.mm.plugin.multitalk.model.a0 e(int i16) {
        return null;
    }
}
