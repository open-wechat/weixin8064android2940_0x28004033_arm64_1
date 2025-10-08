package mw;

import android.content.Context;
import android.content.Intent;
import bs.v;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ao0;
import wq4.r30;
import x34.e0;
import x34.s;

/* loaded from: classes6.dex */
public class l implements y34.j {
    @Override // y34.j
    public void I5(Context context, MultiTaskInfo multiTaskInfo) {
        boolean z16 = ly4.b.A;
        if (multiTaskInfo.field_data == null) {
            return;
        }
        Context context2 = a3.f181960a;
        ao0 ao0Var = new ao0();
        try {
            ao0Var.parseFrom(multiTaskInfo.field_data);
        } catch (Throwable unused) {
            m2.e("MicroMsg.FilesFloatBall.FilesPageMultiTaskHelper", "FileMultiTaskData parse error", null);
        }
        String string = ao0Var.getString(1);
        if (!w6.k(string)) {
            r1 r1Var = new r1(context2);
            r1Var.t("");
            r1Var.g(context2.getString(R.string.cfe));
            r1Var.a(true);
            r1Var.l(null);
            r1Var.o();
            ((e0) ((s) n0.c(s.class))).ya(multiTaskInfo.field_id, true, 0);
            return;
        }
        r30 r30Var = new r30();
        r30Var.set(2, Boolean.TRUE);
        if (!ao0Var.getBoolean(0)) {
            String string2 = ao0Var.getString(2);
            String string3 = ao0Var.getString(3);
            boolean z17 = ao0Var.getBoolean(6);
            String string4 = ao0Var.getString(4);
            if (!x8.K0(string4)) {
                ((h4) n0.c(h4.class)).M6(context2, string, string2, string3, z17, string4);
                return;
            }
            v vVar = (v) n0.c(v.class);
            String string5 = multiTaskInfo.E0().getString(1);
            ((as.a) vVar).getClass();
            com.tencent.mm.pluginsdk.ui.tools.f.l(0L, "", false, string, string2, string5, 12, r30Var, true);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(context2, "com.tencent.mm.ui.chatting.AppAttachNewDownloadUI");
        s93.d.a(intent, ao0Var);
        try {
            intent.putExtra("key_multi_task_common_info", r30Var.toByteArray());
        } catch (Exception e16) {
            m2.n("MicroMsg.FilesFloatBall.FilesPageMultiTaskHelper", e16, "onTaskBarItemClicked", new Object[0]);
        }
        intent.getExtras().putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 12);
        intent.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/ui/chatting/multitask/FilesPageMultiTaskHelper", "onTaskBarItemClicked", "(Lcom/tencent/mm/plugin/multitask/model/MultiTaskInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context2, "com/tencent/mm/ui/chatting/multitask/FilesPageMultiTaskHelper", "onTaskBarItemClicked", "(Lcom/tencent/mm/plugin/multitask/model/MultiTaskInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // y34.j
    public void b0(MultiTaskInfo multiTaskInfo) {
    }

    @Override // y34.j
    public void h0(MultiTaskInfo multiTaskInfo) {
    }
}
