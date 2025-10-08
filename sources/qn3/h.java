package qn3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes14.dex */
public final class h implements an3.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f338230a;

    public h(l lVar) {
        this.f338230a = lVar;
    }

    @Override // an3.v
    public void a(DialogInterface dialogInterface, int i16) {
        l lVar = this.f338230a;
        ym3.e eVar = lVar.f338243i;
        if (eVar != null) {
            eVar.b(dialogInterface);
        }
        m mVar = lVar.f338244j;
        if (mVar != null) {
            n nVar = (n) mVar;
            if (!nVar.f338255b) {
                int i17 = i16 != 2 ? i16 != 4 ? i16 != 5 ? -1 : 4 : 3 : 5;
                if (i17 != -1) {
                    g0.INSTANCE.c(21699, String.valueOf(nVar.f338254a), Integer.valueOf(i17), Integer.valueOf(nVar.f338256c));
                }
            }
        }
        lVar.g();
    }

    @Override // an3.v
    public void onCancel(DialogInterface dialogInterface) {
        l lVar = this.f338230a;
        ym3.e eVar = lVar.f338243i;
        if (eVar != null) {
            eVar.a(dialogInterface);
        }
        m mVar = lVar.f338244j;
        lVar.g();
    }

    @Override // an3.v
    public void onShow(DialogInterface dialogInterface) {
        l lVar = this.f338230a;
        ym3.e eVar = lVar.f338243i;
        if (eVar != null) {
            eVar.d(dialogInterface);
        }
        m mVar = lVar.f338244j;
        if (mVar != null) {
            n nVar = (n) mVar;
            g0.INSTANCE.c(21699, String.valueOf(nVar.f338254a), 2, Integer.valueOf(nVar.f338256c));
        }
    }
}
