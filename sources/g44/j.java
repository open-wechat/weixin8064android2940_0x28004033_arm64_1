package g44;

import android.view.View;
import android.widget.ImageView;
import c44.k;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import x34.j0;
import x34.m0;

/* loaded from: classes9.dex */
public abstract class j {

    /* renamed from: a */
    public final f f236068a;

    public j(f callback) {
        o.g(callback, "callback");
        this.f236068a = callback;
    }

    public abstract int a(MultiTaskInfo multiTaskInfo);

    public abstract String b(MultiTaskInfo multiTaskInfo);

    public void c(b viewHolder) {
        o.g(viewHolder, "viewHolder");
    }

    public void d(int i16, b viewHolder, k viewModel) {
        o.g(viewHolder, "viewHolder");
        o.g(viewModel, "viewModel");
        MultiTaskInfo multiTaskInfo = (MultiTaskInfo) ((ArrayList) viewModel.f19559d).get(i16);
        m2.j("MicroMsg.TaskBarSectionOtherViewBaseHelper", "onBind " + i16 + ' ' + multiTaskInfo.E0().getString(1) + ' ' + multiTaskInfo.field_type + ' ' + multiTaskInfo.field_id, null);
        viewHolder.f236047g.setText(b(multiTaskInfo));
        View view = viewHolder.f236049i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/taskbar/ui/section/other/TaskBarSectionOtherViewBaseHelper", "onBindViewHolder", "(ILcom/tencent/mm/plugin/taskbar/ui/section/other/TaskBarSectionOtherView$BaseViewHolder;Lcom/tencent/mm/plugin/taskbar/ui/section/TaskBarSectionViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/taskbar/ui/section/other/TaskBarSectionOtherViewBaseHelper", "onBindViewHolder", "(ILcom/tencent/mm/plugin/taskbar/ui/section/other/TaskBarSectionOtherView$BaseViewHolder;Lcom/tencent/mm/plugin/taskbar/ui/section/TaskBarSectionViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = viewHolder.f236050m;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/taskbar/ui/section/other/TaskBarSectionOtherViewBaseHelper", "onBindViewHolder", "(ILcom/tencent/mm/plugin/taskbar/ui/section/other/TaskBarSectionOtherView$BaseViewHolder;Lcom/tencent/mm/plugin/taskbar/ui/section/TaskBarSectionViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/taskbar/ui/section/other/TaskBarSectionOtherViewBaseHelper", "onBindViewHolder", "(ILcom/tencent/mm/plugin/taskbar/ui/section/other/TaskBarSectionOtherView$BaseViewHolder;Lcom/tencent/mm/plugin/taskbar/ui/section/TaskBarSectionViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewHolder.f236051n.setVisibility(8);
        ImageView imageView = viewHolder.f236044d;
        imageView.setVisibility(0);
        imageView.setImageResource(a(multiTaskInfo));
        ImageView imageView2 = viewHolder.f236045e;
        imageView2.setImageDrawable(null);
        imageView2.setBackground(null);
        if (k.f19554e.b(multiTaskInfo.field_type)) {
            String str = multiTaskInfo.field_id;
            if (str == null) {
                str = "";
            }
            StringBuilder sb6 = new StringBuilder();
            String str2 = m0.f419879a;
            sb6.append(m0.f419880b);
            sb6.append(str);
            String string = sb6.toString();
            if (!w6.k(string)) {
                StringBuilder sb7 = new StringBuilder();
                String str3 = m0.f419879a;
                sb7.append(m0.f419879a);
                sb7.append(str);
                string = sb7.toString();
            }
            if (w6.k(string)) {
                m2.j("MicroMsg.TaskBarSectionOtherViewBaseHelper", "load snapshots " + multiTaskInfo.field_id + ' ' + string, null);
                vu0.a.b().j(string, imageView2, j0.f419874b, new h(i16, multiTaskInfo, viewHolder, this));
            } else {
                m2.j("MicroMsg.TaskBarSectionOtherViewBaseHelper", "loadFallbackImage[file not exist] " + multiTaskInfo.field_id, null);
                c(viewHolder);
            }
        } else {
            m2.j("MicroMsg.TaskBarSectionOtherViewBaseHelper", "loadFallbackImage[disabled] " + multiTaskInfo.field_id, null);
            c(viewHolder);
        }
        viewHolder.f236048h.setOnClickListener(new i(this, viewHolder));
    }
}
