package x34;

import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import gl.d4;
import kotlin.Metadata;
import rg0.j1;
import wq4.eg4;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lx34/a;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-taskbar_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class a implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d, reason: collision with root package name */
    public final String f419852d = "MicroMsg.TaskBar.AddTaskInfoTask";

    public a() {
        m2.j("MicroMsg.TaskBar.AddTaskInfoTask", "create add task info", null);
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        if (j1.a() && bundle != null) {
            String string = bundle.getString(d4.COL_ID);
            int i16 = bundle.getInt("type");
            byte[] byteArray = bundle.getByteArray("showData");
            int i17 = bundle.getInt("addType");
            boolean z16 = bundle.getBoolean("updateBitmapOnly");
            if (string == null || byteArray == null) {
                return;
            }
            eg4 eg4Var = new eg4();
            try {
                eg4Var.parseFrom(byteArray);
            } catch (Exception unused) {
            }
            String string2 = bundle.getString(ConstantsKinda.INTENT_LITEAPP_PATH);
            if (string2 == null) {
                string2 = "";
            }
            if (!x8.K0(string2)) {
                l0 l0Var = l0.f419878a;
                String strC = l0Var.c(string);
                if (w6.k(strC)) {
                    w6.h(strC);
                }
                String str = m0.f419879a + string;
                if (w6.k(str)) {
                    w6.h(str);
                }
                w6.x(string2, strC);
                m2.j(this.f419852d, "move tempPath:" + string2 + " to path:" + strC, null);
                if (c44.k.f19554e.b(i16)) {
                    wu0.g SNAPSHOT_LOADER_OPTION = j0.f419874b;
                    kotlin.jvm.internal.o.f(SNAPSHOT_LOADER_OPTION, "SNAPSHOT_LOADER_OPTION");
                    vu0.a.b().p(l0Var.b(strC, SNAPSHOT_LOADER_OPTION));
                }
            }
            if (i17 == 1) {
                ((e0) bv4.n0.c(e0.class)).aa(string, i16, eg4Var, bundle.getByteArray("data"));
            } else {
                if (i17 != 2) {
                    return;
                }
                ((e0) bv4.n0.c(e0.class)).Ca(string, i16, eg4Var, bundle.getByteArray("data"), z16);
            }
        }
    }
}
