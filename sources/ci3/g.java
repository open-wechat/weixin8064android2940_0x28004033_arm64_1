package ci3;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.e1;
import tw4.g4;

/* loaded from: classes3.dex */
public class g implements gi3.c {

    /* renamed from: d, reason: collision with root package name */
    public String f23910d;

    public g(Context context) {
    }

    @Override // gi3.c
    public boolean F0(Context context, Bundle bundle, gi3.b bVar) {
        return false;
    }

    @Override // gi3.c
    public void h3(Context context, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel, Bundle bundle) {
        LayoutInflater.from(context);
        i1 i1Var = new i1(context, 1, false);
        g4 g4Var = new g4(context);
        new g4(context);
        b bVar = new b(this, context);
        f fVar = new f(this, context, captureDataManager$CaptureVideoNormalModel);
        g4Var.clear();
        g4 g4Var2 = new g4(context);
        bVar.onCreateMMMenu(g4Var2);
        if (g4Var2.z()) {
            m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
        } else {
            i1Var.f198461i = bVar;
            i1Var.f198469q = fVar;
            i1Var.f198453d = null;
            i1Var.E = null;
            i1Var.u();
        }
        e1.a(context, null);
    }

    @Override // gi3.c
    public void n3(boolean z16, RecordMediaReportInfo recordMediaReportInfo, Bundle bundle) {
    }
}
