package pk0;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class l0 {

    /* renamed from: a */
    public final HashMap f327920a = new HashMap();

    public final k0 a(int i16) {
        return (k0) this.f327920a.get(Integer.valueOf(i16));
    }

    public final k0 b(int i16, String str, View view, c43.g gVar) {
        m2.o("MagicSclCanvasMgr", "notifyCanvasInfo canvasId:" + i16 + ",frameSetId:" + str, new Object[0]);
        HashMap map = this.f327920a;
        k0 k0Var = (k0) map.get(Integer.valueOf(i16));
        if (k0Var == null) {
            k0Var = new k0(i16, null, 0, 0, 0, 0, null, null, false, false, false, false, false, false, false, 32766, null);
            map.put(Integer.valueOf(i16), k0Var);
        }
        if (str != null) {
            k0Var.f327905b = str;
        }
        if (view != null) {
            k0Var.f327910g = view;
        }
        if (gVar != null) {
            k0Var.f327911h = gVar;
        }
        return k0Var;
    }
}
