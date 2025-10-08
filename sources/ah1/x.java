package ah1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.Result;

/* loaded from: classes7.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f3521d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f3522e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f3523f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ih1.d f3524g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(r3 r3Var, kotlin.jvm.internal.c0 c0Var, di5.l lVar, ih1.d dVar) {
        super(0);
        this.f3521d = r3Var;
        this.f3522e = c0Var;
        this.f3523f = lVar;
        this.f3524g = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f3521d.dismiss();
        StringBuilder sb6 = new StringBuilder("save new device returned, isOk=");
        kotlin.jvm.internal.c0 c0Var = this.f3522e;
        sb6.append(c0Var.f292771d);
        sb6.append('.');
        m2.j("MicroMsg.RoamBackup.FlutterBackupPlugin", sb6.toString(), null);
        boolean z16 = c0Var.f292771d;
        di5.l lVar = this.f3523f;
        if (z16) {
            Result.Companion companion = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(this.f3524g.f270021a)));
        } else {
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl("error_permission_denied")));
        }
        return oh5.f0.f319900a;
    }
}
