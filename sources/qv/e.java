package qv;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Rect;
import b93.v;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.j0;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import di5.l;
import gf5.fz;
import gf5.za0;
import kotlin.jvm.internal.o;
import s83.i;
import wq4.eg4;

/* loaded from: classes9.dex */
public final class e extends v {

    /* renamed from: x, reason: collision with root package name */
    public static final a f340428x = new a(null);

    public final void c0(fz listenItem, boolean z16, Rect rect, Bitmap bitmap, l lVar) {
        eg4 eg4VarE0;
        s83.c cVar;
        o.g(listenItem, "listenItem");
        y(24, listenItem.getListenId());
        if (rect != null && bitmap != null && (cVar = this.f13431d) != null) {
            ((i) cVar).s(rect, bitmap);
        }
        MultiTaskInfo multiTaskInfo = this.f13397a;
        if (multiTaskInfo != null) {
            za0 za0Var = new za0();
            za0Var.f246616d = listenItem;
            za0Var.f246617e[1] = true;
            multiTaskInfo.field_data = za0Var.toByteArray();
        }
        MultiTaskInfo multiTaskInfo2 = this.f13397a;
        if (multiTaskInfo2 != null && (eg4VarE0 = multiTaskInfo2.E0()) != null) {
            eg4VarE0.set(1, listenItem.getTitle());
            eg4VarE0.set(0, listenItem.c());
            eg4VarE0.set(5, listenItem.d().b());
            eg4VarE0.set(2, listenItem.f());
        }
        this.f13437j = new d(lVar);
        V(!z16, 9, b93.c.f13401e);
    }

    public final void d0(String listenItemId, Activity activity) {
        o.g(listenItemId, "listenItemId");
        if (((p1) ((l0) n0.c(l0.class))).da()) {
            try {
                MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
                multiTaskInfo.field_id = listenItemId;
                multiTaskInfo.field_type = 24;
                if (((p1) ((l0) n0.c(l0.class))).sa(multiTaskInfo)) {
                    m mVarC = n0.c(j0.class);
                    o.f(mVarC, "getService(...)");
                    j0.Bd((j0) mVarC, listenItemId, 24, false, 4, null);
                    if (activity != null) {
                        int i16 = c4.f198366n;
                        b4 b4Var = new b4(activity);
                        b4Var.d(R.string.n4w);
                        b4Var.c();
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.BizMultiTaskHelper", "removeStar Exception=" + e16, null);
            }
        }
    }
}
