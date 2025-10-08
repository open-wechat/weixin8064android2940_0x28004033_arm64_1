package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import org.json.JSONException;
import wq4.jp1;

/* loaded from: classes9.dex */
public final class g4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f114752d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ug2.q f114753e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h4 f114754f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.c2 f114755g;

    public g4(int i16, ug2.q qVar, h4 h4Var, androidx.recyclerview.widget.c2 c2Var) {
        this.f114752d = i16;
        this.f114753e = qVar;
        this.f114754f = h4Var;
        this.f114755g = c2Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        FinderItem feedObject;
        jp1 liveInfo;
        int i17 = this.f114752d;
        if (i17 != -1) {
            Object objRemove = this.f114753e.f372871e.remove(i17);
            kotlin.jvm.internal.o.f(objRemove, "removeAt(...)");
            sf2.j5 j5Var = (sf2.j5) objRemove;
            ug2.p pVar = j5Var instanceof ug2.p ? (ug2.p) j5Var : null;
            long j16 = (pVar == null || (feedObject = pVar.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null) ? 0L : liveInfo.getLong(0);
            h4 h4Var = this.f114754f;
            h4Var.o(5, j16);
            this.f114755g.notifyItemRemoved(i17);
            long itemId = j5Var.getItemId();
            h4Var.getClass();
            kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new f4(itemId, null), 2, null);
        }
    }
}
