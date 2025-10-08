package d32;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.feed.j1;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.ui.BizProfileTimelineUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.u5;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.vas.VASActivity;
import dz0.m7;
import dz0.w6;
import fk2.f3;
import fk2.i0;
import h90.z0;
import i90.u0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import md2.j4;
import org.json.JSONException;
import pp2.d7;
import pp2.eb;
import pp2.f5;
import s00.x0;
import s65.a1;
import s65.q3;
import sf2.j5;
import wq4.al2;
import wq4.jp1;
import x52.nl;
import yc2.m1;
import yp3.k0;

/* loaded from: classes2.dex */
public abstract class g extends j1 {

    /* renamed from: v */
    public final String f207760v;

    /* renamed from: w */
    public final int f207761w;

    /* renamed from: x */
    public final boolean f207762x;

    /* renamed from: y */
    public final jd0 f207763y;

    /* JADX WARN: Illegal instructions before constructor call */
    public g(String bizName, MMActivity context, int i16, int i17, boolean z16, int i18, kotlin.jvm.internal.i iVar) {
        boolean z17 = (i18 & 16) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(context, "context");
        super(context, i16, i17, z17, 0, false, 48, null);
        this.f207760v = bizName;
        this.f207761w = 7;
        boolean zB = j45.t.b(context);
        this.f207762x = zB;
        this.f207763y = new com.tencent.mm.plugin.finder.profile.h(context, false, 0, zB, true);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void C(s0 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        try {
            int iX = i16 - j().X();
            if (iX < 0 || iX >= u().f103191e.getSize()) {
                return;
            }
            j5 j5Var = (j5) u().f103191e.getDataListJustForAdapter().get(iX);
            if ((j5Var instanceof BaseFinderFeed) && j4.f304079a.C((BaseFinderFeed) j5Var)) {
                View itemView = holder.itemView;
                kotlin.jvm.internal.o.f(itemView, "itemView");
                a1.h(itemView, new c(j5Var, this));
                ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).pe(holder.itemView, "profile_live_room_card");
                ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).ae(holder.itemView, 40, 26236);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                jp1 liveInfo = ((BaseFinderFeed) j5Var).getFeedObject().getLiveInfo();
                if (liveInfo != null) {
                    linkedHashMap.put("live_id", ah0.v.t(liveInfo.getLong(0)));
                }
                linkedHashMap.put("feed_id", ah0.v.t(((BaseFinderFeed) j5Var).getFeedObject().getFeedObject().getId()));
                String username = ((BaseFinderFeed) j5Var).getFeedObject().getFeedObject().getUsername();
                if (username == null) {
                    username = "";
                }
                linkedHashMap.put("finder_username", username);
                m1 m1Var = m1.f434097d;
                linkedHashMap.put("comment_scene", "temp_5");
                linkedHashMap.put("session_buffer", "");
                ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Xd(holder.itemView, linkedHashMap);
                ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).da(holder.itemView, new d(this, j5Var));
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void D(c2 adapter, View view, int i16) throws JSONException {
        boolean z16;
        int iX;
        Activity parentActivity;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z17 = false;
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (!z16 && (iX = i16 - ((c75.n0) adapter).X()) >= 0 && iX < u().f103191e.getSize()) {
            j5 j5Var = (j5) u().f103191e.getDataListJustForAdapter().get(iX);
            if (j5Var instanceof BaseFinderFeed) {
                int iIntValue = ((Number) a20.f118939a.P().p()).intValue();
                MMActivity context = this.f101159d;
                if (iIntValue == 1) {
                    VASActivity vASActivity = context instanceof VASActivity ? (VASActivity) context : null;
                    if (vASActivity != null && (parentActivity = vASActivity.getParentActivity()) != null && this.f207762x && (parentActivity instanceof BizProfileTimelineUI)) {
                        AppCompatActivity appCompatActivity = (AppCompatActivity) parentActivity;
                        u5 u5Var = (u5) d05.z.f207384a.a(appCompatActivity).e(u5.class);
                        if (u5Var != null) {
                            u5Var.B3();
                        }
                        u5 u5Var2 = (u5) d05.z.f207384a.a(appCompatActivity).e(u5.class);
                        if (u5Var2 != null) {
                            u5Var2.D3(j5Var);
                            return;
                        }
                        return;
                    }
                }
                StringBuilder sb6 = new StringBuilder("onClick ");
                sb6.append(iX);
                sb6.append(" id:");
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                sb6.append(baseFinderFeed.getFeedObject().getId());
                sb6.append(", pos:");
                sb6.append(iX);
                m2.j("Finder.FinderBizProfileContract", sb6.toString(), null);
                boolean zXd = ((v4) ((x0) n0.c(x0.class))).Xd();
                if (((Number) nl.f420402a.c().p()).intValue() == 1 && !zXd) {
                    z17 = true;
                }
                if (j4.f304079a.C(baseFinderFeed) && !z17) {
                    ((m7) ((d7) n0.c(d7.class))).da(new eb(baseFinderFeed.getFeedObject().getUserName(), baseFinderFeed.getFeedObject().getId(), baseFinderFeed.getFeedObject().getObjectNonceId(), baseFinderFeed.getFeedObject().getLiveInfo(), baseFinderFeed.c0(), baseFinderFeed.getFeedObject().getNickName(), (ImageView) view.findViewById(R.id.fz0), null, 128, null), baseFinderFeed.getItemId(), view, up2.a.f374654e, new b(this, baseFinderFeed, i16, view, SystemClock.elapsedRealtime()));
                    return;
                }
                Intent intent = new Intent();
                intent.putExtra("KEY_BIZ_USERNAME", this.f207760v);
                BaseFeedLoader.saveCache$default(u().f103191e, intent, iX, null, 4, null);
                FinderObject feedObject = baseFinderFeed.getFeedObject().getFeedObject();
                int i17 = ((w6) n0.c(w6.class)).Qd().I;
                m2.j("Finder.FinderBizProfileContract", "startPreloadVideo onGridItemClick feedId:" + ah0.v.t(feedObject.getId()) + " return for disable", null);
                intent.putExtra("KEY_REQUEST_BACK_DATA", z22.x.e(intent, view, 0L, false, true, z22.u.f441242d.sa(getRecyclerView(), baseFinderFeed.getFeedObject().getId(), u().f103191e.getDataListJustForAdapter(), new f(this)), 6, null));
                if (((w6) ((f5) n0.c(f5.class))).ef()) {
                    u0 u0Var = (u0) n0.c(u0.class);
                    MMActivity mMActivity = this.f101159d;
                    e eVar = new e(this, intent, j5Var);
                    ((z0) u0Var).getClass();
                    k0.h(mMActivity, 34359738368L, null, eVar, 3);
                    return;
                }
                ((j0) n0.c(j0.class)).ya(context, intent, 10010);
                kotlin.jvm.internal.o.g(context, "context");
                jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
                if (jzVar != null) {
                    al2 al2VarJ3 = jzVar.J3();
                    bv4.m mVarC = n0.c(f3.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    f3.vb((f3) mVarC, al2VarJ3, j5Var.getItemId(), this.f101166n.getRecyclerView(), 0, null, 0L, null, 120, null);
                    i0.f230361a.b(al2VarJ3, j5Var, 18);
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void F() {
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f101159d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public jd0 l() {
        return this.f207763y;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void n(ArrayList data) {
        kotlin.jvm.internal.o.g(data, "data");
        super.n(data);
        this.f101166n.setEnableRefresh(false);
        this.f101166n.setSuperNestedScroll(true);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public String o(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View p() {
        View viewG = g(R.id.dg3);
        if (viewG instanceof View) {
            return viewG;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View r() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public androidx.recyclerview.widget.m2 s() {
        return this.f207763y.c();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public RecyclerView.LayoutManager t(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return this.f207763y.d(context);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public CharSequence w(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }
}
