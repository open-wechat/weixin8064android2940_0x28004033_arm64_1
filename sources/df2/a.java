package df2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import c75.s0;
import c75.x;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import d05.z;
import kotlin.jvm.internal.o;
import lq1.v;
import mr2.n;
import mz.m;
import n53.g1;
import nz.r;
import oh5.l;
import ph5.c1;
import sf2.j5;
import urgen.ur_54A4.UR_6075;
import we2.u0;
import wq4.al2;
import wq4.kg2;

/* loaded from: classes2.dex */
public final class a implements x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f210909d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerView f210910e;

    public a(k kVar, WxRecyclerView wxRecyclerView) {
        this.f210909d = kVar;
        this.f210910e = wxRecyclerView;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        s0 holder = (s0) h3Var;
        o.g(adapter, "adapter");
        o.g(view, "view");
        o.g(holder, "holder");
        j5 j5Var = (j5) holder.f20435i;
        boolean z16 = j5Var instanceof cf2.c;
        k kVar = this.f210909d;
        if (!z16) {
            m2.j(kVar.f210920d, "click position=" + i16 + " feed:" + j5Var, null);
            return;
        }
        cf2.c cVar = (cf2.c) j5Var;
        long j16 = u0.f391426a.j(cVar.getFeedObject());
        if (j16 <= 0) {
            kg2 playhistory_info = cVar.getFeedObject().getFeedObject().getPlayhistory_info();
            j16 = playhistory_info != null ? playhistory_info.getInteger(0) : 0;
        }
        long j17 = j16;
        ((m) ((r) n0.c(r.class))).getClass();
        String strC = fx1.b.c();
        m2.j(kVar.f210920d, "click position=" + i16 + ",finderContextId=" + strC + ",SeeLaterDetailFeed:" + j5Var + ", playProgress=" + j17, null);
        AppCompatActivity activity = kVar.getActivity();
        o.g(activity, "activity");
        ((n) z.f207384a.a(activity).a(n.class)).f306336d = true;
        xe2.f fVar = (xe2.f) n0.c(xe2.f.class);
        WxRecyclerView wxRecyclerView = this.f210910e;
        Context context = wxRecyclerView.getContext();
        o.f(context, "getContext(...)");
        fVar.da(context, new Intent());
        Context context2 = wxRecyclerView.getContext();
        o.f(context2, "getContext(...)");
        o.d(strC);
        FinderItem feedObject = cVar.getFeedObject();
        int i17 = g1.f308956d;
        sq2.k.b(context2, strC, feedObject, j17, false, UR_6075.UR_BC6E());
        ((kq1.a) ((v) n0.c(v.class))).Qb("view_clk", null, c1.j(new l("view_id", "watch_later_card"), new l("finder_context_id", strC), new l("comment_scene", Integer.valueOf(((al2) ((oh5.n) kVar.f210921e).getValue()).getInteger(5))), new l("feed_id", ah0.v.t(j5Var.getItemId())), new l("session_buffer", ((cf2.c) j5Var).getFeedObject().getFeedObject().getSessionBuffer())), 1, true);
        kVar.f210926m = true;
    }
}
