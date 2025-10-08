package com.tencent.mm.plugin.multitask;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import wq4.cg4;
import wq4.dg4;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/multitask/j2;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-multitask_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class j2 implements com.tencent.mm.ipcinvoker.j {
    public j2() {
        m2.j("MicroMsg.MultiTask.ReportTaskInfoTask", "create report task info", null);
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        if (bundle != null) {
            int i16 = bundle.getInt("reporttype");
            byte[] byteArray = bundle.getByteArray("reportdata");
            dg4 dg4Var = new dg4();
            if (byteArray != null) {
                try {
                    dg4Var.parseFrom(byteArray);
                } catch (Exception unused) {
                }
            }
            ((i1) bv4.n0.c(i1.class)).getClass();
            if (i16 != 2) {
                if (i16 != 3) {
                    return;
                }
                f93.d.f227531a.e(dg4Var);
            } else {
                f93.d dVar = f93.d.f227531a;
                dVar.f(dg4Var);
                dVar.g(dg4Var.getInteger(3), (cg4) dg4Var.getCustom(8));
            }
        }
    }
}
