package com.tencent.mm.plugin.multitask;

import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import gl.d4;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.dg4;
import wq4.eg4;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/multitask/a;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-multitask_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class a implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d, reason: collision with root package name */
    public final String f141599d = "MicroMsg.MultiTask.AddTaskInfoTask";

    public a() {
        m2.j("MicroMsg.MultiTask.AddTaskInfoTask", "create add task info", null);
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) throws JSONException {
        Bundle bundle = (Bundle) obj;
        if (bundle != null) {
            String string = bundle.getString(d4.COL_ID);
            int i16 = bundle.getInt("type");
            boolean z16 = bundle.getBoolean("starOpt");
            boolean z17 = bundle.getBoolean("isSync");
            byte[] byteArray = bundle.getByteArray("showData");
            if (string == null || byteArray == null) {
                return;
            }
            eg4 eg4Var = new eg4();
            try {
                eg4Var.parseFrom(byteArray);
            } catch (Exception unused) {
            }
            String strB = u0.f141695a.b(string);
            String string2 = bundle.getString(ConstantsKinda.INTENT_LITEAPP_PATH);
            if (string2 == null) {
                string2 = "";
            }
            if (x8.K0(string2) || !w6.k(string2)) {
                eg4Var.set(7, Boolean.valueOf(!w6.k(strB)));
            } else {
                if (w6.k(strB)) {
                    w6.h(strB);
                }
                w6.x(string2, strB);
                vu0.a.b().p(s0.f141690a.a(strB, u0.f141696b));
                m2.j(this.f141599d, "move tempPath:" + string2 + " to path:" + strB, null);
            }
            byte[] byteArray2 = bundle.getByteArray("reportdata");
            dg4 dg4Var = new dg4();
            if (byteArray2 != null) {
                try {
                    dg4Var.parseFrom(byteArray2);
                } catch (Exception unused2) {
                }
            }
            ((i1) bv4.n0.c(i1.class)).aa(string, i16, eg4Var, bundle.getByteArray("data"), new e93.a(dg4Var, z16, z17));
        }
    }
}
