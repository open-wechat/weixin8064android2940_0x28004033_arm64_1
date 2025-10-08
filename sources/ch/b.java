package ch;

import android.view.View;
import android.widget.PopupMenu;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import java.util.Collections;

/* loaded from: classes11.dex */
public class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.matrix.batterycanary.stats.k f23719d;

    /* renamed from: e */
    public final /* synthetic */ c f23720e;

    public b(c cVar, com.tencent.matrix.batterycanary.stats.k kVar) {
        this.f23720e = cVar;
        this.f23719d = kVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        PopupMenu popupMenu = new PopupMenu(view.getContext(), this.f23720e.f23721a);
        popupMenu.getMenu().add("Process :main");
        this.f23719d.getClass();
        for (String str : Collections.emptySet()) {
            if (!FlattProperty.PROC_MM.equals(str)) {
                popupMenu.getMenu().add("Process :" + str);
            }
        }
        popupMenu.setOnMenuItemClickListener(new a(this));
        popupMenu.show();
    }
}
