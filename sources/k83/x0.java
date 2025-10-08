package k83;

import android.content.Context;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class x0 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f287667d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f287668e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1 f287669f;

    public x0(kotlin.jvm.internal.h0 h0Var, View view, a1 a1Var) {
        this.f287667d = h0Var;
        this.f287668e = view;
        this.f287669f = a1Var;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        Iterable<jt.r0> iterable = (Iterable) this.f287667d.f292782d;
        ArrayList arrayList = new ArrayList(ph5.d0.q(iterable, 10));
        for (jt.r0 r0Var : iterable) {
            MenuItem menuItemAdd = contextMenu.add(0, r0Var.f284104a, 0, r0Var.f284105b);
            Context context = this.f287668e.getContext();
            this.f287669f.getClass();
            int i16 = r0Var.f284104a;
            menuItemAdd.setIcon(gk.e(context, i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? R.raw.icons_filled_multiple_volume : R.raw.icons_filled_bluetooth : R.raw.icons_outlined_earphone : R.raw.icons_filled_ear : R.raw.icon_filled_speaker, -1));
            arrayList.add(oh5.f0.f319900a);
        }
    }
}
