package t42;

import android.content.Context;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.MMFragmentActivity;
import wq4.td2;

/* loaded from: classes2.dex */
public final class f implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ h f360889d;

    /* renamed from: e */
    public final /* synthetic */ Context f360890e;

    public f(h hVar, Context context) {
        this.f360889d = hVar;
        this.f360890e = context;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        h hVar;
        BaseFinderFeed baseFinderFeed;
        td2 event;
        if (menuItem.getItemId() != 2000 || (baseFinderFeed = (hVar = this.f360889d).f360949h) == null) {
            return;
        }
        hVar.getClass();
        Context context = this.f360890e;
        String strE = np2.c.e(context);
        long id6 = baseFinderFeed.getFeedObject().getId();
        FinderObjectDesc objectDesc = baseFinderFeed.getFeedObject().getFeedObject().getObjectDesc();
        long j16 = (objectDesc == null || (event = objectDesc.getEvent()) == null) ? 0L : event.getLong(0);
        Long lValueOf = Long.valueOf(j16);
        Long lValueOf2 = Long.valueOf(id6);
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        g32.u5 u5Var = new g32.u5(2, lValueOf, strE, lValueOf2, jzVar != null ? jzVar.J3() : null);
        u5Var.M(context, context.getResources().getString(R.string.f9y), 500L);
        rg0.j1.d().a(5909, new d(u5Var, baseFinderFeed, j16, context));
        rg0.j1.d().g(u5Var);
    }
}
