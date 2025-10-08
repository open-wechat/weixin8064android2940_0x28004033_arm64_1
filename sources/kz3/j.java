package kz3;

import android.content.Context;
import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.storage.d3;
import r53.i3;

/* loaded from: classes4.dex */
public final class j implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f294725d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f294726e;

    public j(o oVar, Context context) {
        this.f294725d = oVar;
        this.f294726e = context;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        SnsMethodCalculate.markStartTimeMs("onCreateContextMenu", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick$menuCreator$2$1");
        nz3.p pVarC = this.f294725d.c();
        String userName = pVarC != null ? pVarC.getUserName() : null;
        if (userName == null) {
            SnsMethodCalculate.markEndTimeMs("onCreateContextMenu", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick$menuCreator$2$1");
            return;
        }
        d3 d3VarF0 = ((u1) ((i3) rg0.j1.s(i3.class))).fa().f0(userName);
        SnsMethodCalculate.markStartTimeMs("popMenuPermissionWordingSwitch", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        boolean z16 = true;
        boolean z17 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MMSocialBlackListFlag", 1) == 1;
        SnsMethodCalculate.markEndTimeMs("popMenuPermissionWordingSwitch", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        Context context = this.f294726e;
        if (d3VarF0 != null && d3.d4(userName) && kotlin.jvm.internal.o.b("3552365301", d3VarF0.V0())) {
            contextMenu.add(0, 0, 0, z17 ? is4.a.r(context, R.string.bfm) : is4.a.r(context, R.string.bfo));
        } else {
            contextMenu.add(0, 0, 0, z17 ? is4.a.r(context, R.string.bfm) : is4.a.r(context, R.string.bfn));
        }
        contextMenu.add(1, 1, 0, context.getString(R.string.f49018jg4));
        int i16 = com.tencent.mm.sdk.platformtools.z.f182623h;
        if (!(i16 == 788529167 || i16 == 788529166) && !vs4.c.a()) {
            z16 = false;
        }
        if (z16) {
            contextMenu.add(2, 2, 0, context.getString(R.string.j_z));
        }
        SnsMethodCalculate.markEndTimeMs("onCreateContextMenu", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick$menuCreator$2$1");
    }
}
