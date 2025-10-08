package l52;

import ah0.v;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.model.BallReportInfo;
import com.tencent.mm.plugin.finder.feed.jf;
import com.tencent.mm.plugin.finder.feed.model.fa;
import com.tencent.mm.plugin.finder.feed.qf;
import com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy;
import com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniView;
import com.tencent.mm.plugin.finder.floatball.FinderVideoPassiveMiniViewHelper$liveFeedStateChangeListener$1;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;
import com.tencent.mm.plugin.finder.megavideo.ui.FinderMegaVideoMiniView;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.video.FinderLivePlayView;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.flutter.ui.MegaVideoFlutterActivity;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.view.ratio.RatioLayout;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.unit_rc.BaseObjectDef;
import fk2.p5;
import gf5.l30;
import gf5.sl;
import java.util.Map;
import java.util.UUID;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import l52.f1;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.b7;
import pp2.k4;
import tw4.u7;
import urgen.ur_54A4.UR_2809;
import urgen.ur_54A4.UR_2D5C;
import urgen.ur_54A4.UR_42C7;
import wq4.al2;
import wq4.bb2;
import wq4.f94;
import wq4.ku0;
import wq4.q04;
import wq4.zd2;
import xm2.ha;
import xm2.o9;

/* loaded from: classes13.dex */
public final class p1 extends q implements q1 {
    public static final o0 L = new o0(null);
    public static final oh5.g M = oh5.h.a(n0.f295929d);
    public static final oh5.g N = oh5.h.b(oh5.i.f319903d, m0.f295926d);
    public static final zh1.c0 P = new l0();
    public d0 A;
    public q0 B;
    public String C;
    public int D;
    public boolean F;
    public fa G;
    public q0 H;

    /* renamed from: J */
    public final FinderVideoPassiveMiniViewHelper$liveFeedStateChangeListener$1 f295938J;
    public final vb5.r K;

    /* renamed from: w */
    public q0 f295939w;

    /* renamed from: x */
    public o9 f295940x;

    /* renamed from: y */
    public uf2.h f295941y;

