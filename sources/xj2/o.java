package xj2;

import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.live.plugin.ka;
import com.tencent.mm.plugin.finder.live.view.FinderLiveShadeView;
import com.tencent.mm.plugin.finder.replay.FinderLiveThumbPlayerProxy;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.LinkedList;
import java.util.List;
import md2.k4;
import oe2.p4;
import oe2.s4;
import org.json.JSONObject;
import wq4.ps;
import wq4.q04;
import wq4.uz1;
import wq4.vz1;
import xm2.ha;
import zd2.d4;

/* loaded from: classes3.dex */
public final class o extends l1 {

    /* renamed from: d */
    public final di5.p f424201d;

    /* renamed from: e */
    public bk2.u1 f424202e;

    /* renamed from: f */
    public ka2.w f424203f;

    /* renamed from: g */
    public bk2.y1 f424204g;

    /* renamed from: h */
    public boolean f424205h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AppCompatActivity context, di5.p playerGenerator) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(playerGenerator, "playerGenerator");
        this.f424201d = playerGenerator;
    }

    public void e(boolean z16, boolean z17) {
        p4 p4Var;
        ek2.a0 a0Var;
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy;
        ek2.a0 a0Var2;
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy2;
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy3;
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy4;
        ha f118002p;
        s4 s4Var;
        q04 q04VarE;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = this.f424186c;
        if (k0Var != null) {
            bk2.u1 u1Var = (bk2.u1) k0Var.getPlugin(bk2.u1.class);
            if (u1Var == null) {
                View viewFindViewById = k0Var.findViewById(R.id.fh8);
                kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                LinkedList linkedList = new LinkedList();
                linkedList.add(Integer.valueOf(R.id.enr));
                u1Var = new bk2.u1((ViewGroup) viewFindViewById, linkedList, k0Var);
            }
            this.f424202e = u1Var;
            if (((ka) k0Var.getPlugin(ka.class)) == null) {
                View viewFindViewById2 = k0Var.findViewById(R.id.enr);
                kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
                new ka((ViewGroup) viewFindViewById2, k0Var);
            }
            ka2.w wVar = (ka2.w) k0Var.getPlugin(ka2.w.class);
            if (wVar == null) {
                View viewFindViewById3 = k0Var.findViewById(R.id.f_t);
                kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
                View viewFindViewById4 = k0Var.findViewById(R.id.fl0);
                kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
                wVar = new ka2.w((ViewGroup) viewFindViewById3, k0Var, (FinderLiveShadeView) viewFindViewById4, (ViewGroup) k0Var.findViewById(R.id.f_x));
            }
            this.f424203f = wVar;
            bk2.y1 y1Var = (bk2.y1) k0Var.getPlugin(bk2.y1.class);
            if (y1Var == null) {
                View viewFindViewById5 = k0Var.findViewById(R.id.fkb);
                kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
                y1Var = new bk2.y1((ViewGroup) viewFindViewById5, k0Var);
            }
            this.f424204g = y1Var;
            if (((bk2.b) k0Var.getPlugin(bk2.b.class)) == null) {
                View viewFindViewById6 = k0Var.findViewById(R.id.ly8);
                kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
                new bk2.b((ViewGroup) viewFindViewById6, k0Var);
            }
            ah0.v.V(new n(k0Var));
        }
        bk2.u1 u1Var2 = this.f424202e;
        if (u1Var2 != null) {
            oh5.l lVar = (oh5.l) new m(this).invoke(Long.valueOf(((dk2.j) u1Var2.P0(dk2.j.class)).B3()), u1Var2.f16795q);
            int iHashCode = ((ek2.a0) lVar.f319907d).hashCode();
            ek2.a0 a0Var3 = u1Var2.f16795q;
            int iHashCode2 = a0Var3 != null ? a0Var3.hashCode() : 0;
            ViewGroup parent = u1Var2.f3734d;
            if (iHashCode != iHashCode2) {
                try {
                    if (parent.getChildCount() == 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayerPlugin", "remove child empty!", null);
                    } else {
                        List list = u1Var2.f16794p;
                        if (list == null || list.isEmpty()) {
                            parent.removeAllViews();
                            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayerPlugin", "remove all child!", null);
                        } else {
                            LinkedList<View> linkedList2 = new LinkedList();
                            int childCount = parent.getChildCount();
                            for (int i16 = 0; i16 < childCount; i16++) {
                                View childAt = parent.getChildAt(i16);
                                if (!list.contains(Integer.valueOf(childAt.getId()))) {
                                    linkedList2.add(childAt);
                                }
                            }
                            for (View view : linkedList2) {
                                parent.removeView(view);
                                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayerPlugin", "remove child " + view.getId() + '(' + view.hashCode() + ')', null);
                            }
                        }
                    }
                } catch (Exception e16) {
                    j42.c.a(e16, "FinderLiveReplayerPlugin-removeChild");
                }
            }
            u1Var2.f16795q = (ek2.a0) lVar.f319907d;
            StringBuilder sb6 = new StringBuilder("activate playerWidget:");
            ek2.a0 a0Var4 = u1Var2.f16795q;
            sb6.append(a0Var4 != null ? a0Var4.hashCode() : 0);
            sb6.append(",player:");
            ek2.a0 a0Var5 = u1Var2.f16795q;
            FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy5 = a0Var5 != null ? a0Var5.f221889a : null;
            sb6.append(finderLiveThumbPlayerProxy5 != null ? finderLiveThumbPlayerProxy5.hashCode() : 0);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayerPlugin", sb6.toString(), null);
            if (((Boolean) lVar.f319908e).booleanValue()) {
                ek2.a0 a0Var6 = u1Var2.f16795q;
                Size size = (a0Var6 == null || (finderLiveThumbPlayerProxy4 = a0Var6.f221889a) == null || (f118002p = finderLiveThumbPlayerProxy4.getF118002p()) == null || (s4Var = f118002p.f424939e) == null || (q04VarE = s4Var.e()) == null) ? new Size(0, 0) : cl2.z.g(q04VarE, true);
                com.tencent.mm.pluginsdk.ui.k1 k1Var = ((!((zd2.v0) u1Var2.P0(zd2.v0.class)).M6() || size.getWidth() < size.getHeight() || size.getHeight() <= 0) && !((dk2.j) u1Var2.P0(dk2.j.class)).f212127p) ? com.tencent.mm.pluginsdk.ui.k1.COVER : com.tencent.mm.pluginsdk.ui.k1.CONTAIN;
                ek2.a0 a0Var7 = u1Var2.f16795q;
                if (a0Var7 != null) {
                    a0Var7.c(parent, size, k1Var, false);
                }
                u1Var2.s1();
                ek2.a0 a0Var8 = u1Var2.f16795q;
                if (a0Var8 != null && (finderLiveThumbPlayerProxy3 = a0Var8.f221889a) != null) {
                    finderLiveThumbPlayerProxy3.postDelayed(new bk2.p1(finderLiveThumbPlayerProxy3, u1Var2), 100L);
                }
            } else {
                ek2.a0 a0Var9 = u1Var2.f16795q;
                if (a0Var9 != null) {
                    kotlin.jvm.internal.o.g(parent, "parent");
                    StringBuilder sb7 = new StringBuilder("attachToParentAsFirst ");
                    sb7.append(a0Var9.hashCode());
                    sb7.append(" playerView:");
                    FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy6 = a0Var9.f221889a;
                    sb7.append(finderLiveThumbPlayerProxy6.hashCode());
                    sb7.append(",parent:");
                    sb7.append(parent.hashCode());
                    sb7.append(",childCount:");
                    sb7.append(parent.getChildCount());
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayerWidget", sb7.toString(), null);
                    if (parent.indexOfChild(finderLiveThumbPlayerProxy6) == -1) {
                        parent.addView(finderLiveThumbPlayerProxy6, 0);
                    }
                }
            }
        }
        ka2.w wVar2 = this.f424203f;
        if (wVar2 != null) {
            wVar2.x1().q();
        }
        qd2.a aVar = qd2.a.f335566a;
        if (z17) {
            bk2.u1 u1Var3 = this.f424202e;
            if (u1Var3 != null && (a0Var2 = u1Var3.f16795q) != null && (finderLiveThumbPlayerProxy2 = a0Var2.f221889a) != null) {
                finderLiveThumbPlayerProxy2.setLoop(true);
            }
            ps psVar = (ps) k4.f304092a.W0(2, ((dk2.j) c(dk2.j.class)).C3(), ((v4) bv4.n0.c(v4.class)).ld().G0(((dk2.j) c(dk2.j.class)).C3().getLong(0))).f319908e;
            if (psVar != null) {
                n1 n1Var = n1.f424198a;
                uz1 uz1Var = (uz1) ((dk2.j) c(dk2.j.class)).C3().getCustom(44);
                String strD = n1Var.d(uz1Var != null ? (vz1) uz1Var.getCustom(5) : null, psVar);
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayBaseUIC", "ReplayTransition0:createVideoData replayTransitionId:" + strD + ",url:" + psVar.f407593e, null);
                bk2.y1 y1Var2 = this.f424204g;
                if (y1Var2 != null) {
                    y1Var2.K0(8);
                }
                String url = psVar.f407593e;
                kotlin.jvm.internal.o.f(url, "url");
                p4Var = n1Var.a(url, strD);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("FinderLiveReplayBaseUIC", "ReplayTransition0:createVideoData but cdnInfo is null!", null);
                String strI = qd2.a.i(aVar, ((dk2.j) c(dk2.j.class)).C3(), "FinderLiveReplayBaseUIC-activate", false, 2, null);
                q04 q04Var = new q04();
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                q04Var.set(0, strI);
                q04Var.set(9, rj.k.e(q04Var.getString(0)));
                p4Var = new p4(q04Var, f40.f119623g, "xV0", 0, 0, null, false, null, 248, null);
            }
        } else {
            bk2.u1 u1Var4 = this.f424202e;
            if (u1Var4 != null && (a0Var = u1Var4.f16795q) != null && (finderLiveThumbPlayerProxy = a0Var.f221889a) != null) {
                finderLiveThumbPlayerProxy.setAlpha(1.0f);
                finderLiveThumbPlayerProxy.setLoop(false);
            }
            String strI2 = qd2.a.i(aVar, ((dk2.j) c(dk2.j.class)).C3(), "MMFinder.LiveReplaySlice", false, 2, null);
            q04 q04Var2 = new q04();
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            q04Var2.set(0, strI2);
            q04Var2.set(9, rj.k.e(q04Var2.getString(0)));
            p4Var = new p4(q04Var2, f40.f119623g, "xV0", 0, 0, null, false, null, 248, null);
        }
        i(((dk2.j) c(dk2.j.class)).f212128q, p4Var, false, z16, 1);
    }

    public void f() {
        ka kaVar;
        bk2.u1 u1Var = this.f424202e;
        if (u1Var != null) {
            u1Var.w1();
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = this.f424186c;
        if (k0Var != null && (kaVar = (ka) k0Var.getPlugin(ka.class)) != null) {
            kaVar.v1();
        }
        h62.y yVar = (h62.y) c(h62.y.class);
        yVar.B3(false);
        yVar.C3(false);
    }

    public void g(com.tencent.mm.plugin.finder.live.view.k0 baseRouter) {
        kotlin.jvm.internal.o.g(baseRouter, "baseRouter");
        tb2.e buContext = baseRouter.getBuContext();
        kotlin.jvm.internal.o.g(buContext, "<set-?>");
        this.f389186a = buContext;
        this.f424186c = baseRouter;
        AppCompatActivity appCompatActivity = this.f424185b;
        boolean booleanExtra = appCompatActivity.getIntent().getBooleanExtra("LAUNCH_WITH_ANIM", false);
        appCompatActivity.getIntent().removeExtra("LAUNCH_WITH_ANIM");
        if (booleanExtra) {
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = this.f424186c;
            if (k0Var == null) {
                return;
            }
            k0Var.setAlpha(0.0f);
            return;
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = this.f424186c;
        if (k0Var2 == null) {
            return;
        }
        k0Var2.setAlpha(1.0f);
    }

    public final void h(int i16, int i17) {
        if (((zd2.v0) c(zd2.v0.class)).O4()) {
            return;
        }
        ((d4) c(d4.class)).f443706s.clear();
        ((d4) c(d4.class)).f443714w.clear();
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = this.f424186c;
        if (k0Var != null) {
            aj0.c.e(k0Var, aj0.b.A3, null, 2, null);
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = this.f424186c;
        if (k0Var2 != null) {
            com.tencent.mm.plugin.finder.live.view.k0.notifySEIMicUserChange$default(k0Var2, new JSONObject(), new JSONObject(), new JSONObject(), false, null, 24, null);
        }
        k1.t(k1.f424159r.a(), 3, new JSONObject(), new JSONObject(), new JSONObject(), false, 16, null);
    }

    public final void i(int i16, p4 data, boolean z16, boolean z17, int i17) {
        ek2.a0 a0Var;
        kotlin.jvm.internal.o.g(data, "data");
        StringBuilder sb6 = new StringBuilder("#replay_data#:startPlay url:");
        q04 q04Var = data.f319079e;
        sb6.append(q04Var.getString(0));
        sb6.append(" source:");
        sb6.append(i17);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayBaseUIC", sb6.toString(), null);
        String string = q04Var.getString(0);
        if (string == null || string.length() == 0) {
            k4.f304092a.e3(this.f424185b, "startPlay but url is empty!");
        }
        bk2.u1 u1Var = this.f424202e;
        if (u1Var != null) {
            uz1 uz1Var = (uz1) ((dk2.j) c(dk2.j.class)).C3().getCustom(44);
            String string2 = uz1Var != null ? uz1Var.getString(11) : null;
            if (string2 == null) {
                string2 = "";
            }
            FeedData feedData = new FeedData();
            feedData.setPosition(((dk2.j) c(dk2.j.class)).A);
            FinderObjectDesc finderObjectDesc = ((zd2.x0) c(zd2.x0.class)).f444320t;
            String description = finderObjectDesc != null ? finderObjectDesc.getDescription() : null;
            if (description == null) {
                description = "replay-" + feedData.hashCode();
            }
            feedData.setDescription(description);
            FinderObject finderObject = ((zd2.v0) c(zd2.v0.class)).f444180m;
            String nickname = finderObject != null ? finderObject.getNickname() : null;
            feedData.setNickName(nickname != null ? nickname : "");
            StringBuilder sb7 = new StringBuilder("bindMediaInfo:pos:");
            sb7.append(feedData.getPosition());
            sb7.append(",desc:");
            sb7.append(feedData.getDescription());
            sb7.append(",nickname:");
            sb7.append(feedData.getNickName());
            sb7.append(",player:");
            ek2.a0 a0Var2 = u1Var.f16795q;
            sb7.append(a0Var2 != null ? a0Var2.hashCode() : 0);
            sb7.append(",fromFloat:");
            sb7.append(z17);
            sb7.append(", isPlaying:");
            sb7.append(u1Var.t1());
            sb7.append('!');
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayerPlugin", sb7.toString(), null);
            if (!z17 && (a0Var = u1Var.f16795q) != null) {
                a0Var.a(data, string2, z16, feedData);
            }
        }
        bk2.u1 u1Var2 = this.f424202e;
        if (u1Var2 != null) {
            u1Var2.u1(Integer.valueOf(i16), z17);
        }
    }
}
