package vi2;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.account.api.component.FinderAccountSwitchDrawer;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class d implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f382212d;

    public d(f fVar) {
        this.f382212d = fVar;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        n12.a aVar;
        HashSet<UIComponent> uiComponents;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        n12.a aVar2 = (n12.a) holder.f20435i;
        if (aVar2.f308194e) {
            return;
        }
        f fVar = this.f382212d;
        ArrayList arrayList = fVar.f382233n;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            aVar = null;
            while (it.hasNext()) {
                n12.a aVar3 = (n12.a) it.next();
                if (aVar3.f308194e) {
                    aVar = aVar3;
                }
            }
        } else {
            aVar = null;
        }
        if (aVar != null) {
            aVar.f308194e = false;
        }
        aVar2.f308194e = true;
        adapter.notifyDataSetChanged();
        l00.e eVar = (l00.e) bv4.n0.c(l00.e.class);
        AppCompatActivity context = fVar.getActivity();
        q12.b bVar = aVar2.f308193d;
        String field_username = bVar.field_username;
        kotlin.jvm.internal.o.f(field_username, "field_username");
        ((k00.f) eVar).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        k12.b.f285577e.Z(context, field_username);
        String strE = np2.c.e(fVar.getActivity());
        fVar.f382226d = strE;
        if (!x8.K0(strE)) {
            fVar.f382227e = b32.h.f11556a.b(fVar.f382226d);
        }
        fVar.C3();
        fVar.getActivity().getIntent().putExtra("KEY_FINDER_USERNAME_SELF", fVar.f382226d);
        AppCompatActivity activity = fVar.getActivity();
        MMFinderUI mMFinderUI = activity instanceof MMFinderUI ? (MMFinderUI) activity : null;
        if (mMFinderUI != null && (uiComponents = mMFinderUI.getUiComponents()) != null) {
            for (d05.g gVar : uiComponents) {
                if (gVar instanceof b32.k1) {
                    ((b32.k1) gVar).L0(bVar);
                }
            }
        }
        FinderAccountSwitchDrawer finderAccountSwitchDrawer = fVar.f382232m;
        if (finderAccountSwitchDrawer != null) {
            RecyclerViewDrawer.o(finderAccountSwitchDrawer, false, 1, null);
        }
    }
}
