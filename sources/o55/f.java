package o55;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.kk;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class f implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View.OnCreateContextMenuListener f316710d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f316711e;

    public f(r rVar, View.OnCreateContextMenuListener onCreateContextMenuListener) {
        this.f316711e = rVar;
        this.f316710d = onCreateContextMenuListener;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        int[] iArr;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/menu/MMPopupMenu$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        kk.e("MicroMsg.MMPopupMenu", "registerForPopupMenu normal view long click", new Object[0]);
        r rVar = this.f316711e;
        rVar.f316752z.clear();
        rVar.f316735f = view;
        this.f316710d.onCreateContextMenu(rVar.f316752z, view, null);
        if (!(view.getTag(R.id.ohu) instanceof int[]) || (iArr = (int[]) view.getTag(R.id.ohu)) == null) {
            rVar.m();
        } else {
            rVar.n(iArr[0], iArr[1]);
        }
        view.setTag(R.id.qgm, Boolean.TRUE);
        ie0.a.i(true, this, "com/tencent/mm/ui/widget/menu/MMPopupMenu$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
