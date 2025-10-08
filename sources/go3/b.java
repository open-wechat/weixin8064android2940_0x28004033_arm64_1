package go3;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class b implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.scanner.view.r f254833d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f254834e;

    public b(f fVar, com.tencent.mm.plugin.scanner.view.r rVar) {
        this.f254834e = fVar;
        this.f254833d = rVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.plugin.scanner.view.r rVar = this.f254833d;
        if (rVar != null) {
            rVar.a(null);
        }
        wn3.h hVar = this.f254834e.f254900s;
        if (hVar != null) {
            hVar.a(1, null);
        }
    }
}
