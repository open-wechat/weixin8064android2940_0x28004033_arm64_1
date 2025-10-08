package com.tencent.mm.plugin.sns.ui;

import android.content.DialogInterface;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class sj implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tj f160585d;

    public sj(tj tjVar) {
        this.f160585d = tjVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$3$1");
        tj tjVar = this.f160585d;
        tjVar.f160653d.f157494e.setVisibility(8);
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        SnsMsgUI snsMsgUI = tjVar.f160653d;
        View view = snsMsgUI.f157501o;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsMsgUI$3$1", "onClick", "(Landroid/content/DialogInterface;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsMsgUI$3$1", "onClick", "(Landroid/content/DialogInterface;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markStartTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        snsMsgUI.Z = true;
        SnsMethodCalculate.markEndTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        com.tencent.mm.plugin.sns.storage.r1 r1VarQb = com.tencent.mm.plugin.sns.model.l4.Qb();
        r1VarQb.getClass();
        SnsMethodCalculate.markStartTimeMs("delAll", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        r1VarQb.f156381d.i("SnsComment", "delete from SnsComment");
        SnsMethodCalculate.markEndTimeMs("delAll", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        snsMsgUI.enableOptionMenu(snsMsgUI.e7());
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$3$1");
    }
}
