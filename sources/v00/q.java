package v00;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import fg2.s0;
import java.util.ArrayList;
import ld2.g2;
import y00.i0;
import y00.l0;

@cv4.b
/* loaded from: classes9.dex */
public final class q extends bv4.w implements l0 {
    public xh0.w aa(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        int iR = yh0.c.R(false);
        yh0.c cVar = new yh0.c(context, (iR == 5 || iR == 6) ? 2 : 0, false);
        cVar.C(g2.c(g2.f297647a, "FinderLivePlayerFactoryService", true, null, null, 0, 0, 60, null));
        return cVar;
    }

    public i0 da(AppCompatActivity context) {
        String string;
        kotlin.jvm.internal.o.g(context, "context");
        d05.u uVar = d05.u.f207372a;
        ((s0) uVar.e(vf2.k.class).a(s0.class)).A3(context);
        ArrayList arrayList = new ArrayList();
        jz jzVar = (jz) uVar.c(context).a(jz.class);
        if (jzVar == null || (string = Integer.valueOf(jzVar.f126830m).toString()) == null) {
            string = "";
        }
        return new fg2.i0(context, null, arrayList, false, 0, true, false, true, null, null, 0, string, 0, false, null, 30464, null);
    }
}
