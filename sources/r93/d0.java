package r93;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.util.List;

/* loaded from: classes9.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f343562d;

    public d0(List list) {
        this.f343562d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<MultiTaskInfo> list = this.f343562d;
        if (list != null) {
            for (MultiTaskInfo multiTaskInfo : list) {
                com.tencent.mm.plugin.multitask.u0 u0Var = com.tencent.mm.plugin.multitask.u0.f141695a;
                String str = multiTaskInfo != null ? multiTaskInfo.field_id : null;
                if (str == null) {
                    str = "";
                }
                String str2 = com.tencent.mm.plugin.multitask.v0.f141794a + str;
                String str3 = multiTaskInfo != null ? multiTaskInfo.field_id : null;
                String strB = u0Var.b(str3 != null ? str3 : "");
                if (w6.k(str2)) {
                    if (!w6.k(strB)) {
                        w6.c(str2, strB);
                    }
                    w6.h(str2);
                }
            }
        }
        com.tencent.mm.plugin.multitask.u0 u0Var2 = com.tencent.mm.plugin.multitask.u0.f141695a;
        r6 r6Var = new r6(com.tencent.mm.plugin.multitask.v0.f141794a);
        if (r6Var.m()) {
            w6.f(r6Var.o());
        }
        m2.j("MicroMsg.MultiTaskTipsHelper", "setMultiTaskTransImgFileFlag, time: false", null);
        r4.H("multitask_tips_config").putBoolean("multitask_first_trans_img_path", false);
    }
}
