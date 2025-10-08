package t42;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import wq4.rv1;

/* loaded from: classes2.dex */
public final class k5 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ y42.l0 f361049d;

    /* renamed from: e */
    public final /* synthetic */ v5 f361050e;

    /* renamed from: f */
    public final /* synthetic */ View f361051f;

    /* renamed from: g */
    public final /* synthetic */ di5.a f361052g;

    public k5(y42.l0 l0Var, v5 v5Var, View view, di5.a aVar) {
        this.f361049d = l0Var;
        this.f361050e = v5Var;
        this.f361051f = view;
        this.f361052g = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        FinderItem feedObject;
        if (menuItem.getItemId() == 4) {
            y42.l0 l0Var = this.f361049d;
            BaseFinderFeed baseFinderFeed = l0Var.f429616f;
            String str = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null) ? null : feedObject.field_username;
            String str2 = str == null ? "" : str;
            rv1 rv1VarN = this.f361050e.N(str2, l0Var);
            bv4.m mVarC = bv4.n0.c(y00.w0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            y00.w0 w0Var = (y00.w0) mVarC;
            yc2.n4 n4Var = yc2.n4.f434174g;
            View view = this.f361051f;
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            String strValueOf = String.valueOf(((jz) zVar.a((AppCompatActivity) context).a(jz.class)).f126830m);
            String string = rv1VarN.getString(3);
            String str3 = string != null ? string : "";
            String string2 = rv1VarN.getString(4);
            BaseFinderFeed baseFinderFeed2 = l0Var.f429616f;
            long itemId = baseFinderFeed2 != null ? baseFinderFeed2.getItemId() : 0L;
            Context context2 = view.getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            y00.w0.f4(w0Var, n4Var, str2, 0L, 0, strValueOf, null, null, null, null, str3, null, string2, null, itemId, ((jz) d05.z.f207384a.a((MMActivity) context2).a(jz.class)).J3().getInteger(5), null, 38368, null);
            this.f361052g.invoke();
        }
    }
}
