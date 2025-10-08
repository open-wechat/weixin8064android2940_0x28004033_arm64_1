package r74;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import gf5.fz;
import gf5.za0;
import wq4.eg4;

/* loaded from: classes9.dex */
public final class l extends b93.v {
    public static void c0(l lVar, fz listenItem, boolean z16, boolean z17, Rect rect, Bitmap bitmap, boolean z18, int i16, Object obj) {
        eg4 eg4VarE0;
        s83.c cVar;
        if ((i16 & 32) != 0) {
            z18 = false;
        }
        lVar.getClass();
        kotlin.jvm.internal.o.g(listenItem, "listenItem");
        lVar.y(z17 ? 23 : 24, listenItem.getListenId());
        if (rect != null && bitmap != null && (cVar = lVar.f13431d) != null) {
            ((s83.i) cVar).s(rect, bitmap);
        }
        MultiTaskInfo multiTaskInfo = lVar.f13397a;
        if (multiTaskInfo != null) {
            za0 za0Var = new za0();
            za0Var.f246616d = listenItem;
            za0Var.f246617e[1] = true;
            multiTaskInfo.field_data = za0Var.toByteArray();
        }
        MultiTaskInfo multiTaskInfo2 = lVar.f13397a;
        if (multiTaskInfo2 != null && (eg4VarE0 = multiTaskInfo2.E0()) != null) {
            eg4VarE0.set(1, listenItem.getTitle());
            eg4VarE0.set(0, listenItem.c());
            eg4VarE0.set(5, listenItem.d().b());
            eg4VarE0.set(2, listenItem.f());
        }
        lVar.V(!z16, z18 ? 8 : 9, b93.c.f13401e);
    }
}