    /* renamed from: z */
    public s1 f295942z;
    public boolean E = true;
    public final oh5.g I = oh5.h.a(t0.f295984d);

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.finder.floatball.FinderVideoPassiveMiniViewHelper$liveFeedStateChangeListener$1] */
    public p1() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f295938J = new IListener<FeedUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.floatball.FinderVideoPassiveMiniViewHelper$liveFeedStateChangeListener$1
            {
                this.__eventId = 439877283;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedUpdateEvent event = (FeedUpdateEvent) iEvent;
                o.g(event, "event");
                v.T(0L, new f1(event, this.f105493d));
                return false;
            }
        };
        this.K = new g1(this);
    }

    public static /* synthetic */ Object B2(p1 p1Var, boolean z16, boolean z17, boolean z18, fa faVar, boolean z19, Continuation continuation, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        boolean z26 = z16;
        boolean z27 = (i16 & 2) != 0 ? false : z17;
        boolean z28 = (i16 & 4) != 0 ? false : z18;
        if ((i16 & 8) != 0) {
            faVar = null;
        }
        return p1Var.A2(z26, z27, z28, faVar, (i16 & 16) != 0 ? false : z19, continuation);
    }

    public static /* synthetic */ void K2(p1 p1Var, FinderThumbPlayerProxy finderThumbPlayerProxy, long j16, float f16, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            j16 = -1;
        }
        long j17 = j16;
        if ((i16 & 4) != 0) {
            f16 = 1.0f;
        }
        float f17 = f16;
        if ((i16 & 8) != 0) {
            z16 = false;
        }
        boolean z18 = z16;
        if ((i16 & 16) != 0) {
            z17 = true;
        }
        p1Var.J2(finderThumbPlayerProxy, j17, f17, z18, z17);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x009b A[LOOP:0: B:304:0x0073->B:315:0x009b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:383:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x00a3 A[EDGE_INSN: B:551:0x00a3->B:316:0x00a3 BREAK  A[LOOP:0: B:304:0x0073->B:315:0x009b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:553:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v2, types: [android.app.Activity] */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32, types: [com.tencent.mm.plugin.finder.viewmodel.component.jz] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34, types: [wq4.al2] */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void M2(l52.p1 r24, androidx.appcompat.app.AppCompatActivity r25, androidx.recyclerview.widget.RecyclerView r26, int r27, boolean r28, long r29, boolean r31, int r32, java.lang.Object r33) {
        /*
            Method dump skipped, instructions count: 1150
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.p1.M2(l52.p1, androidx.appcompat.app.AppCompatActivity, androidx.recyclerview.widget.RecyclerView, int, boolean, long, boolean, int, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean V2(l52.p1 r8, boolean r9, boolean r10, boolean r11, int r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.p1.V2(l52.p1, boolean, boolean, boolean, int, java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object A2(boolean r19, boolean r20, boolean r21, com.tencent.mm.plugin.finder.feed.model.fa r22, boolean r23, kotlin.coroutines.Continuation r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.p1.A2(boolean, boolean, boolean, com.tencent.mm.plugin.finder.feed.model.fa, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:732:0x09b4  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x09b9  */
    /* JADX WARN: Removed duplicated region for block: B:735:0x09bb  */
    /* JADX WARN: Removed duplicated region for block: B:737:0x09be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C2(int r34, com.tencent.mm.plugin.finder.storage.FeedData r35, java.lang.String r36, xm2.ha r37, wq4.bb2 r38, long r39, float r41, android.util.Size r42, boolean r43, boolean r44, boolean r45, boolean r46) {
        /*
            Method dump skipped, instructions count: 2699
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.p1.C2(int, com.tencent.mm.plugin.finder.storage.FeedData, java.lang.String, xm2.ha, wq4.bb2, long, float, android.util.Size, boolean, boolean, boolean, boolean):void");
    }

    public final boolean D2(boolean z16, boolean z17) {
        boolean z18;
        if (gp.b.i(a3.f181960a, false, null)) {
            if (!z16 && !z17) {
                u7.makeText(a3.f181960a, R.string.aqd, 0).show();
            }
            m2.s("FinderVideoPassive", "checkEnableAddFinderFloatBall: failed to add video float ball, checkCameraUsingAndShowToast", null);
            return false;
        }
        Context context = a3.f181960a;
        boolean z19 = (z16 || z17) ? false : true;
        if (gp.b.H()) {
            if (z19) {
                String string = context.getString(R.string.aqf);
                int i16 = c4.f198366n;
                b4 b4Var = new b4(context);
                b4Var.f198353c = string;
                b4Var.c();
            }
            z18 = true;
        } else {
            z18 = false;
        }
        if (!z18) {
            if (!gp.b.F(a3.f181960a, (z16 || z17) ? false : true) && !gp.b.d() && !gp.b.a()) {
                if (!gp.b.m(a3.f181960a, (z16 || z17) ? false : true, null) && (!z16 || !z17 || !gp.b.l(null, false))) {
                    return true;
                }
            }
        }
        m2.s("FinderVideoPassive", "checkEnableAddFinderFloatBall: failed to add video float ball", null);
        return false;
    }

    public final void E2(int i16) {
        this.C = UUID.randomUUID().toString();
        this.D = i16;
    }

    public final String F2(q04 q04Var) {
        String string;
        String string2;
        String string3;
        String string4;
        String str = "";
        if (x8.K0(q04Var != null ? q04Var.getString(16) : null)) {
            if (q04Var == null || (string3 = q04Var.getString(1)) == null) {
                string3 = "";
            }
            if (q04Var != null && (string4 = q04Var.getString(19)) != null) {
                str = string4;
            }
            return string3.concat(str);
        }
        if (q04Var == null || (string = q04Var.getString(16)) == null) {
            string = "";
        }
        if (q04Var != null && (string2 = q04Var.getString(20)) != null) {
            str = string2;
        }
        return string.concat(str);
    }

    public final b0 G2() {
        return (b0) ((oh5.n) this.I).getValue();
    }

    public final long I2() {
        boolean zBooleanValue;
        q0 q0Var;
        FeedData feedData;
        o9 o9Var = this.f295940x;
        if (o9Var != null) {
            zBooleanValue = o9Var.isPlaying();
        } else {
            uf2.h hVar = this.f295941y;
            if (hVar != null) {
                zBooleanValue = hVar.isPlaying();
            } else {
                s1 s1Var = this.f295942z;
                Boolean boolValueOf = s1Var != null ? Boolean.valueOf(((FinderLivePlayView) s1Var).isPlaying()) : null;
                zBooleanValue = boolValueOf != null ? boolValueOf.booleanValue() : false;
            }
        }
        if (!zBooleanValue || (q0Var = this.B) == null || (feedData = q0Var.f295959h) == null) {
            return 0L;
        }
        return feedData.getFeedId();
    }

    public final void J2(FinderThumbPlayerProxy finderThumbPlayerProxy, long j16, float f16, boolean z16, boolean z17) {
        finderThumbPlayerProxy.setFullScreenEnjoy(true);
        finderThumbPlayerProxy.setLifecycle(new y0(this, j16, f16, z16, finderThumbPlayerProxy, m2()));
        finderThumbPlayerProxy.setOnlyAudio(z17);
        finderThumbPlayerProxy.setVideoViewCallback(m2().getVideoViewCallback());
        finderThumbPlayerProxy.setLoop(false);
        finderThumbPlayerProxy.setMute(false);
        finderThumbPlayerProxy.setVideoViewFocused(true);
        if (finderThumbPlayerProxy.currentPlayState == 6) {
            return;
        }
        k4.o(finderThumbPlayerProxy, null, 1, null);
    }

    public final void L2(boolean z16, boolean z17, boolean z18, boolean z19, fa faVar, boolean z26) throws JSONException {
        String string;
        Object[] objArr;
        String str;
        oh5.f0 f0Var;
        p1 p1Var;
        al2 al2Var;
        FeedData feedData;
        FeedData feedData2;
        float f16;
        String str2;
        FeedData feedData3;
        m2.j("FinderVideoPassive", "innerAddMiniView: isPassive = " + z16 + ", fromMessage = " + z18 + ", needPost = " + z17 + ", forcePause=" + z26, null);
        ri2.a aVar = ri2.a.f346303a;
        ri2.a.f346310h = true;
        int i16 = ri2.a.f346308f + 1;
        ri2.a.f346308f = i16;
        if (i16 >= 1) {
            aVar.b(true, true);
        }
        this.G = faVar;
        BallInfo ballInfo = this.f87720d;
        ballInfo.f87634d = 32;
        ballInfo.f87635e = 32;
        if (z18) {
            ballInfo.f87646s = true;
        }
        q0 q0Var = this.f295939w;
        this.B = q0Var;
        int i17 = (z18 && z16) ? 5 : z16 ? 3 : 8;
        BallReportInfo ballReportInfo = ballInfo.M;
        ballReportInfo.f87671d = i17;
        if (q0Var == null || (feedData3 = q0Var.f295959h) == null || (string = Long.valueOf(feedData3.getFeedId()).toString()) == null) {
            string = "";
        }
        ballReportInfo.f87674g = string;
        Resources resources = a3.f181960a.getResources();
        q0 q0Var2 = this.B;
        if (q0Var2 == null || (feedData2 = q0Var2.f295959h) == null) {
            objArr = null;
            str = "FinderVideoPassive";
            f0Var = null;
        } else {
            int i18 = q0Var2.f295957f;
            String str3 = q0Var2.f295958g;
            if (str3 == null) {
                str3 = "";
            }
            ha haVar = q0Var2.f295952a;
            bb2 bb2Var = q0Var2.f295960i;
            long j16 = q0Var2.f295953b;
            float f17 = q0Var2.f295954c;
            Size size = q0Var2.f295964m;
            if (size == null) {
                f16 = f17;
                str2 = "FinderVideoPassive";
                size = new Size(resources.getDimensionPixelOffset(R.dimen.zq), resources.getDimensionPixelOffset(R.dimen.zp));
            } else {
                f16 = f17;
                str2 = "FinderVideoPassive";
            }
            objArr = null;
            str = str2;
            C2(i18, feedData2, str3, haVar, bb2Var, j16, f16, size, z17, z16, z19, z26);
            f0Var = oh5.f0.f319900a;
        }
        int i19 = 0;
        if (f0Var == null) {
            m2.e(str, "innerAddMiniView: feedData is null", objArr);
            U2();
            p1Var = this;
            if (p1Var.E) {
                p1Var.i2(z17);
                m2().setMusicCtrlBtnStatus(false);
            }
        } else {
            p1Var = this;
        }
        q0 q0Var3 = p1Var.B;
        if (q0Var3 != null && (al2Var = q0Var3.f295955d) != null) {
            if (z18) {
                p1Var.E2(2);
                p5 p5Var = p5.f230556a;
                JSONObject jSONObject = new JSONObject();
                String str4 = p1Var.C;
                if (str4 == null) {
                    str4 = "";
                }
                jSONObject.put("float_frame_id", str4);
                q0 q0Var4 = p1Var.B;
                if (q0Var4 != null && (feedData = q0Var4.f295959h) != null) {
                    jSONObject.put("feedid", ah0.v.t(feedData.getFeedId()));
                }
                p5.e(p5Var, al2Var, "wechat_push_card", 1, jSONObject, false, 16, null);
            }
            BallReportInfo ballReportInfo2 = p1Var.f87720d.M;
            int integer = al2Var.getInteger(5);
            if (integer == 17) {
                i19 = 15;
            } else if (integer == 18) {
                i19 = 16;
            } else if (integer == 20) {
                i19 = 17;
            }
            ballReportInfo2.f87672e = i19;
        }
        p1Var.f87720d.M.f87677m = 16;
    }

    public final boolean N2(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        Class<?> cls = activity.getClass();
        q0 q0Var = this.B;
        return kotlin.jvm.internal.o.b(cls, q0Var != null ? q0Var.f295966o : null);
    }

    public final boolean O2() {
        FeedData feedData;
        q0 q0Var = this.B;
        return (q0Var == null || (feedData = q0Var.f295959h) == null || feedData.getMediaType() != 9) ? false : true;
    }

    public final boolean P2(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        q0 q0Var = this.B;
        if (!kotlin.jvm.internal.o.b(FinderHomeAffinityUI.class, q0Var != null ? q0Var.f295966o : null)) {
            q0 q0Var2 = this.B;
            if (!kotlin.jvm.internal.o.b(FinderHomeUI.class, q0Var2 != null ? q0Var2.f295966o : null)) {
                return false;
            }
        }
        return true;
    }

    public final boolean Q2() {
        Class cls;
        q0 q0Var = this.B;
        if (q0Var == null || (cls = q0Var.f295966o) == null) {
            return false;
        }
        return MegaVideoFlutterActivity.class.isAssignableFrom(cls);
    }

    public void R2() {
        Object obj = this.f295940x;
        View view = obj instanceof View ? (View) obj : null;
        if (view != null) {
            ViewParent parent = view.getParent();
            FinderVideoLayout finderVideoLayout = parent instanceof FinderVideoLayout ? (FinderVideoLayout) parent : null;
            if (finderVideoLayout != null) {
                finderVideoLayout.removeView(view);
            }
        }
        Object obj2 = this.f295942z;
        View view2 = obj2 instanceof View ? (View) obj2 : null;
        if (view2 != null) {
            ViewParent parent2 = view2.getParent();
            FinderVideoLayout finderVideoLayout2 = parent2 instanceof FinderVideoLayout ? (FinderVideoLayout) parent2 : null;
            if (finderVideoLayout2 != null) {
                finderVideoLayout2.removeView(view2);
            }
        }
        zh1.x xVar = this.f87724h;
        if (xVar != null) {
            xVar.m(this.f87720d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:208:0x00a9 A[PHI: r24
  0x00a9: PHI (r24v2 java.lang.String) = (r24v1 java.lang.String), (r24v15 java.lang.String) binds: [B:204:0x0091, B:206:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void S2(int r41) {
        /*
            Method dump skipped, instructions count: 947
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.p1.S2(int):void");
    }

    public final void T2() {
        FinderLiveFeedMiniPlayerProxy f105484e;
        s1 s1Var = this.f295942z;
        if (s1Var != null) {
            s1Var.setVideoPlayLifecycle(null);
            FinderLivePlayView finderLivePlayView = (FinderLivePlayView) s1Var;
            finderLivePlayView.c();
            finderLivePlayView.b();
        }
        this.f295942z = null;
        d0 d0Var = this.A;
        if (d0Var != null) {
            m2.j("MicroMsg.LiveCoreFeedMini", "removeLivePlayerView", null);
            FinderLiveFeedMiniView finderLiveFeedMiniView = d0Var.f295878c;
            FinderLiveFeedMiniPlayerProxy f105484e2 = finderLiveFeedMiniView != null ? finderLiveFeedMiniView.getF105484e() : null;
            FinderLiveFeedMiniView finderLiveFeedMiniView2 = d0Var.f295878c;
            if (finderLiveFeedMiniView2 != null && (f105484e = finderLiveFeedMiniView2.getF105484e()) != null) {
                f105484e.setPlayCallback(null);
            }
            FinderLiveFeedMiniView finderLiveFeedMiniView3 = d0Var.f295878c;
            if (finderLiveFeedMiniView3 != null) {
                finderLiveFeedMiniView3.f105483d.removeAllViews();
                finderLiveFeedMiniView3.f105484e = null;
                finderLiveFeedMiniView3.f105485f = null;
            }
            m2.j("MicroMsg.LiveCoreFeedMini", "exitMinimizeMode:" + f105484e2, null);
            if (f105484e2 != null) {
                FinderLiveFeedMiniView finderLiveFeedMiniView4 = d0Var.f295878c;
                FinderLivePlayView finderLivePlayView2 = (FinderLivePlayView) f105484e2;
                finderLivePlayView2.V("exitMinimizeMode:" + finderLiveFeedMiniView4);
                finderLivePlayView2.K = false;
                b7 b7Var = finderLivePlayView2.liveFeedDecorator;
                if (b7Var != null) {
                    qf qfVar = (qf) b7Var;
                    m2.j(qfVar.h(), "exitMinimizeMode:" + finderLiveFeedMiniView4, null);
                    qfVar.f102980u = false;
                    jf jfVar = qfVar.f102969j;
                    jfVar.getClass();
                    String str = jfVar.f101203e;
                    m2.j(str, "exitMinimizeMode:" + finderLiveFeedMiniView4, null);
                    jfVar.L = false;
                    m2.j(str, "prepareForExitMinimize", null);
                    RatioLayout ratioLayout = jfVar.D;
                    if (ratioLayout != null) {
                        ratioLayout.setAdapter(jfVar.f101208j);
                    }
                    for (Map.Entry entry : jfVar.f101205g.entrySet()) {
                        jfVar.e(((Boolean) entry.getValue()).booleanValue(), (String) entry.getKey());
                    }
                    jfVar.b();
                    LiveVoiceRoomLayoutView liveVoiceRoomLayoutView = jfVar.E;
                    if (liveVoiceRoomLayoutView != null) {
                        m2.j(liveVoiceRoomLayoutView.f105818v, "onUnBind", null);
                        liveVoiceRoomLayoutView.singContentLayout.removeAllViews();
                    }
                    jfVar.c().b(jfVar.E);
                    sd2.g gVar = jfVar.f101214p;
                    if (gVar != null) {
                        gVar.reset();
                    }
                    jfVar.M = null;
                    m2.j(qfVar.h(), "prepareForExitMinimize", null);
                    qfVar.r(true);
                    qfVar.q();
                }
                xh0.w wVar = finderLivePlayView2.txLivePlayer;
                if (wVar != null) {
                    Context context = finderLivePlayView2.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    ((xh0.t) wVar).K(finderLivePlayView2.N(context, finderLivePlayView2.f122839t, finderLivePlayView2.f122840u));
                }
            }
        }
    }

    public final void U2() {
        m2.j("FinderVideoPassive", "resetPlayers: playingView = " + this.f295940x + ", musicPlayer = " + this.f295941y + ", livePlayer = " + this.f295942z, null);
        o9 o9Var = this.f295940x;
        if (o9Var != null) {
            FinderThumbPlayerProxy finderThumbPlayerProxy = o9Var instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) o9Var : null;
            if (finderThumbPlayerProxy != null) {
                finderThumbPlayerProxy.setVideoViewCallback(null);
                finderThumbPlayerProxy.setLifecycle(null);
            }
            o9Var.setVideoPlayLifecycle(null);
            o9Var.c();
            o9Var.b();
        }
        this.f295940x = null;
        uf2.h hVar = this.f295941y;
        if (hVar != null) {
            hVar.stop();
            hVar.release();
        }
        this.f295941y = null;
        T2();
    }

    @Override // l52.q
    public void j2() {
        zh1.x xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da();
        if (xVarDa != null) {
            xVarDa.m0();
        }
        V2(this, false, false, false, 4, null);
        o9 o9Var = this.f295940x;
        if (o9Var != null) {
            o9Var.setMute(false);
        }
        uf2.h hVar = this.f295941y;
        if (hVar != null) {
            hVar.setMute(false);
        }
        s1 s1Var = this.f295942z;
        if (s1Var != null) {
            s1Var.setMute(false);
        }
    }

    @Override // l52.q
    public View.OnClickListener k2() {
        return new u0(new c(this));
    }

    @Override // l52.q
    public View.OnClickListener l2() {
        return new v0(this);
    }

    @Override // l52.q
    public boolean n2() {
        FinderObject finderObjectC;
        FinderObject finderObject;
        ku0 ku0Var;
        n53.h1 h1VarG0;
        byte[] bArrUR_F084;
        zd2 object_extend;
        ku0 ku0Var2;
        f94 f94Var;
        FeedData feedData;
        fa faVar = this.G;
        q0 q0Var = this.f295939w;
        long feedId = (q0Var == null || (feedData = q0Var.f295959h) == null) ? 0L : feedData.getFeedId();
        L.a().G2().d();
        boolean zQ2 = Q2();
        oh5.g gVar = fa.f102003d;
        if (!((Boolean) ((oh5.n) fa.f102004e).getValue()).booleanValue() || (faVar == null && !zQ2)) {
            m2.j("FinderVideoPassive", "interceptVideoPlayCompletion playerLoader is null", null);
            if (this.F) {
                S2(5);
            }
            return false;
        }
        if (feedId == 0) {
            m2.j("FinderVideoPassive", "interceptVideoPlayCompletion current feedId is empty", null);
            return false;
        }
        q0 q0Var2 = this.f295939w;
        FinderObject finderObject2 = (q0Var2 == null || (f94Var = q0Var2.f295965n) == null) ? null : (FinderObject) f94Var.getCustom(11);
        Integer numValueOf = (finderObject2 == null || (object_extend = finderObject2.getObject_extend()) == null || (ku0Var2 = (ku0) object_extend.getCustom(38)) == null) ? null : Integer.valueOf(ku0Var2.getInteger(0));
        if (numValueOf != null && numValueOf.intValue() == 2) {
            m2.j("FinderVideoPassive", "try delete see later on video play end id:" + finderObject2.getId(), null);
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new c1(finderObject2, null), 3, null);
        }
        if (zQ2) {
            n53.i0 i0VarA = n53.k0.f308962d.a();
            l30 l30Var = (i0VarA == null || (h1VarG0 = ((n53.k0) i0VarA).g0()) == null || (bArrUR_F084 = UR_2D5C.UR_F084(((n53.i1) h1VarG0).getCppPointer())) == null) ? null : (l30) n53.f0.b(bArrUR_F084, new l30());
            if ((l30Var != null ? l30Var.b() : null) != null) {
                try {
                    FinderObject finderObject3 = new FinderObject();
                    sl slVarB = l30Var.b();
                    com.tencent.mm.protobuf.f from = finderObject3.parseFrom(slVarB != null ? slVarB.toByteArray() : null);
                    kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderObject");
                    finderObjectC = (FinderObject) from;
                } catch (Exception unused) {
                    m2.j("FinderVideoPassive", "interceptVideoPlayCompletion parseFrom finderObjec failed", null);
                    finderObjectC = null;
                }
                finderObject = finderObjectC;
            }
            finderObject = null;
        } else {
            if (faVar != null) {
                finderObjectC = faVar.c(feedId);
                finderObject = finderObjectC;
            }
            finderObject = null;
        }
        if (finderObject == null) {
            S2(5);
            m2.j("FinderVideoPassive", "interceptVideoPlayCompletion getNextPlayItem is null", null);
            return false;
        }
        FinderItem finderItemA = FinderItem.Companion.a(finderObject, 0);
        FeedData feedDataB = FeedData.Companion.b(finderItemA);
        if (feedDataB.getMediaList().isEmpty()) {
            m2.j("FinderVideoPassive", "interceptVideoPlayCompletion mediaList is isEmpty", null);
            return false;
        }
        S2(3);
        zd2 object_extend2 = finderObject.getObject_extend();
        int integer = (object_extend2 == null || (ku0Var = (ku0) object_extend2.getCustom(38)) == null) ? 0 : ku0Var.getInteger(0);
        String string = integer != 1 ? integer != 2 ? m2().getResources().getString(R.string.m40) : m2().getResources().getString(R.string.m41) : m2().getResources().getString(R.string.m3z);
        kotlin.jvm.internal.o.d(string);
        boolean z16 = this.F;
        m2().f(new v0(this), k2());
        m2().setPadding(0, 0, 0, 0);
        FinderMegaVideoMiniView finderMegaVideoMiniViewM2 = m2();
        finderMegaVideoMiniViewM2.getClass();
        finderMegaVideoMiniViewM2.d();
        finderMegaVideoMiniViewM2.e();
        int iB = is4.a.b(finderMegaVideoMiniViewM2.getContext(), z16 ? 24 : 12);
        TextView textView = finderMegaVideoMiniViewM2.f114122d;
        textView.setPadding(iB, (int) (iB * 1.5d), iB, iB / 2);
        textView.setVisibility(0);
        textView.setText(string);
        textView.setTextSize(12.0f);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.gravity = 17;
            textView.setLayoutParams(layoutParams2);
        }
        finderMegaVideoMiniViewM2.setBackgroundColor(finderMegaVideoMiniViewM2.getContext().getColor(R.color.aer));
        finderMegaVideoMiniViewM2.setContentDescription(finderMegaVideoMiniViewM2.getResources().getString(R.string.jp5) + ", " + string);
        BallInfo ballInfo = this.f87720d;
        ballInfo.f87642o.f87657d = false;
        ballInfo.f87643p.f87654d = null;
        FinderObject finderObject4 = finderObject;
        q.p2(this, false, false, 0, false, false, false, false, false, false, false, TXLiveConstants.PUSH_EVT_ROOM_IN_FAILED, null);
        n53.c0 c0Var = n53.c0.f308945a;
        m2.j("MicroMsg.MegaVideoPreloadJavaStatic", "startPreloadImpl id " + ah0.v.t(finderObject4.getId()) + ", commentScene 162", null);
        sl[] slVarArr = {new sl().parseFrom(finderObject4.toByteArray())};
        n53.d0 d0VarA = n53.c0.f308945a.a();
        if (d0VarA != null) {
            UR_42C7.UR_E604(((n53.e0) d0VarA).getCppPointer(), n53.f0.a(slVarArr), 162, 1);
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        e1 e1Var = new e1(this, finderItemA, feedDataB, feedId, zQ2);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.w(e1Var, 3000L, "MicroMsg.FinderVideoPassiveMiniViewHelper");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0020  */
    @Override // l52.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q2() {
        /*
            r9 = this;
            xm2.o9 r0 = r9.f295940x
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Le
            boolean r0 = r0.isPlaying()
            if (r0 != r2) goto Le
            r0 = r2
            goto Lf
        Le:
            r0 = r1
        Lf:
            if (r0 != 0) goto L20
            l52.s1 r0 = r9.f295942z
            if (r0 == 0) goto L1e
            com.tencent.mm.plugin.finder.video.FinderLivePlayView r0 = (com.tencent.mm.plugin.finder.video.FinderLivePlayView) r0
            boolean r0 = r0.isPlaying()
            if (r0 != r2) goto L1e
            r1 = r2
        L1e:
            if (r1 == 0) goto L33
        L20:
            java.lang.Class<wt.e0> r0 = wt.e0.class
            bv4.m r0 = bv4.n0.c(r0)
            wt.e0 r0 = (wt.e0) r0
            vt.i0 r0 = (vt.i0) r0
            zh1.x r0 = r0.da()
            if (r0 == 0) goto L33
            r0.e0()
        L33:
            r4 = 1
            r5 = 0
            r6 = 0
            r7 = 4
            r8 = 0
            r3 = r9
            V2(r3, r4, r5, r6, r7, r8)
            xm2.o9 r0 = r9.f295940x
            if (r0 == 0) goto L43
            r0.setMute(r2)
        L43:
            uf2.h r0 = r9.f295941y
            if (r0 == 0) goto L4a
            r0.setMute(r2)
        L4a:
            l52.s1 r0 = r9.f295942z
            if (r0 == 0) goto L51
            r0.setMute(r2)
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.p1.q2():void");
    }

    @Override // l52.q
    public void r2(int i16, int i17) {
        fa faVar;
        FeedData feedData;
        FeedData feedData2;
        if (Q2()) {
            oh5.g gVar = fa.f102003d;
            faVar = (fa) ((oh5.n) fa.f102005f).getValue();
        } else {
            faVar = this.G;
        }
        fa faVar2 = faVar;
        if (faVar2 == null) {
            return;
        }
        q0 q0Var = this.f295939w;
        Long lValueOf = (q0Var == null || (feedData2 = q0Var.f295959h) == null) ? null : Long.valueOf(feedData2.getFeedId());
        if (lValueOf != null) {
            if (lValueOf.longValue() == faVar2.f102007b) {
                return;
            }
            long j16 = i16;
            oh5.g gVar2 = fa.f102003d;
            if (j16 + ((Number) ((oh5.n) fa.f102003d).getValue()).longValue() < i17) {
                return;
            }
            if (!Q2()) {
                long jLongValue = lValueOf.longValue();
                q0 q0Var2 = this.B;
                faVar2.a(jLongValue, (q0Var2 == null || (feedData = q0Var2.f295959h) == null) ? null : feedData.getNonceId(), (60 & 4) != 0 ? null : null, (60 & 8) != 0 ? null : null, (60 & 16) != 0 ? null : null, (60 & 32) != 0 ? null : null);
                return;
            }
            n53.i0 i0VarA = n53.k0.f308962d.a();
            n53.h1 h1VarG0 = i0VarA != null ? ((n53.k0) i0VarA).g0() : null;
            if (h1VarG0 != null) {
                n53.i1 i1Var = (n53.i1) h1VarG0;
                if (UR_2D5C.UR_211C(i1Var.getCppPointer()).length() == 0) {
                    BaseObjectDef baseObjectDefUR_14D9 = UR_2D5C.UR_14D9(i1Var.getCppPointer());
                    kotlin.jvm.internal.o.e(baseObjectDefUR_14D9, "null cannot be cast to non-null type com.tencent.mm.plugin.mega_video.ur.FeedFlowModel");
                    h1 h1Var = h1.f295906d;
                    n53.q qVar = new n53.q();
                    qVar.f308982e = h1Var;
                    UR_2809.UR_040A(((n53.f) ((n53.e) baseObjectDefUR_14D9)).getCppPointer(), 2, qVar);
                }
            }
        }
    }

    @Override // l52.q
    public void s2() {
        p0 p0Var;
        p0 p0Var2;
        o0 o0Var = L;
        q0 q0Var = o0Var.a().f295939w;
        if (q0Var != null && (p0Var2 = q0Var.f295962k) != null) {
            p0Var2.f295936b = SystemClock.elapsedRealtime();
        }
        q0 q0Var2 = o0Var.a().f295939w;
        if (q0Var2 == null || (p0Var = q0Var2.f295963l) == null) {
            return;
        }
        p0Var.f295936b = SystemClock.elapsedRealtime();
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public boolean t1() {
        return true;
    }

    @Override // l52.q
    public void t2() {
        p0 p0Var;
        p0 p0Var2;
        o0 o0Var = L;
        q0 q0Var = o0Var.a().f295939w;
        if (q0Var != null && (p0Var2 = q0Var.f295962k) != null) {
            p0Var2.f295936b = SystemClock.elapsedRealtime();
        }
        q0 q0Var2 = o0Var.a().f295939w;
        if (q0Var2 == null || (p0Var = q0Var2.f295963l) == null) {
            return;
        }
        p0Var.f295936b = SystemClock.elapsedRealtime();
    }

    @Override // l52.q
    public void u2() {
        p0 p0Var;
        p0 p0Var2;
        o0 o0Var = L;
        q0 q0Var = o0Var.a().f295939w;
        if (q0Var != null && (p0Var2 = q0Var.f295962k) != null) {
            if (p0Var2.f295936b > 0) {
                p0Var2.f295937c += SystemClock.elapsedRealtime() - p0Var2.f295936b;
            }
            p0Var2.f295936b = 0L;
        }
        q0 q0Var2 = o0Var.a().f295939w;
        if (q0Var2 == null || (p0Var = q0Var2.f295963l) == null) {
            return;
        }
        if (p0Var.f295936b > 0) {
            p0Var.f295937c += SystemClock.elapsedRealtime() - p0Var.f295936b;
        }
        p0Var.f295936b = 0L;
    }

    @Override // l52.q
    public void v2() {
        super.v2();
        dead();
    }

    @Override // l52.q
    public boolean w2() {
        sb5.m eventDetector;
        sb5.k eventDetectorAdapter;
        ((rd5.t0) rd5.t0.f344539d).A("MicroMsg.FinderVideoPassiveMiniViewHelper");
        this.G = null;
        this.F = false;
        o9 o9Var = this.f295940x;
        if (o9Var != null && (eventDetector = o9Var.getEventDetector()) != null && (eventDetectorAdapter = eventDetector.getEventDetectorAdapter()) != null) {
            ((sb5.d) eventDetectorAdapter).b(null);
        }
        U2();
        q0 q0Var = this.f295939w;
        if (q0Var != null) {
            this.H = q0Var;
        }
        this.f295939w = null;
        this.B = null;
        return super.w2();
    }

    @Override // com.tencent.mm.plugin.ball.service.d, zh1.t
    public void x(int i16, String str) {
        super.x(i16, str);
        A1().f87673f = 24;
    }
}
