package com.tencent.mm.plugin.finder.member.question;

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
public final class o implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f114414d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f114415e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s0 f114416f;

    public o(s sVar, BaseFinderFeed baseFinderFeed, s0 s0Var) {
        this.f114414d = sVar;
        this.f114415e = baseFinderFeed;
        this.f114416f = s0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException, IOException {
        int itemId = menuItem.getItemId();
        boolean z16 = true;
        s0 s0Var = this.f114416f;
        BaseFinderFeed baseFinderFeed = this.f114415e;
        s sVar = this.f114414d;
        switch (itemId) {
            case 1:
                MMActivity mMActivity = sVar.f114420d;
                String string = mMActivity.getString(R.string.mqn);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                String string2 = sVar.f114420d.getString(R.string.f46338t0);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                l lVar = new l(sVar, s0Var, baseFinderFeed);
                i1 i1Var = new i1((Context) mMActivity, 1, true);
                i1Var.q(string, 17, is4.a.b(mMActivity, 14));
                i1Var.f198461i = new lf2.a(1, mMActivity, string2);
                i1Var.f198469q = new lf2.b(1, lVar);
                i1Var.u();
                break;
            case 2:
                c52.b bVar = c52.b.f19625a;
                MMActivity mMActivity2 = sVar.f114420d;
                long id6 = baseFinderFeed.getFeedObject().getId();
                int i17 = sVar.f114422f.f101654f;
                if (i17 != 5 && i17 != 6 && i17 != 7) {
                    z16 = false;
                }
                c52.b.d(bVar, mMActivity2, id6, 0L, z16 ? 10001 : 91, 0L, false, null, 112, null);
                break;
            case 3:
                MMActivity activity = sVar.f114420d;
                kotlin.jvm.internal.o.g(activity, "activity");
                ((n9) z.f207384a.a(activity).a(n9.class)).C3(sVar.f114420d, baseFinderFeed, null, s0Var);
                break;
            case 4:
                if2.h hVar = new if2.h(5, np2.c.e(sVar.f114420d), sVar.f114421e, baseFinderFeed.getFeedObject(), "FinderLocal_" + System.nanoTime());
                MMActivity mMActivity3 = sVar.f114420d;
                hVar.q(mMActivity3, mMActivity3.getResources().getString(R.string.f9y), 0L);
                ah0.v.S(hVar.j(), new n(sVar, baseFinderFeed));
                break;
            case 5:
                if2.h hVar2 = new if2.h(105, np2.c.e(sVar.f114420d), sVar.f114421e, baseFinderFeed.getFeedObject(), "FinderLocal_" + System.nanoTime());
                MMActivity mMActivity4 = sVar.f114420d;
                hVar2.q(mMActivity4, mMActivity4.getResources().getString(R.string.f9y), 0L);
                ah0.v.S(hVar2.j(), new m(sVar, baseFinderFeed));
                break;
            case 6:
                lf2.e eVar = lf2.e.f298048a;
                MMActivity mMActivity5 = sVar.f114420d;
                String str = sVar.f114421e;
                long id7 = baseFinderFeed.getFeedObject().getId();
                s1 contact = baseFinderFeed.getContact();
                eVar.a(mMActivity5, str, id7, contact != null ? contact.O0() : "");
                break;
        }
    }
}
