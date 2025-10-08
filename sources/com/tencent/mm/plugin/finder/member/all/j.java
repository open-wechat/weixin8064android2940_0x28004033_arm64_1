package com.tencent.mm.plugin.finder.member.all;

import android.content.Context;
import android.view.MenuItem;
import b32.s1;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.n9;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import d05.z;
import java.io.IOException;
import org.json.JSONException;
import tw4.t4;

/* loaded from: classes2.dex */
public final class j implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f114158d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f114159e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s0 f114160f;

    public j(BaseFinderFeed baseFinderFeed, m mVar, s0 s0Var) {
        this.f114158d = baseFinderFeed;
        this.f114159e = mVar;
        this.f114160f = s0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException, IOException {
        int itemId = menuItem.getItemId();
        s0 s0Var = this.f114160f;
        m mVar = this.f114159e;
        BaseFinderFeed baseFinderFeed = this.f114158d;
        if (itemId == 1) {
            int i17 = baseFinderFeed.getFeedObject().isQAFeed() ? 104 : 0;
            MMActivity context = mVar.f114163d;
            String string = context.getString(R.string.mqn);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = mVar.f114163d.getString(R.string.f46338t0);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            i iVar = new i(mVar, s0Var, baseFinderFeed, i17);
            kotlin.jvm.internal.o.g(context, "context");
            i1 i1Var = new i1((Context) context, 1, true);
            i1Var.q(string, 17, is4.a.b(context, 14));
            i1Var.f198461i = new lf2.a(1, context, string2);
            i1Var.f198469q = new lf2.b(1, iVar);
            i1Var.u();
            return;
        }
        if (itemId == 2) {
            c52.b.d(c52.b.f19625a, mVar.f114163d, baseFinderFeed.getFeedObject().getId(), 0L, baseFinderFeed.getFeedObject().isQAFeed() ? 10001 : 58, 0L, false, null, 112, null);
            return;
        }
        if (itemId == 3) {
            MMActivity activity = mVar.f114163d;
            kotlin.jvm.internal.o.g(activity, "activity");
            ((n9) z.f207384a.a(activity).a(n9.class)).C3(mVar.f114163d, baseFinderFeed, null, s0Var);
        } else {
            if (itemId != 4) {
                return;
            }
            lf2.e eVar = lf2.e.f298048a;
            MMActivity mMActivity = mVar.f114163d;
            String str = mVar.f114164e;
            long id6 = baseFinderFeed.getFeedObject().getId();
            s1 contact = baseFinderFeed.getContact();
            eVar.a(mMActivity, str, id6, contact != null ? contact.O0() : "");
        }
    }
}
