package m80;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.autogen.events.PostSyncTaskEvent;
import com.tencent.mm.autogen.events.RepairerActionEvent;
import com.tencent.mm.feature.performance.w1;
import com.tencent.mm.repairer.config.tools.RepairerConfigGlobalUiTool;
import com.tencent.mm.repairer.config.wecheck.RepairerConfigWeCheckEnable;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.nb;
import dl.vq;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.o;
import qp4.p;
import rg0.j1;

/* loaded from: classes9.dex */
public final class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        RepairerActionEvent event = (RepairerActionEvent) iEvent;
        o.g(event, "event");
        if (j1.a()) {
            vq vqVar = event.f52026g;
            if (o.b(vqVar.f214395b, "RepairerConfig_Global_DispatchPostSyncTaskEvent_Int")) {
                new PostSyncTaskEvent().e();
            } else if (o.b(vqVar.f214395b, "RepairerConfig_Global_KillMainProcess_Int")) {
                if (p.f338844a != null) {
                    nb.d(a3.f181960a, true, 2);
                }
            } else if (o.b(vqVar.f214395b, new RepairerConfigGlobalUiTool().k())) {
                String str = vqVar.f214396c;
                try {
                    Class<?> cls = Class.forName("com.tencent.mm.uitool.UITool");
                    Object obj = cls.getDeclaredField("INSTANCE").get(cls);
                    int iA = d8.a(str);
                    if (iA > 0) {
                        cls.getDeclaredMethod("setEnabled", Integer.TYPE).invoke(obj, Integer.valueOf(iA));
                        m2.o("MicroMsg.UIToolCommon", "enable UIToolCommon", new Object[0]);
                        t55.b.f361674b = true;
                        j1.u().d().x(y2.USERINFO_LOCAL_UITOOL_ENABLE_INT_SYNC, Integer.valueOf(d8.a(str)));
                    } else {
                        cls.getDeclaredMethod("setDisabled", new Class[0]).invoke(obj, new Object[0]);
                        t55.b.f361674b = false;
                        j1.u().d().x(y2.USERINFO_LOCAL_UITOOL_ENABLE_INT_SYNC, 0);
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.Repairer.StaticRepairerActionEventListener", e16, "fail to enable uitool", new Object[0]);
                }
            } else if (o.b(vqVar.f214395b, new RepairerConfigWeCheckEnable().k())) {
                String str2 = vqVar.f214396c;
                o.d(str2);
                try {
                    Class<?> cls2 = Class.forName("com.tencent.mm.uitool.wecheck.UIToolWeCheck");
                    Object obj2 = cls2.getDeclaredField("INSTANCE").get(cls2);
                    int iA2 = d8.a(str2);
                    if (iA2 > 0) {
                        cls2.getDeclaredMethod("setEnabled", Integer.TYPE).invoke(obj2, Integer.valueOf(iA2));
                        j1.u().d().x(y2.USERINFO_LOCAL_WECHECK_UITOOL_ENABLE_INT_SYNC, Integer.valueOf(d8.a(str2)));
                    } else {
                        cls2.getDeclaredMethod("setDisabled", new Class[0]).invoke(obj2, new Object[0]);
                        j1.u().d().x(y2.USERINFO_LOCAL_WECHECK_UITOOL_ENABLE_INT_SYNC, 0);
                    }
                } catch (Exception e17) {
                    m2.n("MicroMsg.Repairer.StaticRepairerActionEventListener", e17, "fail to enable uitool", new Object[0]);
                }
            }
            if (vqVar.f214394a == 1) {
                String str3 = vqVar.f214395b;
                if (!o.b(str3, "RepairerConfig_Matrix_Proc_Recycle_Bg_Int_Int") && o.b(str3, "RepairerConfig_Matrix_Battery_Top_Thread_Int_Int")) {
                    c70.a3 a3Var = (c70.a3) n0.c(c70.a3.class);
                    Context context = a3.f181960a;
                    String value = vqVar.f214396c;
                    o.f(value, "value");
                    ((w1) a3Var).sa(context, Integer.parseInt(value));
                }
            }
        }
        return false;
    }
}
