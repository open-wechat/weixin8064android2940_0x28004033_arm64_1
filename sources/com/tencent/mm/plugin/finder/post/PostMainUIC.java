package com.tencent.mm.plugin.finder.post;

import ah0.v;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import b32.k1;
import b32.s1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.PostJumpInfoEvent;
import com.tencent.mm.autogen.mmdata.rpt.FinderModifyStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderPageExposeStruct;
import com.tencent.mm.autogen.mmdata.rpt.VideoCompositionPerformanceStruct;
import com.tencent.mm.cache.ArtistCacheManager;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.modelbiz.WXChannelShareVideo;
import com.tencent.mm.plugin.finder.assist.l9;
import com.tencent.mm.plugin.finder.assist.n5;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderExtendReadingView;
import com.tencent.mm.plugin.finder.view.FinderJumperView;
import com.tencent.mm.plugin.finder.view.FinderPostFooter;
import com.tencent.mm.plugin.finder.view.FinderPostTextModifyView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.pluginsdk.model.app.m;
import com.tencent.mm.pluginsdk.model.app.w;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.MiniAppInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.nc;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.tools.ub;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.dialog.r3;
import cs.c;
import d05.z;
import di5.l;
import dz0.w6;
import fk2.f3;
import fk2.k2;
import fk2.x1;
import gf5.yk;
import hf2.a0;
import hp2.e;
import hp2.o;
import hp2.p0;
import hp2.q0;
import hp2.t;
import im2.u0;
import iw1.d0;
import iw1.e0;
import iw1.f0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import jb0.u;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.g0;
import oh5.g;
import oh5.h;
import oh5.i;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.p8;
import q12.b;
import rj2.p;
import tw4.e1;
import tw4.u7;
import vi2.a4;
import vi2.a5;
import vi2.b3;
import vi2.b4;
import vi2.c2;
import vi2.c4;
import vi2.d3;
import vi2.d4;
import vi2.e4;
import vi2.f;
import vi2.f4;
import vi2.g1;
import vi2.g3;
import vi2.g4;
import vi2.h1;
import vi2.h3;
import vi2.i3;
import vi2.j3;
import vi2.k3;
import vi2.k4;
import vi2.l4;
import vi2.m4;
import vi2.n3;
import vi2.n4;
import vi2.o3;
import vi2.p2;
import vi2.p4;
import vi2.q;
import vi2.q2;
import vi2.r;
import vi2.s;
import vi2.s2;
import vi2.t2;
import vi2.w2;
import vi2.x2;
import vi2.x3;
import vi2.y2;
import vi2.y3;
import wk5.i0;
import wm2.a;
import wm2.c0;
import wm2.m0;
import wm2.n;
import wm2.x0;
import wm2.y0;
import wq4.al2;
import wq4.q04;
import wq4.vt2;
import zl2.j0;

/* loaded from: classes2.dex */
public final class PostMainUIC extends UIComponent implements w3, u0, k1 {
    public final g A;
    public final g B;
    public z3 C;
    public o D;
    public long E;
    public int F;
    public int G;
    public long H;
    public boolean I;

    /* renamed from: J */
    public int f115606J;
    public final ArrayList K;
    public final g L;
    public final g M;
    public final g N;
    public final g P;
    public final g Q;
    public int R;
    public final g S;
    public boolean T;
    public final boolean[] U;
    public boolean V;
    public final View.OnLayoutChangeListener W;
    public final View.OnLayoutChangeListener X;
    public final JSONObject Y;
    public final PostMainUIC$jumpInfoEventListener$1 Z;

    /* renamed from: d */
    public String f115607d;

    /* renamed from: e */
    public s1 f115608e;

    /* renamed from: f */
    public ViewGroup f115609f;

    /* renamed from: g */
    public ScrollView f115610g;

    /* renamed from: h */
    public View f115611h;

    /* renamed from: i */
    public View f115612i;

    /* renamed from: m */
    public View f115613m;

    /* renamed from: n */
    public r3 f115614n;

    /* renamed from: o */
    public boolean f115615o;

    /* renamed from: p */
    public e f115616p;

    /* renamed from: q */
    public n f115617q;

    /* renamed from: r */
    public y0 f115618r;

    /* renamed from: s */
    public a f115619s;

    /* renamed from: t */
    public m0 f115620t;

    /* renamed from: u */
    public c0 f115621u;

    /* renamed from: v */
    public final g f115622v;

    /* renamed from: w */
    public final g f115623w;

    /* renamed from: x */
    public final g f115624x;

    /* renamed from: y */
    public final g f115625y;

