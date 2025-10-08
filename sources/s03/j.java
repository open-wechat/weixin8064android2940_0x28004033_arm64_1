package s03;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class j implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean[] f351348d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.ui.e[] f351349e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f351350f;

    public j(boolean[] zArr, com.tencent.mm.plugin.lite.ui.e[] eVarArr, long j16) {
        this.f351348d = zArr;
        this.f351349e = eVarArr;
        this.f351350f = j16;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f351348d[0]) {
            this.f351349e[0] = null;
            m.f351351a.remove(Long.valueOf(this.f351350f));
        }
    }
}
