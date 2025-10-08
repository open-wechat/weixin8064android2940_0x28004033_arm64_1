package t72;

import android.content.Context;
import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.plugin.finder.storage.a20;
import qb2.fd;
import qb2.id;
import tw4.g4;
import tw4.n4;

/* loaded from: classes2.dex */
public final class g implements n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fd f362010a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f362011b;

    public g(fd fdVar, Context context) {
        this.f362010a = fdVar;
        this.f362011b = context;
    }

    @Override // tw4.n4
    public final void a(g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        if (((Boolean) a20.f118939a.z().p()).booleanValue()) {
            fd fdVar = this.f362010a;
            id idVar = fdVar instanceof id ? (id) fdVar : null;
            if (idVar != null) {
                int iQ = idVar.q();
                Context context = this.f362011b;
                g4Var.h(5, iQ > 0 ? w2.o(idVar.q(), false) : context.getString(R.string.ci6), !idVar.n() ? R.raw.icons_outlined_star_new : R.raw.icons_filled_good, !((id) fdVar).n() ? -1 : context.getColor(R.color.Red_100));
            }
        }
        g4Var.h(2, "", R.raw.icons_filled_more, -1);
    }
}