    /* renamed from: z */
    public final g f115626z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.tencent.mm.plugin.finder.post.PostMainUIC$jumpInfoEventListener$1] */
    public PostMainUIC(final AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f115607d = "";
        this.f115622v = h.a(new d4(activity));
        this.f115623w = h.a(new d3(activity));
        this.f115624x = h.a(new q2(activity));
        this.f115625y = h.a(new s2(activity));
        this.f115626z = h.a(new f4(activity));
        this.A = h.a(new l4(activity));
        this.B = h.a(new o3(activity));
        this.G = -1;
        this.K = new ArrayList();
        this.L = h.a(new c4(activity));
        this.M = h.a(new n4(this));
        this.N = h.a(new m4(this));
        this.P = h.a(new vi2.w3(this));
        this.Q = h.a(new k3(this));
        this.S = h.b(i.f319905f, y3.f382450d);
        this.U = new boolean[]{false};
        this.W = new h3(this);
        this.X = new g4(this);
        this.Y = new JSONObject();
        final b0 b0Var = b0.f50648d;
        this.Z = new IListener<PostJumpInfoEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.post.PostMainUIC$jumpInfoEventListener$1
            {
                this.__eventId = 1627106574;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                PostJumpInfoEvent event = (PostJumpInfoEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                FinderJumpInfo finderJumpInfo = event.f51968g.f213861a;
                if (finderJumpInfo == null) {
                    return false;
                }
                v.V(new x3(this.f115627d, finderJumpInfo, activity));
                return false;
            }
        };
    }

    public static final void B3(PostMainUIC postMainUIC, int i16) {
        Integer num = postMainUIC.N3().f264204e;
        if (num == null || num.intValue() != 2) {
            Integer num2 = postMainUIC.N3().f264204e;
            if (num2 != null && num2.intValue() == 4 && (postMainUIC.f115616p instanceof p0)) {
                k2 k2Var = k2.f230402a;
                Integer num3 = postMainUIC.N3().f264204e;
                int iIntValue = num3 != null ? num3.intValue() : -1;
                e eVar = postMainUIC.f115616p;
                kotlin.jvm.internal.o.e(eVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.widget.post.PostVideoWidget");
                k2Var.D(i16, iIntValue, 0L, ((p0) eVar).s());
            }
        } else if (postMainUIC.f115616p instanceof t) {
            k2 k2Var2 = k2.f230402a;
            Integer num4 = postMainUIC.N3().f264204e;
            int iIntValue2 = num4 != null ? num4.intValue() : -1;
            e eVar2 = postMainUIC.f115616p;
            kotlin.jvm.internal.o.e(eVar2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.widget.post.PostImageWidget");
            k2Var2.D(i16, iIntValue2, ((t) eVar2).f264267s != null ? r9.size() : 0, 0L);
        }
        k2.f230402a.F("andr_Post_Page_Delete", null);
    }

    public static final void C3(PostMainUIC postMainUIC, yk modifyRet) {
        FinderItem finderItemK = postMainUIC.N3().k();
        if (finderItemK == null) {
            return;
        }
        String strG3 = postMainUIC.f4().G3();
        String strN3 = postMainUIC.f4().N3();
        String string = postMainUIC.N3().f264202c.getString("VIDEO_COVER_URL");
        JSONObject jSONObject = new JSONObject();
        try {
            Result.Companion companion = Result.INSTANCE;
            jSONObject.put("if_modify_describe", ((strG3 == null || strG3.length() == 0) ? 1 : 0) ^ 1);
            jSONObject.put("if_modify_short_title", (strN3.length() == 0 ? 1 : 0) ^ 1);
            Result.m311constructorimpl(jSONObject.put("if_modify_cover", ((string == null || string.length() == 0) ? 1 : 0) ^ 1));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        String string2 = jSONObject.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        kotlin.jvm.internal.o.g(modifyRet, "modifyRet");
        FinderModifyStruct finderModifyStruct = new FinderModifyStruct();
        finderModifyStruct.f54581d = finderModifyStruct.b("feed_id", v.t(finderItemK.getId()), true);
        finderModifyStruct.f54582e = finderModifyStruct.b("feed_modify_info", i0.r(string2, ",", ";", false), true);
        int i16 = modifyRet.f246413d;
        finderModifyStruct.f54583f = i16;
        m2.j("FinderModifyFeedHelper", "[reportModFeed] feedId:" + finderModifyStruct.f54581d + " modifyRet:" + i16 + " feedModifyInfo:" + string2, null);
        finderModifyStruct.k();
    }

    public final void D3(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        ((c) ((ds.i0) n0.c(ds.i0.class))).getClass();
        m mVarG = w.g(appId);
        if (mVarG == null) {
            m2.j("Finder.FinderPostUI", "can not find app info", null);
            return;
        }
        Bundle bundle = new Bundle();
        m2.j("Finder.FinderPostUI", "Finder share video backToApp: %s", appId);
        WXChannelShareVideo.Resp resp = new WXChannelShareVideo.Resp();
        resp.errCode = 0;
        resp.extMsg = "{}";
        resp.openId = mVarG.field_openId;
        resp.toBundle(bundle);
        MMessageActV2.Args args = new MMessageActV2.Args();
        args.targetPkgName = mVarG.field_packageName;
        args.bundle = bundle;
        args.flags = 268435456;
        com.tencent.mm.pluginsdk.model.app.k1.g(bundle);
        com.tencent.mm.pluginsdk.model.app.k1.h(bundle);
        MMessageActV2.send(a3.f181960a, args);
    }

    public final void E3(View view, boolean z16) {
        Point point = new Point();
        getActivity().getWindowManager().getDefaultDisplay().getSize(point);
        int[] iArr = new int[2];
        if (view == null) {
            if (f4().J3().hasFocus()) {
                view = this.f115612i;
                if (view == null) {
                    kotlin.jvm.internal.o.o("edtContainer");
                    throw null;
                }
            } else {
                view = this.f115613m;
                if (view == null) {
                    kotlin.jvm.internal.o.o("shortTitleContainer");
                    throw null;
                }
            }
        }
        view.getLocationInWindow(iArr);
        View viewL3 = f4().L3();
        int height = (point.y - viewL3.getHeight()) - getResources().getDimensionPixelSize(R.dimen.cn);
        int i16 = iArr[1];
        View view2 = this.f115612i;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("edtContainer");
            throw null;
        }
        int height2 = i16 + view2.getHeight();
        m2.j("Finder.FinderPostUI", "window.y " + point.y + " footer.height " + viewL3.getHeight() + " bottom " + height2 + ", maxBottom " + height + ' ', null);
        View view3 = this.f115611h;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("bottomSpace");
            throw null;
        }
        m4(view3.getHeight() + (height2 - height));
        if (z16) {
            return;
        }
        View view4 = this.f115611h;
        if (view4 != null) {
            view4.post(new w2(this, height2, height));
        } else {
            kotlin.jvm.internal.o.o("bottomSpace");
            throw null;
        }
    }

    public final void F3() {
        boolean z16 = true;
        if (c4()) {
            WeButton weButtonP3 = P3();
            FinderPostTextModifyView finderPostTextModifyView = f4().G;
            if (!((finderPostTextModifyView == null || finderPostTextModifyView.f123603h.getVisibility() == 0) ? false : !finderPostTextModifyView.f123612t.isEmpty())) {
                String string = N3().f264202c.getString("VIDEO_COVER_URL");
                if (!(!(string == null || string.length() == 0))) {
                    String string2 = N3().f264202c.getString("VIDEO_SHARE_COVER_URL");
                    if (!(!(string2 == null || string2.length() == 0)) && !h4().f382350v) {
                        z16 = false;
                    }
                }
            }
            weButtonP3.setEnabled(z16);
            return;
        }
        if (this.f115617q == null) {
            kotlin.jvm.internal.o.o("extendLinkWidget");
            throw null;
        }
        if (!r0.f393633n.isVerifyState) {
            vi2.u0 u0VarF4 = f4();
            if (!u0VarF4.T3() && u0VarF4.f382407s && u0VarF4.f382408t) {
                if (this.f115616p != null) {
                    P3().setEnabled(true);
                    return;
                } else {
                    P3().setEnabled(false);
                    return;
                }
            }
        }
        P3().setEnabled(false);
    }

    public final void G3() {
        m2.j("Finder.FinderPostUI", "check post time " + this.F, null);
        int i16 = this.F;
        if (i16 >= 10) {
            m2.s("Finder.FinderPostUI", "check post data ready exceed MAX times!", null);
            Y3();
            Toast.makeText(getActivity(), R.string.ex3, 0).show();
            this.F = 0;
            return;
        }
        this.F = i16 + 1;
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_finder_post_check_file_exist, true);
        m2.j("Finder.FinderPostUI", "xCheck :" + zNa, null);
        e eVar = this.f115616p;
        if (!(eVar != null && eVar.c()) && zNa) {
            u7.makeText(getContext(), R.string.evn, 0).show();
            Y3();
            if (this.f115615o) {
                return;
            }
            VideoCompositionPerformanceStruct videoCompositionPerformanceStruct = new VideoCompositionPerformanceStruct();
            videoCompositionPerformanceStruct.f58664z = 0L;
            videoCompositionPerformanceStruct.k();
            this.f115615o = true;
            return;
        }
        q0 q0VarR3 = R3();
        if (q0VarR3 == null || !q0VarR3.f264241a) {
            m2.j("Finder.FinderPostUI", "not ready to post", null);
            com.tencent.mm.sdk.platformtools.x3.i(new y2(this), 500L);
            return;
        }
        g0 g0Var = new g0();
        m0 m0Var = this.f115620t;
        if (m0Var == null) {
            kotlin.jvm.internal.o.o("postOriginWidget");
            throw null;
        }
        long j16 = m0Var.f393623e.f123560e.f197967x ? 1L : 0L;
        g0Var.f292780d = j16;
        if (this.I) {
            g0Var.f292780d = j16 | 2;
        }
        q0VarR3.f264249i = O3().c();
        k2 k2Var = k2.f230402a;
        k2Var.P(f4().Q3().b().f271713b, f4().Q3().b().f271715d, f4().Q3().b().f271716e);
        m0 m0Var2 = this.f115620t;
        if (m0Var2 == null) {
            kotlin.jvm.internal.o.o("postOriginWidget");
            throw null;
        }
        String strA = m0Var2.a();
        FinderFeedReportObject finderFeedReportObject = k2.f230403b;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setOriginalPostInfo(strA);
        }
        k2.v(k2Var, "FirstToPostAction", "PostPage", null, 0, 0L, 28, null);
        k2Var.F("andr_Post_Page_Real_Post", null);
        y0 y0Var = this.f115618r;
        if (y0Var == null) {
            kotlin.jvm.internal.o.o("newsWidget");
            throw null;
        }
        b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(y0Var.f393670d), false, 2, null);
        if ((((bVarT != null ? bVarT.field_extFlag : 0) & 8192) != 0) && y0Var.f393672f.a()) {
            N3().f264202c.putInt("KEY_POST_OBJECT_TYPE", 1);
        } else {
            N3().f264202c.putInt("KEY_POST_OBJECT_TYPE", 0);
        }
        if (this.I) {
            a0.E = 0;
        }
        v.J(null, new x2(this, q0VarR3, g0Var));
    }

    public final void I3(String str, boolean z16, di5.a aVar) throws Resources.NotFoundException {
        l4(str);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((j0) z.f207384a.a(activity).a(j0.class)).C3(new l9(f4().G3(), null, f4().N3(), false, z16, 10, null), new b3(this, aVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:384:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x04ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void J3() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 2465
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.post.PostMainUIC.J3():void");
    }

    public final void K3(Intent intent) {
        ArrayList arrayList;
        if (intent != null) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            c1 c1VarA = z.f207384a.a(activity).a(h1.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            h1 h1Var = (h1) c1VarA;
            Serializable serializableExtra = intent.getSerializableExtra("key_activity_jump_info_list");
            List<byte[]> list = serializableExtra instanceof List ? (List) serializableExtra : null;
            if (list != null) {
                arrayList = new ArrayList();
                for (byte[] bArr : list) {
                    FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
                    if (bArr == null) {
                        finderJumpInfo = null;
                    } else {
                        try {
                            finderJumpInfo.parseFrom(bArr);
                        } catch (Exception e16) {
                            m2.m("safeParser", "", e16);
                        }
                    }
                    if (finderJumpInfo != null) {
                        arrayList.add(finderJumpInfo);
                    }
                }
            } else {
                arrayList = null;
            }
            FinderJumpInfo finderJumpInfo2 = arrayList != null ? (FinderJumpInfo) ph5.n0.X(arrayList) : null;
            if (finderJumpInfo2 != null) {
                N3().I = finderJumpInfo2;
                g1 g1VarG4 = g4();
                n nVar = g1VarG4.f382252e;
                if (nVar != null) {
                    Bundle bundle = nVar.f393630h;
                    if (bundle != null) {
                        bundle.remove("post_extend_reading");
                    }
                    Intent intent2 = nVar.f393631i;
                    if (intent2 != null) {
                        intent2.removeExtra("saveExtendReadingLink");
                    }
                    Intent intent3 = nVar.f393631i;
                    if (intent3 != null) {
                        intent3.removeExtra("post_extend_reading");
                    }
                    Intent intent4 = nVar.f393631i;
                    if (intent4 != null) {
                        intent4.removeExtra("post_extend_reading");
                    }
                }
                n nVar2 = g1VarG4.f382252e;
                FinderExtendReadingView finderExtendReadingView = nVar2 != null ? nVar2.f393633n : null;
                if (finderExtendReadingView != null) {
                    finderExtendReadingView.setVisibility(8);
                }
                vm2.j0 j0Var = g1VarG4.G3().f382268f;
                if (j0Var != null) {
                    vm2.b bVar = (vm2.b) j0Var;
                    bVar.f384641f = null;
                    FinderJumperView finderJumperView = bVar.f384640e;
                    finderJumperView.defaultTitle = "";
                    finderJumperView.defaultIconId = 0;
                    finderJumperView.filledIconId = 0;
                    finderJumperView.filledTextColor = true;
                    finderJumperView.defaultIconColor = finderJumperView.f123380d;
                    finderJumperView.filledIconColor = finderJumperView.f123381e;
                    finderJumperView.b();
                    finderJumperView.setVisibility(8);
                }
                h1Var.D3(finderJumpInfo2, true);
            } else if (h1Var.f382266d) {
                N3().I = null;
                h1Var.D3(null, false);
            }
            String stringExtra = intent.getStringExtra("key_activity_post_wording");
            if (stringExtra == null || x8.K0(stringExtra)) {
                return;
            }
            String stringExtra2 = intent.getStringExtra("key_activity_post_wording");
            String string = f4().J3().getText().toString();
            f4().J3().setText(string + stringExtra2);
        }
    }

    @Override // b32.k1
    public void L0(b account) {
        kotlin.jvm.internal.o.g(account, "account");
        b4();
        Iterator it = this.K.iterator();
        while (it.hasNext()) {
            ((k1) it.next()).L0(account);
        }
    }

    public final View L3() {
        return (View) ((oh5.n) this.f115624x).getValue();
    }

    public final LinkedList M3() {
        g1 g1VarG4 = g4();
        LinkedList linkedList = new LinkedList();
        vm2.j0 j0Var = g1VarG4.G3().f382268f;
        FinderJumpInfo finderJumpInfo = j0Var != null ? ((vm2.b) j0Var).f384641f : null;
        if (finderJumpInfo != null) {
            FinderJumpInfo finderJumpInfo2 = finderJumpInfo.getBusiness_type() != 52 ? finderJumpInfo : null;
            if (finderJumpInfo2 != null) {
                linkedList.add(finderJumpInfo2);
            }
        }
        return linkedList;
    }

    public final o N3() {
        o oVar = this.D;
        if (oVar != null) {
            return oVar;
        }
        kotlin.jvm.internal.o.o("postDataManager");
        throw null;
    }

    public final x0 O3() {
        return (x0) ((oh5.n) this.f115622v).getValue();
    }

    public final WeButton P3() {
        return (WeButton) ((oh5.n) this.f115626z).getValue();
    }

    public final TextView Q3() {
        return (TextView) ((oh5.n) this.A).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final hp2.q0 R3() {
        /*
            Method dump skipped, instructions count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.post.PostMainUIC.R3():hp2.q0");
    }

    public final long S3() {
        e eVar = this.f115616p;
        p0 p0Var = eVar instanceof p0 ? (p0) eVar : null;
        if (p0Var != null) {
            return p0Var.s();
        }
        return 0L;
    }

    public final void T3() throws Resources.NotFoundException {
        boolean z16;
        boolean z17;
        if (x8.K0(this.f115607d)) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            z zVar = z.f207384a;
            c1 c1VarA = zVar.a(activity).a(vi2.w.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            vi2.w wVar = (vi2.w) c1VarA;
            if (this.G == 20 && ((Number) ((o32.g) ((oh5.n) a20.G8).getValue()).p()).intValue() == 1) {
                wVar.I3();
            } else {
                AppCompatActivity activity2 = getActivity();
                kotlin.jvm.internal.o.g(activity2, "activity");
                String strB3 = ((a5) zVar.a(activity2).a(a5.class)).B3();
                Intent intent = new Intent();
                if (x8.K0(strB3)) {
                    intent.putExtra("key_create_scene", 4);
                } else {
                    intent.putExtra("key_create_scene", 5);
                }
                intent.putExtra("key_router_to_profile", false);
                intent.putExtra("KEY_POST_ENTERSCENE", N3().U);
                intent.putExtra("KEY_CREATE_SCENE_USER_TYPE", N3().o() ? 7 : 0);
                ((com.tencent.mm.plugin.finder.assist.j0) n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).sb(getActivity(), intent, 20005);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20694, 1);
            }
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            return;
        }
        q12.i iVarO2 = k12.b.f285577e.O2(this.f115607d);
        if (iVarO2 != null && iVarO2.f332223a == 1) {
            u7.g(getContext(), getString(R.string.ev8));
            return;
        }
        s1 s1Var = this.f115608e;
        if (s1Var != null && s1Var.P0()) {
            u7.g(getContext(), getString(R.string.ev9));
            return;
        }
        AppCompatActivity activity3 = getActivity();
        kotlin.jvm.internal.o.g(activity3, "activity");
        c1 c1VarA2 = z.f207384a.a(activity3).a(p4.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        if (((p4) c1VarA2).D3(new n3(this), null)) {
            if (!N3().p()) {
                z17 = true;
                break;
            }
            LinkedList linkedListM3 = M3();
            if (!linkedListM3.isEmpty()) {
                Iterator it = linkedListM3.iterator();
                while (it.hasNext()) {
                    if (((FinderJumpInfo) it.next()).getBusiness_type() == 1) {
                        z17 = true;
                        break;
                    }
                }
            }
            z17 = false;
            if (!z17) {
                u7.m(getActivity(), getActivity().getResources().getString(R.string.exf));
                return;
            }
            if (this.H != 0 && N3().R) {
                FinderItem finderItemG0 = ((w6) n0.c(w6.class)).jd().G0(this.H);
                if (finderItemG0 != null) {
                    ((p) ((w00.e) n0.c(w00.e.class))).getClass();
                    im2.e0.f270956a.q(finderItemG0);
                    l4("");
                    return;
                }
                return;
            }
            if (this.F == 0) {
                p2 p2VarH4 = h4();
                t2 t2Var = new t2(this);
                FinderFeedReportObject finderFeedReportObject = k2.f230403b;
                int enterScene = finderFeedReportObject != null ? finderFeedReportObject.getEnterScene() : 0;
                if (!(enterScene == 63 || enterScene == 64) || p2VarH4.f382339h || p2VarH4.f382338g || p2VarH4.J3()) {
                    t2Var.invoke();
                    return;
                }
                p2VarH4.f382339h = true;
                View viewInflate = ad.b(p2VarH4.getContext()).inflate(R.layout.b60, (ViewGroup) null, false);
                TextView textView = (TextView) viewInflate.findViewById(R.id.fw_);
                if (textView != null) {
                    textView.setText(p2VarH4.getString(R.string.mr_));
                    sj.a(textView);
                }
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.ror);
                if (textView2 != null) {
                    textView2.setText(p2VarH4.getString(R.string.mr9));
                }
                String string = p2VarH4.getContext().getResources().getString(R.string.et5);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                zn2.a aVar = new zn2.a(string, 1, true, new c2(t2Var));
                String string2 = p2VarH4.getContext().getResources().getString(R.string.mr8);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                Button button = zn2.e.f446370a.c(p2VarH4.getContext(), viewInflate, aVar, new zn2.a(string2, 0, false, null), null).f198548t;
                kotlin.jvm.internal.o.f(button, "getBtnLeft(...)");
                sj.a(button);
            }
        }
    }

    public final void U3() throws Resources.NotFoundException {
        String flowId;
        if (c4()) {
            String string = getActivity().getResources().getString(R.string.nfx);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = getActivity().getResources().getString(R.string.ib);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String string3 = getActivity().getResources().getString(R.string.sg);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            e1.C(getActivity(), string, "", string2, string3, true, new a4(this), b4.f382202d, R.color.Red_100);
            return;
        }
        m2.j("Finder.FinderPostUI", "exitAndSave: ", null);
        k2 k2Var = k2.f230402a;
        m0 m0Var = this.f115620t;
        if (m0Var == null) {
            kotlin.jvm.internal.o.o("postOriginWidget");
            throw null;
        }
        String strA = m0Var.a();
        FinderFeedReportObject finderFeedReportObject = k2.f230403b;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setOriginalPostInfo(strA);
        }
        j4((View) ((oh5.n) this.f115625y).getValue(), "post_cancel_icon");
        h4().P3();
        if (x8.K0(this.f115607d) && this.G == 20) {
            e1.C(getActivity(), getString(R.string.evl), "", getString(R.string.evk), getString(R.string.evj), true, null, new k4(this), R.color.cg);
            return;
        }
        if (!x8.K0(this.f115607d)) {
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (((a5) zVar.a((AppCompatActivity) context).a(a5.class)).f382186f == null) {
                k2Var.P(f4().Q3().b().f271713b, f4().Q3().b().f271715d, f4().Q3().b().f271716e);
                String string4 = getString(R.string.f9f);
                if (N3().D > 0) {
                    string4 = getString(R.string.f9g);
                }
                e1.C(getActivity(), string4, "", getString(R.string.f9j), getString(R.string.f9i), true, new i3(this), new j3(this), R.color.cg);
                return;
            }
        }
        k2Var.B(4, null);
        V3(false, 1);
        hk2.b bVar = hk2.b.f262407a;
        FinderFeedReportObject finderFeedReportObject2 = k2.f230403b;
        if (finderFeedReportObject2 == null || (flowId = finderFeedReportObject2.getFlowId()) == null) {
            flowId = "";
        }
        bVar.b(flowId, hk2.c.f262415h);
    }

    public final void V3(boolean z16, int i16) {
        if (s.f382373a != null) {
            m2.j("Finder.PostCallbackMgr", "doCallback state:" + i16 + " errMsg:", null);
            p8 p8Var = s.f382373a;
            if (p8Var != null) {
                p8Var.a(i16, "");
            }
            s.f382373a = null;
            getActivity().finish();
            return;
        }
        if (N3().o()) {
            js0.g0 g0Var = (js0.g0) ((zj0.g0) n0.c(zj0.g0.class));
            synchronized (g0Var) {
                l lVar = g0Var.f283498d;
                if (lVar != null) {
                    lVar.invoke(null);
                }
                g0Var.f283498d = null;
            }
            getActivity().finish();
            return;
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        String strB3 = ((a5) z.f207384a.a(activity).a(a5.class)).B3();
        if (z16 && !this.I) {
            Intent intent = new Intent();
            intent.putExtra("KEY_FINDER_USERNAME_SELF", this.f115607d);
            intent.putExtra("key_finder_post_router", 13);
            intent.putExtra("key_finder_post_from", this.G);
            ((com.tencent.mm.plugin.finder.assist.j0) n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).ae(getActivity(), intent);
            D3(strB3);
            getActivity().overridePendingTransition(0, nc.f196248d);
            getActivity().finish();
            return;
        }
        int i17 = this.G;
        if (i17 != -1 && i17 != 6) {
            Intent intent2 = new Intent();
            intent2.putExtra("key_finder_post_router", this.G);
            ((com.tencent.mm.plugin.finder.assist.j0) n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).ae(getActivity(), intent2);
            D3(strB3);
            getActivity().overridePendingTransition(0, nc.f196248d);
        }
        getActivity().finish();
    }

    public final void W3(int i16, Intent intent, String str) {
        m2.j("Finder.FinderPostUI", "[handleSelectActivityResult] resultCode:" + i16 + " from:" + str, null);
        if (i16 != -1 || intent == null) {
            return;
        }
        a aVar = this.f115619s;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("activityWidget");
            throw null;
        }
        aVar.c(intent);
        getIntent().putExtra("key_activity_src_type", "key_scene_from_post");
        if (intent.getIntExtra("key_activity_type", 100) == 100) {
            getIntent().putExtra("saveActivity", false);
        } else {
            g4().J3();
        }
        K3(intent);
    }

    public final void X3() {
        View viewFindViewById = getActivity().findViewById(R.id.t3q);
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/post/PostMainUIC", "hideLocationWidget", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/post/PostMainUIC", "hideLocationWidget", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void Y3() {
        r3 r3Var = this.f115614n;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.f115614n = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x016f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a4() {
        /*
            Method dump skipped, instructions count: 391
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.post.PostMainUIC.a4():void");
    }

    public final void b4() {
        String strE = np2.c.e(getActivity());
        this.f115607d = strE;
        if (x8.K0(strE)) {
            return;
        }
        this.f115608e = b32.h.f11556a.b(this.f115607d);
    }

    public final boolean c4() {
        return 1 == this.R;
    }

    public final h1 d4() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        c1 c1VarA = z.f207384a.a(activity).a(h1.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (h1) c1VarA;
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e4(android.content.Intent r17) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.post.PostMainUIC.e4(android.content.Intent):void");
    }

    public final vi2.u0 f4() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        c1 c1VarA = z.f207384a.a(activity).a(vi2.u0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (vi2.u0) c1VarA;
    }

    public final g1 g4() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        c1 c1VarA = z.f207384a.a(activity).a(g1.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (g1) c1VarA;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b65;
    }

    public final p2 h4() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        c1 c1VarA = z.f207384a.a(activity).a(p2.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (p2) c1VarA;
    }

    public final void i4(int i16, int i17, long j16, int i18, JSONObject jSONObject, String str, al2 al2Var) throws JSONException {
        FinderPageExposeStruct finderPageExposeStruct = new FinderPageExposeStruct();
        finderPageExposeStruct.w(((by1.g) ((f0) n0.c(f0.class))).ya());
        finderPageExposeStruct.q(String.valueOf(i16));
        finderPageExposeStruct.f54628g = i17;
        finderPageExposeStruct.r(String.valueOf(System.currentTimeMillis()));
        finderPageExposeStruct.t(this.f115607d);
        finderPageExposeStruct.f54634m = j16;
        finderPageExposeStruct.u(str != null ? i0.r(str, ",", ";", false) : "");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (i18 != -1 && i17 == 1) {
            jSONObject.put("nextstep", i18);
        }
        k2 k2Var = k2.f230402a;
        FinderFeedReportObject finderFeedReportObject = k2.f230403b;
        jSONObject.put("EnterScene", finderFeedReportObject != null ? finderFeedReportObject.getEnterScene() : 0);
        if (al2Var != null) {
            finderPageExposeStruct.s(al2Var.getString(1));
            finderPageExposeStruct.p(al2Var.getString(2));
            finderPageExposeStruct.v(String.valueOf(al2Var.getInteger(7)));
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderPageExposeStruct.x(i0.r(string, ",", ";", false));
        finderPageExposeStruct.k();
        m2.j("Finder.FinderPostUI", "FinderReport21874 report scene:" + i16 + " eventCode:" + i17, null);
    }

    public final void j4(View view, String viewId) {
        if (view != null) {
            long longExtra = getIntent().getLongExtra("key_ref_feed_id", 0L);
            int intExtra = getIntent().getIntExtra("key_ref_comment_scene", 0);
            String strMd = ((f3) n0.c(f3.class)).Md(longExtra, intExtra);
            long longExtra2 = getIntent().getLongExtra("key_topic_id", 0L);
            String stringExtra = getIntent().getStringExtra("KEY_FINDER_TARGET_TEMPLATE_ID");
            if (stringExtra == null) {
                stringExtra = "";
            }
            int intExtra2 = getIntent().getIntExtra("KEY_FINDER_TARGET_TEMPLATE_TYPE", 0);
            String stringExtra2 = getIntent().getStringExtra("KEY_FINDER_SOURCE_AUDIO_ID");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            String stringExtra3 = getIntent().getStringExtra("KEY_FINDER_SOURCE_SONG_ID");
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            String stringExtra4 = getIntent().getStringExtra("KEY_FINDER_SOURCE_TOPIC_NAME");
            if (stringExtra4 == null) {
                stringExtra4 = "";
            }
            String stringExtra5 = getIntent().getStringExtra("KEY_FINDER_POST_TOPIC_WORD");
            String str = stringExtra5 != null ? stringExtra5 : "";
            String stringExtra6 = getIntent().getStringExtra("edit_id");
            String stringExtra7 = getIntent().getStringExtra("KEY_MUSIC_ID");
            String stringExtra8 = getIntent().getStringExtra("KEY_MUSIC_LIKE_FINDER_FEED_ID");
            int intExtra3 = getIntent().getIntExtra("KEY_MUSIC_TYPE", 0);
            String stringExtra9 = getIntent().getStringExtra("KEY_MUSIC_SESSION_BUFFER");
            String str2 = stringExtra3;
            String str3 = stringExtra4;
            long longExtra3 = getIntent().getLongExtra("KEY_FINDER_POST_DRAFT_SVR_ID", 0L);
            int intExtra4 = getIntent().getIntExtra("KEY_FINDER_POST_DRAFT_SOURCE_ENTER_SCENE", 0);
            k2 k2Var = k2.f230402a;
            oh5.l[] lVarArr = new oh5.l[23];
            FinderFeedReportObject finderFeedReportObject = k2.f230403b;
            lVarArr[0] = new oh5.l("enter_scene", Integer.valueOf(finderFeedReportObject != null ? finderFeedReportObject.getEnterScene() : 0));
            FinderFeedReportObject finderFeedReportObject2 = k2.f230403b;
            lVarArr[1] = new oh5.l("finder_post_sessionid", finderFeedReportObject2 != null ? finderFeedReportObject2.getSessionId() : null);
            FinderFeedReportObject finderFeedReportObject3 = k2.f230403b;
            lVarArr[2] = new oh5.l("enter_child_scene", Integer.valueOf(finderFeedReportObject3 != null ? finderFeedReportObject3.getChildEnterScene() : 0));
            lVarArr[3] = new oh5.l("source_feedid", v.t(longExtra));
            lVarArr[4] = new oh5.l("source_feed_commentScene", Integer.valueOf(intExtra));
            lVarArr[5] = new oh5.l("source_feed_sessionbuffer", strMd);
            lVarArr[6] = new oh5.l("source_activityid", v.t(longExtra2));
            lVarArr[7] = new oh5.l("source_topicname", str);
            lVarArr[8] = new oh5.l("source_templateid", stringExtra);
            lVarArr[9] = new oh5.l("source_template_type", Integer.valueOf(intExtra2));
            lVarArr[10] = new oh5.l("source_audioid", stringExtra2);
            lVarArr[11] = new oh5.l("source_songid", str2);
            lVarArr[12] = new oh5.l("source_topicname", str3);
            lVarArr[13] = new oh5.l("editid", stringExtra6);
            lVarArr[14] = new oh5.l("songid", stringExtra7);
            lVarArr[15] = new oh5.l("like_feedid", stringExtra8);
            lVarArr[16] = new oh5.l("musictype", Integer.valueOf(intExtra3));
            lVarArr[17] = new oh5.l("session_buffer", stringExtra9);
            FinderFeedReportObject finderFeedReportObject4 = k2.f230403b;
            lVarArr[18] = new oh5.l("song_source_position", finderFeedReportObject4 != null ? Integer.valueOf(finderFeedReportObject4.getSourcePosition()) : null);
            vt2 vt2Var = N3().P;
            lVarArr[19] = new oh5.l("templateid", vt2Var != null ? vt2Var.f412819d : null);
            vt2 vt2Var2 = N3().P;
            lVarArr[20] = new oh5.l("template_type", vt2Var2 != null ? Integer.valueOf(vt2Var2.f412820e) : null);
            lVarArr[21] = new oh5.l("draft_objectid", v.t(longExtra3));
            lVarArr[22] = new oh5.l("source_enterscene", Integer.valueOf(intExtra4));
            Map mapJ = ph5.c1.j(lVarArr);
            e4 e4Var = new e4(this);
            kotlin.jvm.internal.o.g(viewId, "viewId");
            x1.j(x1.f230685a, view, viewId, "view_clk", false, mapJ, e4Var, 8, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0025 A[PHI: r0
  0x0025: PHI (r0v2 java.lang.String) = (r0v1 java.lang.String), (r0v72 java.lang.String) binds: [B:356:0x0013, B:361:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:390:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:658:0x08d7  */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v52 */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r2v70 */
    /* JADX WARN: Type inference failed for: r2v71 */
    /* JADX WARN: Type inference failed for: r2v73 */
    /* JADX WARN: Type inference failed for: r2v75 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v57, types: [android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r5v71, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r5v83 */
    /* JADX WARN: Type inference failed for: r5v87 */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v51 */
    /* JADX WARN: Type inference failed for: r9v60 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k4() throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2417
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.post.PostMainUIC.k4():void");
    }

    public final void l4(String str) throws Resources.NotFoundException {
        r3 r3Var = this.f115614n;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (str.length() == 0) {
            str = getString(R.string.yb);
        }
        r3 r3VarP = e1.P(getActivity(), "", str, true, false, null);
        this.f115614n = r3VarP;
        if (r3VarP != null) {
            r3VarP.show();
        }
    }

    public final void m4(int i16) {
        View view = this.f115611h;
        if (view == null) {
            kotlin.jvm.internal.o.o("bottomSpace");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        StringBuilder sb6 = new StringBuilder("[updateBottomSpaceHeight] cur:");
        View view2 = this.f115611h;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("bottomSpace");
            throw null;
        }
        sb6.append(view2.getHeight());
        sb6.append(" new:");
        sb6.append(i16);
        m2.j("Finder.FinderPostUI", sb6.toString(), null);
        layoutParams2.height = i16;
        View view3 = this.f115611h;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("bottomSpace");
            throw null;
        }
        view3.setLayoutParams(layoutParams2);
        View view4 = this.f115611h;
        if (view4 != null) {
            view4.requestLayout();
        } else {
            kotlin.jvm.internal.o.o("bottomSpace");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        r rVar;
        if (this.T) {
            return;
        }
        FinderPostFooter finderPostFooterK3 = f4().K3();
        View viewL3 = f4().L3();
        boolean z17 = i16 > 0;
        if (i16 > 0 && i16 != ((int) finderPostFooterK3.f123554n)) {
            eo.w.m(finderPostFooterK3.getContext(), i16);
            finderPostFooterK3.f123554n = i16;
            finderPostFooterK3.getSmileyPanel().setLayoutParams(new LinearLayout.LayoutParams(-1, (int) finderPostFooterK3.f123554n));
        }
        Object tag = finderPostFooterK3.getSmileyBtn().getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) tag).booleanValue();
        if (z17 || zBooleanValue) {
            View view = finderPostFooterK3.container;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderPostFooter", "onKeyboardHeightChanged", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/view/FinderPostFooter", "onKeyboardHeightChanged", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            View view2 = finderPostFooterK3.container;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderPostFooter", "onKeyboardHeightChanged", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/view/FinderPostFooter", "onKeyboardHeightChanged", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (z17 && zBooleanValue) {
            finderPostFooterK3.a(false, false);
        }
        vi2.u0 u0VarF4 = f4();
        d2.k(u0VarF4.getContext(), i16);
        u0VarF4.a4(i16);
        if (u0VarF4.T3() && (rVar = u0VarF4.L) != null) {
            boolean z18 = u0VarF4.H;
            View view3 = rVar.f382365a;
            ViewGroup.LayoutParams layoutParams = view3 != null ? view3.getLayoutParams() : null;
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            int i17 = i16 - rVar.f382367c;
            StringBuilder sb6 = new StringBuilder("[updateBottomMargin] bottomMargin:");
            sb6.append(layoutParams2 != null ? Integer.valueOf(layoutParams2.bottomMargin) : null);
            sb6.append(" keyboardHeight:");
            sb6.append(i16);
            sb6.append(" lastKeyboardHeight:");
            sb6.append(rVar.f382367c);
            sb6.append(" isPause:");
            sb6.append(z18);
            m2.j("FinderPostBottomMarginHelper", sb6.toString(), null);
            if (!(layoutParams2 != null && layoutParams2.bottomMargin == i16) && !z18) {
                q qVar = new q(rVar, i17);
                if (i16 != 0) {
                    qVar.setDuration(200L);
                } else {
                    qVar.setDuration(300L);
                }
                qVar.setAnimationListener(new vi2.p(rVar, i16));
                if (view3 != null) {
                    view3.startAnimation(qVar);
                }
            }
        }
        vi2.u0 u0VarF42 = f4();
        if (((u0VarF42.f382396e == null || u0VarF42.f382402n == null) ? false : true) && !c4()) {
            finderPostFooterK3.post(new vi2.z3(viewL3, this));
        }
    }

    public final void n4(Intent intent, String from) {
        kotlin.jvm.internal.o.g(from, "from");
        m2.j("Finder.FinderPostUI", "[updateEventInfo] from:".concat(from), null);
        if (intent != null) {
            a aVar = this.f115619s;
            if (aVar == null) {
                kotlin.jvm.internal.o.o("activityWidget");
                throw null;
            }
            aVar.c(intent);
            getIntent().putExtra("key_activity_src_type", "key_scene_from_post");
            if (intent.getIntExtra("key_activity_type", 100) == 100) {
                getIntent().putExtra("saveActivity", false);
            } else {
                g4().J3();
            }
            K3(intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        String str;
        LinkedList linkedListM;
        q04 q04Var;
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1001) {
            e4(intent);
            return;
        }
        finderJumpInfo = null;
        FinderJumpInfo finderJumpInfo = null;
        boolean z16 = false;
        if (i16 != 1002) {
            switch (i16) {
                case 20000:
                    h4().N3(intent);
                    return;
                case 20001:
                    AppCompatActivity activity = getActivity();
                    kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                    ((MMActivity) activity).showVKB();
                    f4().X3(i17, intent, true);
                    return;
                case 20002:
                    W3(i17, intent, "pre_post");
                    return;
                case 20003:
                    W3(i17, intent, "participate");
                    return;
                case 20004:
                    h1 h1VarD4 = d4();
                    if (i17 == -1) {
                        FinderJumpInfo finderJumpInfo2 = new FinderJumpInfo();
                        byte[] byteArrayExtra = intent != null ? intent.getByteArrayExtra("JUMP_INFO") : null;
                        if (byteArrayExtra != null) {
                            try {
                                finderJumpInfo2.parseFrom(byteArrayExtra);
                                finderJumpInfo = finderJumpInfo2;
                            } catch (Exception e16) {
                                m2.m("safeParser", "", e16);
                            }
                        }
                        if (finderJumpInfo == null) {
                            return;
                        }
                        ((vm2.b) h1VarD4.B3(6, 0)).h(finderJumpInfo);
                        return;
                    }
                    return;
                case 20005:
                    b4();
                    AppCompatActivity activity2 = getActivity();
                    kotlin.jvm.internal.o.g(activity2, "activity");
                    c1 c1VarA = z.f207384a.a(activity2).a(f.class);
                    kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                    f fVar = (f) c1VarA;
                    String strE = np2.c.e(fVar.getActivity());
                    fVar.f382226d = strE;
                    if (!x8.K0(strE)) {
                        fVar.f382227e = b32.h.f11556a.b(fVar.f382226d);
                    }
                    fVar.C3();
                    a aVar = this.f115619s;
                    if (aVar != null) {
                        aVar.b();
                        return;
                    } else {
                        kotlin.jvm.internal.o.o("activityWidget");
                        throw null;
                    }
                case 20006:
                    AppCompatActivity activity3 = getActivity();
                    kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                    ((MMActivity) activity3).showVKB();
                    f4().X3(i17, intent, false);
                    return;
                default:
                    return;
            }
        }
        if (intent != null ? intent.getBooleanExtra("RESULT_IS_SET_PROFILE_COVER", false) : false) {
            e4(intent);
        }
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("RESULT_IS_SET_SHARE_COVER", false) : false;
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("key_share_cover_item") : null;
        sf2.a5 a5Var = serializableExtra instanceof sf2.a5 ? (sf2.a5) serializableExtra : null;
        e eVar = this.f115616p;
        p0 p0Var = eVar instanceof p0 ? (p0) eVar : null;
        if (p0Var != null) {
            p0Var.Q = a5Var;
        }
        if (booleanExtra) {
            if (a5Var == null || (str = a5Var.f355250d) == null) {
                str = "";
            }
            String sharCoverUrl = a5Var != null ? a5Var.f355251e : null;
            int i18 = a5Var != null ? a5Var.f355253g : 1;
            int i19 = a5Var != null ? a5Var.f355256m : 0;
            if (sharCoverUrl != null) {
                if ((sharCoverUrl.length() > 0) == true) {
                    z16 = true;
                }
            }
            if (z16) {
                o oVarN3 = N3();
                byte[] bArr = a5Var.f355255i;
                kotlin.jvm.internal.o.g(sharCoverUrl, "sharCoverUrl");
                Bundle bundle = oVarN3.f264202c;
                bundle.putString("VIDEO_SHARE_FULL_COVER_URL", str);
                bundle.putString("VIDEO_SHARE_COVER_URL", sharCoverUrl);
                bundle.putByteArray("VIDEO_SHARE_COVER_INFO_WRAP", bArr);
                bundle.putInt("VIDEO_SHARE_COVER_STYLE", i18);
                bundle.putInt("VIDEO_SHARE_COVER_SOURCE", i19);
                Intent intent2 = oVarN3.f264200a;
                intent2.putExtra("VIDEO_SHARE_FULL_COVER_URL", str);
                intent2.putExtra("VIDEO_SHARE_COVER_URL", sharCoverUrl);
                intent2.putExtra("VIDEO_SHARE_COVER_INFO_WRAP", bArr);
                intent2.putExtra("VIDEO_SHARE_COVER_STYLE", i18);
                intent2.putExtra("VIDEO_SHARE_COVER_SOURCE", i19);
                if (oVarN3.k() != null && !x8.L0(oVarN3.m()) && (linkedListM = oVarN3.m()) != null && (q04Var = (q04) ph5.n0.X(linkedListM)) != null) {
                    q04Var.set(62, sharCoverUrl);
                    q04Var.set(65, "");
                }
                e eVar2 = this.f115616p;
                if (eVar2 != null) {
                    Bundle data = N3().f264202c;
                    kotlin.jvm.internal.o.g(data, "data");
                    eVar2.f264163e = data;
                }
                e eVar3 = this.f115616p;
                if (eVar3 != null) {
                    eVar3.f264170o = true;
                }
                if (c4()) {
                    F3();
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() throws Resources.NotFoundException {
        boolean z16;
        n nVar = this.f115617q;
        if (nVar == null) {
            kotlin.jvm.internal.o.o("extendLinkWidget");
            throw null;
        }
        io2.p pVar = nVar.f393629g;
        if (pVar.f271736m) {
            pVar.a();
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            return false;
        }
        U3();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:640:0x0c51  */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r31) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.post.PostMainUIC.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        e eVar = this.f115616p;
        if (eVar != null) {
            eVar.onDestroy();
        }
        if (this.f115619s == null) {
            kotlin.jvm.internal.o.o("activityWidget");
            throw null;
        }
        m2.j("Finder.ActivityParamStore", "reset", null);
        w12.b.f388323b = null;
        dead();
        m2.j("Finder.FinderPostUI", "onDestroy routeFrom :" + this.G, null);
        m2.j("Finder.PostCallbackMgr", "doCallback state:3 errMsg:", null);
        p8 p8Var = s.f382373a;
        if (p8Var != null) {
            p8Var.a(3, "");
        }
        s.f382373a = null;
        ArtistCacheManager.a().e();
        ArtistCacheManager.a().b();
        if (N3().R) {
            ((p) ((w00.e) n0.c(w00.e.class))).getClass();
            im2.e0.f270956a.r(this);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() throws JSONException {
        super.onPause();
        long jCurrentTimeMillis = System.currentTimeMillis() - this.E;
        int i16 = this.f115606J;
        JSONObject jSONObject = (JSONObject) ((oh5.n) this.N).getValue();
        String str = (String) ((oh5.n) this.P).getValue();
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        i4(74, 1, jCurrentTimeMillis, i16, jSONObject, str, jzVar != null ? jzVar.J3() : null);
        this.T = true;
    }

    @Override // im2.u0
    public void onPostErr(long j16, boolean z16) {
        Y3();
        this.H = j16;
        u7.g(getContext(), getResources().getString(R.string.evm));
    }

    @Override // im2.u0
    public void onPostFakeOk(long j16) {
    }

    @Override // im2.u0
    public void onPostNotify(long j16, boolean z16) {
    }

    @Override // im2.u0
    public void onPostOk(long j16, long j17) {
        String strA;
        Y3();
        this.H = 0L;
        u7.h(getContext(), getResources().getString(R.string.m46));
        if (N3().p()) {
            FinderJumpInfo finderJumpInfo = N3().S;
            MiniAppInfo mini_app_info = finderJumpInfo != null ? finderJumpInfo.getMini_app_info() : null;
            ConcurrentHashMap concurrentHashMap = n5.f96934a;
            String str = (String) concurrentHashMap.get(Long.valueOf(j16));
            if (str == null) {
                str = "";
            }
            concurrentHashMap.remove(Long.valueOf(j16));
            ((w00.e) n0.c(w00.e.class)).getClass();
            rj2.t tVar = rj2.t.f346601a;
            AppCompatActivity context = getActivity();
            String app_id = mini_app_info != null ? mini_app_info.getApp_id() : null;
            String path = mini_app_info != null ? mini_app_info.getPath() : null;
            kotlin.jvm.internal.o.g(context, "context");
            String str2 = app_id == null ? "" : app_id;
            String str3 = path != null ? path : "";
            if (str.length() == 0) {
                strA = ub.a(str3, "commentScene=15", "entryCardType=35");
                kotlin.jvm.internal.o.f(strA, "safelyUrlConcatParam(...)");
            } else {
                strA = ub.a(str3, "id=".concat(str), "commentScene=15", "entryCardType=35");
                kotlin.jvm.internal.o.f(strA, "safelyUrlConcatParam(...)");
            }
            rj2.t.f(tVar, context, str2, strA, 0, null, 8, null);
        }
        v.V(new g3(this, j16, j17));
    }

    @Override // im2.u0
    public void onPostStart(long j16) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws Resources.NotFoundException {
        nk.a(getContext());
        n nVar = this.f115617q;
        if (nVar == null) {
            kotlin.jvm.internal.o.o("extendLinkWidget");
            throw null;
        }
        io2.p pVar = nVar.f393629g;
        if (pVar.f271735i) {
            pVar.f271733g.post(new io2.n(pVar));
        }
        ((ib0.m) ((u) n0.c(u.class))).getClass();
        com.tencent.mm.plugin.vlog.model.b0 b0Var = com.tencent.mm.plugin.vlog.model.b0.f165476a;
        m2.j("MicroMsg.FinderVideoShell", "markShowPostUI", null);
        if (com.tencent.mm.plugin.vlog.model.b0.f165485j <= 0) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.plugin.vlog.model.b0.f165485j = SystemClock.elapsedRealtime();
        }
        this.T = false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() throws JSONException {
        super.onStart();
        JSONObject jSONObject = (JSONObject) ((oh5.n) this.N).getValue();
        String str = (String) ((oh5.n) this.P).getValue();
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        i4(74, 0, 0L, -1, jSONObject, str, jzVar != null ? jzVar.J3() : null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
        super.onUserVisibleFocused();
        if (this.V) {
            return;
        }
        z3 z3Var = this.C;
        if (z3Var == null) {
            kotlin.jvm.internal.o.o("keyboardHeightProvider");
            throw null;
        }
        z3Var.e();
        this.V = true;
    }
}
