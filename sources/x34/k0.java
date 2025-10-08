package x34;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.w6;
import java.util.List;

/* loaded from: classes9.dex */
public final class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f419876d;

    public k0(List list) {
        this.f419876d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<MultiTaskInfo> list = this.f419876d;
        if (list != null) {
            for (MultiTaskInfo multiTaskInfo : list) {
                kotlin.jvm.internal.o.g(multiTaskInfo, "multiTaskInfo");
                String field_id = multiTaskInfo.field_id;
                kotlin.jvm.internal.o.f(field_id, "field_id");
                StringBuilder sb6 = new StringBuilder();
                String str = m0.f419879a;
                sb6.append(m0.f419879a);
                sb6.append(field_id);
                String string = sb6.toString();
                String field_id2 = multiTaskInfo.field_id;
                kotlin.jvm.internal.o.f(field_id2, "field_id");
                StringBuilder sb7 = new StringBuilder();
                String str2 = m0.f419879a;
                sb7.append(m0.f419880b);
                sb7.append(field_id2);
                String string2 = sb7.toString();
                if (w6.k(string)) {
                    if (!w6.k(string2)) {
                        w6.c(string, string2);
                    }
                    m2.j("MicroMsg.TaskBarLogic", "oldSrcImgPath:" + string + ", newSrcImgPath:" + string2, null);
                    w6.h(string);
                }
            }
        }
        String str3 = m0.f419879a;
        if (w6.k(str3)) {
            w6.f(str3);
        }
        wu0.g gVar = j0.f419873a;
        m2.j("MicroMsg.TaskBarConfig", "setTaskBarRecentFirstTransImgPathFlag flag:%b", Boolean.FALSE);
        r4.H("taskbar_config").putBoolean("taskbar_recent_first_trans_image_path", false);
    }
}
