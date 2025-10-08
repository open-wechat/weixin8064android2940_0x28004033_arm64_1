package nh1;

import com.tencent.mm.plugin.backup.roambackup.q0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.v1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.g0;
import y45.u1;

/* loaded from: classes7.dex */
public final class f implements u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f311462a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v1 f311463b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f0 f311464c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f311465d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f311466e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f311467f;

    public f(boolean z16, v1 v1Var, f0 f0Var, g0 g0Var, long j16, di5.a aVar) {
        this.f311462a = z16;
        this.f311463b = v1Var;
        this.f311464c = f0Var;
        this.f311465d = g0Var;
        this.f311466e = j16;
        this.f311467f = aVar;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        if (z16 && this.f311462a) {
            v1 v1Var = this.f311463b;
            v1Var.h(new e(v1Var, this.f311464c, this.f311465d, this.f311466e, this.f311467f));
            return;
        }
        f0 f0Var = this.f311464c;
        f0Var.f292775d = z16 ? f0Var.f292775d | 1 : f0Var.f292775d & (-2);
        g0 g0Var = this.f311465d;
        if (g0Var.f292780d > 0) {
            m2.j("BackupUIUtils", "[222] clear pause time. restartTime=" + g0Var.f292780d, null);
            xg1.a aVar = xg1.a.f423373a;
            long j16 = this.f311466e;
            aVar.b(j16, 0L);
            q0.f87256a.q(j16);
            g0Var.f292780d = 0L;
        }
        this.f311467f.invoke();
    }
}
