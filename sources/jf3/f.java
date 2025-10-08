package jf3;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.r4;
import ug0.g;
import ug0.o;

/* loaded from: classes4.dex */
public final class f extends g {

    /* renamed from: f, reason: collision with root package name */
    public r4 f279651f;

    /* renamed from: g, reason: collision with root package name */
    public final String f279652g;

    /* renamed from: h, reason: collision with root package name */
    public final String f279653h;

    /* renamed from: i, reason: collision with root package name */
    public final String f279654i;

    /* renamed from: m, reason: collision with root package name */
    public final String f279655m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(o plugin) {
        super(plugin);
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f279652g = "TIME";
        this.f279653h = "Buffer_";
        this.f279654i = "Quota_";
        this.f279655m = "QuotaCost_";
    }

    @Override // ug0.g
    public void D3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f279651f = r4.H("PreDownloadCheckMMKV");
    }

    public final long I3(int i16) {
        r4 r4Var = this.f279651f;
        if (r4Var == null) {
            return 0L;
        }
        return r4Var.p(this.f279654i + i16, 0L);
    }
}
