package vz0;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelbase.v0;
import com.tencent.mm.plugin.account.ui.sh;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.widget.dialog.r3;
import rg0.j1;

/* loaded from: classes13.dex */
public final class j implements u0, v0 {

    /* renamed from: d, reason: collision with root package name */
    public final q3 f387246d = new q3(Looper.getMainLooper());

    /* renamed from: e, reason: collision with root package name */
    public final Context f387247e;

    /* renamed from: f, reason: collision with root package name */
    public r3 f387248f;

    /* renamed from: g, reason: collision with root package name */
    public n1 f387249g;

    /* renamed from: h, reason: collision with root package name */
    public final i f387250h;

    public j(Context context, i iVar) {
        this.f387247e = context;
        this.f387250h = iVar;
    }

    @Override // com.tencent.mm.modelbase.v0
    public void S(long j16, long j17, n1 n1Var) {
        this.f387246d.post(new h(this, j17 != 0 ? (int) ((j16 * 100) / j17) : 0));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var.getType() == 139) {
            j1.d().s(139, this);
        } else if (n1Var.getType() == 138) {
            j1.d().s(138, this);
        }
        i iVar = this.f387250h;
        if (i17 == 0 && i16 == 0) {
            ((sh) iVar).a(true);
        } else {
            m2.e("MicroMsg.DoInit", "do init failed, err=" + i16 + "," + i17, null);
            ((sh) iVar).a(false);
        }
        r3 r3Var = this.f387248f;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }
}
