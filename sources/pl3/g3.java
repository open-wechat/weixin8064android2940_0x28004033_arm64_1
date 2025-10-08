package pl3;

import android.content.Intent;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Toast;
import com.tencent.mm.plugin.repairer.ui.RepairerGroupUI;
import com.tencent.mm.plugin.repairer.ui.RepairerItemSettingUI;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import wq4.ad5;

/* loaded from: classes10.dex */
public final class g3 implements c75.u {

    /* renamed from: d */
    public final /* synthetic */ i3 f328210d;

    public g3(i3 i3Var) {
        this.f328210d = i3Var;
    }

    @Override // c75.u
    public boolean F(View itemView, MotionEvent event, c75.c cVar, int i16) {
        ll3.d item = (ll3.d) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(item, "item");
        if (event.getAction() != 0) {
            return false;
        }
        int rawX = (int) event.getRawX();
        i3 i3Var = this.f328210d;
        i3Var.f328235f = rawX;
        i3Var.f328236g = (int) event.getRawY();
        return false;
    }

    @Override // c75.u
    public void G(View itemView, c75.c cVar, int i16) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        ll3.d dataItem = (ll3.d) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(dataItem, "dataItem");
        i3 i3Var = this.f328210d;
        i3Var.f328237h = dataItem;
        ad5 ad5Var = dataItem.f298702f;
        int i17 = ad5Var.f394671f;
        if (i17 == 1) {
            i3Var.getActivity().startActivityForResult(new Intent(i3Var.getActivity(), (Class<?>) RepairerGroupUI.class).putExtra("key_config_item_list", ad5Var.toByteArray()), 1);
            return;
        }
        if (i17 != 2) {
            if (i17 == 3) {
                i3Var.getActivity().startActivityForResult(new Intent(i3Var.getActivity(), (Class<?>) RepairerItemSettingUI.class).putExtra("key_config_item", ad5Var.toByteArray()), 2);
                return;
            }
            if (i17 != 4) {
                return;
            }
            Object objNewInstance = Class.forName(ad5Var.f394679q).getConstructors()[0].newInstance(new Object[0]);
            ur4.a aVar = objNewInstance instanceof ur4.a ? (ur4.a) objNewInstance : null;
            if (aVar != null) {
                aVar.g(i3Var.getActivity());
                return;
            }
            Toast.makeText(i3Var.getActivity(), "\u521d\u59cb\u5316\u5931\u8d25\uff1aclassName: " + ad5Var.f394679q, 0).show();
            return;
        }
        LinkedList values = ad5Var.f394672g;
        kotlin.jvm.internal.o.f(values, "values");
        String str = (String) ph5.n0.X(values);
        kotlin.jvm.internal.o.f(values, "values");
        boolean zB = kotlin.jvm.internal.o.b(ph5.n0.Y(values, 1), "true");
        if (str != null) {
            if (kotlin.jvm.internal.o.b(str, "RepairerHonorRiskDebugUIC")) {
                Intent intent = new Intent();
                d05.j0.a(intent, l2.class);
                intent.setClassName(i3Var.getActivity(), "com.tencent.mm.plugin.repairer.ui.RepairerNormalContainerUI");
                i3Var.getActivity().startActivityForResult(intent, 0);
                return;
            }
            if (kotlin.jvm.internal.o.b(str, "RepairerFloatBallDebugUIC")) {
                Intent intent2 = new Intent();
                d05.j0.a(intent2, g2.class);
                intent2.setClassName(i3Var.getActivity(), "com.tencent.mm.plugin.repairer.ui.RepairerNormalContainerUI");
                i3Var.getActivity().startActivityForResult(intent2, 0);
                return;
            }
            Intent intent3 = new Intent();
            j45.t.e(intent3, zB);
            Intent className = intent3.setClassName(i3Var.getActivity(), str);
            kotlin.jvm.internal.o.f(className, "setClassName(...)");
            i3Var.getActivity().startActivityForResult(className, 0);
        }
    }

    @Override // c75.u
    public boolean y(View itemView, c75.c cVar, int i16) throws Resources.NotFoundException {
        ll3.d data = (ll3.d) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        i3 i3Var = this.f328210d;
        o55.r rVar = i3Var.f328234e;
        if (rVar != null) {
            rVar.g(itemView, i16, 0L, new e3(i3Var, data, i16), new f3(i3Var, data, i16), i3Var.f328235f, i3Var.f328236g);
        }
        super.y(itemView, data, i16);
        return false;
    }
}
