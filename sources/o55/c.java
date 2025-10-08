package o55;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.kk;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class c implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View.OnCreateContextMenuListener f316705d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f316706e;

    public c(r rVar, View.OnCreateContextMenuListener onCreateContextMenuListener) {
        this.f316706e = rVar;
        this.f316705d = onCreateContextMenuListener;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        int[] iArr;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/menu/MMPopupMenu$12", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        kk.e("MicroMsg.MMPopupMenu", "registerForPopupMenu normal view long click", new Object[0]);
        r rVar = this.f316706e;
        rVar.f316752z.clear();
        rVar.f316735f = view;
        this.f316705d.onCreateContextMenu(rVar.f316752z, view, null);
        if (!(view.getTag(R.id.ohu) instanceof int[]) || (iArr = (int[]) view.getTag(R.id.ohu)) == null) {
            rVar.m();
        } else {
            rVar.n(iArr[0], iArr[1]);
        }
        ie0.a.i(true, this, "com/tencent/mm/ui/widget/menu/MMPopupMenu$12", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
