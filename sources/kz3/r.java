package kz3;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.q2;
import wq4.mv5;

/* loaded from: classes4.dex */
public final class r implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mv5 f294750d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f294751e;

    public r(mv5 mv5Var, v vVar) {
        this.f294750d = mv5Var;
        this.f294751e = vVar;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        SnsMethodCalculate.markStartTimeMs("onCreateContextMenu", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick$clickSelfComment$menuListener$1");
        mv5 mv5Var = this.f294750d;
        boolean zG = q2.g(mv5Var.f405217t, 64);
        v vVar = this.f294751e;
        if (!zG && !q2.g(mv5Var.f405217t, 16)) {
            contextMenu.add(0, 0, 0, vVar.b().getString(R.string.f46330sr));
        }
        contextMenu.add(1, 1, 0, vVar.b().getString(R.string.f46338t0));
        SnsMethodCalculate.markEndTimeMs("onCreateContextMenu", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick$clickSelfComment$menuListener$1");
    }
}
