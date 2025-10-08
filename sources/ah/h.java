package ah;

import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import android.widget.PopupMenu;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f3225d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f3226e;

    public h(o oVar, TextView textView) {
        this.f3226e = oVar;
        this.f3225d = textView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id6 = view.getId();
        o oVar = this.f3226e;
        if (id6 == R.id.hwe) {
            oVar.f3248j.accept(oVar.f3245g);
            return;
        }
        if (view.getId() == R.id.hxs) {
            TextView textView = (TextView) oVar.f3243e.findViewById(R.id.op7);
            PopupMenu popupMenu = new PopupMenu(view.getContext(), textView);
            List listN = zg.c.n(view.getContext());
            Iterator it = ((ArrayList) listN).iterator();
            while (it.hasNext()) {
                f4.d dVar = (f4.d) it.next();
                popupMenu.getMenu().add("Process :" + o.c((String) dVar.f225779b));
            }
            popupMenu.setOnMenuItemClickListener(new e(this, listN, textView));
            popupMenu.show();
            return;
        }
        if (view.getId() == R.id.hmp) {
            oVar.f3249k.run();
            return;
        }
        if (view.getId() == R.id.f43612oo4) {
            View viewFindViewById = oVar.f3243e.findViewById(R.id.hyl);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/matrix/batterycanary/shell/ui/TopThreadIndicator$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/matrix/batterycanary/shell/ui/TopThreadIndicator$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = oVar.f3243e.findViewById(R.id.hmq);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/matrix/batterycanary/shell/ui/TopThreadIndicator$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/matrix/batterycanary/shell/ui/TopThreadIndicator$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (view.getId() == R.id.f41916hw0) {
            CheckBox checkBox = (CheckBox) view.findViewById(R.id.bsw);
            checkBox.setChecked(!checkBox.isChecked());
            oVar.f3246h = checkBox.isChecked();
            Context context = view.getContext();
            oVar.getClass();
            context.getSharedPreferences("Matrix_TopThreadIndicator", 0).edit().putBoolean("show-power", oVar.f3246h).apply();
            return;
        }
        View view2 = oVar.f3243e;
        if (view == view2 && view2.findViewById(R.id.hyl).getVisibility() == 8) {
            PopupMenu popupMenu2 = new PopupMenu(view.getContext(), oVar.f3243e.findViewById(R.id.hmq));
            popupMenu2.getMenu().add("Expand");
            popupMenu2.getMenu().add("Close");
            popupMenu2.setOnMenuItemClickListener(new g(this));
            popupMenu2.show();
        }
    }
}
