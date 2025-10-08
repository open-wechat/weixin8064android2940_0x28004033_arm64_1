package dz0;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.tencent.matrix.lifecycle.owners.ProcessUIStartedStateOwner;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.ExptChangeEvent;
import com.tencent.mm.autogen.events.FinderVideoCtrlEvent;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import com.tencent.mm.plugin.FinderCommonFeatureService$entryConfigChangeListener$1;
import com.tencent.mm.plugin.finder.feed.ah;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.a30;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.storage.c30;
import com.tencent.mm.plugin.finder.storage.fd0;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.gd0;
import com.tencent.mm.plugin.finder.storage.h50;
import com.tencent.mm.plugin.finder.storage.m30;
import com.tencent.mm.plugin.finder.storage.n30;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.plugin.finder.storage.p40;
import com.tencent.mm.plugin.finder.storage.r20;
import com.tencent.mm.plugin.finder.storage.rc0;
import com.tencent.mm.plugin.finder.storage.t40;
import com.tencent.mm.plugin.finder.storage.u40;
import com.tencent.mm.plugin.finder.storage.uc0;
import com.tencent.mm.plugin.finder.storage.v20;
import com.tencent.mm.plugin.finder.storage.w40;
import com.tencent.mm.plugin.finder.ui.FinderPostAtUI;
import com.tencent.mm.plugin.finder.uniComments.TextStatusCommentDrawer;
import com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.teenmode.FinderTeenModeLimitVM;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.recordvideo.activity.MMRecordUI;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.xlog.app.XLogSetup;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tencent.wechat.aff.finder.FinderCppToNativeOnLoader;
import com.tencent.wechat.aff.finder.FinderDataService;
import dl.pd;
import java.io.IOException;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.ib;
import wq4.al2;
import wq4.bm0;
import wq4.ed2;
import wq4.f94;
import wq4.hj0;
import wq4.ik2;
import wq4.j51;
import wq4.je2;
import wq4.jp1;
import wq4.k04;
import wq4.kr2;
import wq4.lk2;
import wq4.n14;
import wq4.po0;
import wq4.tl0;
import wq4.uz1;
import wq4.we2;
import wq4.wm0;
import wq4.x04;
import wq4.zk0;

@cv4.b(dependencies = {gw1.i.class, m00.g0.class})
/* loaded from: classes9.dex */
public final class w6 extends gu4.k0 implements pp2.f5, com.tencent.mm.modelbase.u0 {
    public final oh5.g A;
    public final oh5.g B;
    public final oh5.g C;
    public final oh5.g D;
    public final oh5.g E;
    public final oh5.g F;
    public final oh5.g G;
    public final oh5.g H;
    public final oh5.g I;

    /* renamed from: J */
    public final oh5.g f217465J;
    public gd0 K;
    public n30 L;
    public p40 M;
    public final k42.i0 N;
    public final b32.c P;
    public final oh5.g Q;
    public pp2.z8 R;
    public final oh5.g S;
    public final kotlinx.coroutines.x0 T;
    public final kotlinx.coroutines.x0 U;
    public final oh5.g V;
    public final oh5.g W;
    public xm2.y8 X;
    public final oh5.g Y;
    public final oh5.g Z;

    /* renamed from: g */
    public final String f217466g;

    /* renamed from: h */
    public final String f217467h;

    /* renamed from: i */
    public final xu4.a0[] f217468i;

    /* renamed from: l1 */
    public volatile boolean f217469l1;

    /* renamed from: m */
    public final xu4.a0[] f217470m;

    /* renamed from: n */
    public final xu4.a0[] f217471n;

    /* renamed from: o */
    public final xu4.a0[] f217472o;

    /* renamed from: p */
    public final oh5.g f217473p;

    /* renamed from: p0 */
    public final pa f217474p0;

    /* renamed from: p1 */
    public long f217475p1;

    /* renamed from: q */
    public final oh5.g f217476q;

    /* renamed from: q1 */
    public final v3 f217477q1;

    /* renamed from: r */
    public final oh5.g f217478r;

    /* renamed from: r1 */
    public final j2 f217479r1;

    /* renamed from: s */
    public final oh5.g f217480s;

    /* renamed from: s1 */
    public final s5 f217481s1;

    /* renamed from: t */
    public final oh5.g f217482t;

    /* renamed from: t1 */
    public final ConcurrentHashMap f217483t1;

    /* renamed from: u */
    public final oh5.g f217484u;

    /* renamed from: u1 */
    public final HashMap f217485u1;

    /* renamed from: v */
    public final oh5.g f217486v;

    /* renamed from: w */
    public final oh5.g f217487w;

    /* renamed from: x */
    public final oh5.g f217488x;

    /* renamed from: x0 */
    public final oh5.g f217489x0;

    /* renamed from: y */
    public final oh5.g f217490y;

    /* renamed from: y0 */
    public final FinderCommonFeatureService$entryConfigChangeListener$1 f217491y0;

    /* renamed from: z */
    public final oh5.g f217492z;

    /* JADX WARN: Type inference failed for: r1v60, types: [com.tencent.mm.plugin.FinderCommonFeatureService$entryConfigChangeListener$1] */
    public w6() {
        super("FinderUIC");
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        this.f217466g = com.tencent.mm.sdk.platformtools.z2.b("FinderMM029.dbFinderMention001.db".getBytes());
        this.f217467h = com.tencent.mm.sdk.platformtools.z2.b("FinderMM029.dbFinderMention001.db".getBytes());
        this.f217468i = new xu4.a0[]{null};
        this.f217470m = new xu4.a0[]{null};
        this.f217471n = new xu4.a0[]{null};
        this.f217472o = new xu4.a0[]{null};
        this.f217473p = oh5.h.a(new f4(this));
        this.f217476q = oh5.h.a(new o4(this));
        this.f217478r = oh5.h.a(new n4(this));
        oh5.h.a(new a5(this));
        this.f217480s = oh5.h.a(new i4(this));
        this.f217482t = oh5.h.a(new h4(this));
        this.f217484u = oh5.h.a(new c4(this));
        this.f217486v = oh5.h.a(new k4(this));
        this.f217487w = oh5.h.a(new b5(this));
        this.f217488x = oh5.h.a(new q4(this));
        this.f217490y = oh5.h.a(new r4(this));
        this.f217492z = oh5.h.a(new l4(this));
        this.A = oh5.h.a(new c5(this));
        this.B = oh5.h.a(new m4(this));
        this.C = oh5.h.a(new x4(this));
        this.D = oh5.h.a(w4.f217464d);
        this.E = oh5.h.a(v4.f217449d);
        this.F = oh5.h.a(new y4(this));
        this.G = oh5.h.a(new t4(this));
        this.H = oh5.h.a(new g4(this));
        this.I = oh5.h.a(new z4(this));
        this.f217465J = oh5.h.a(new s4(this));
        this.N = new k42.i0();
        this.P = new b32.c();
        this.Q = oh5.h.a(g2.f217178d);
        this.S = oh5.h.a(d5.f217124d);
        this.T = kotlinx.coroutines.y0.a(((kotlinx.coroutines.b3) kotlinx.coroutines.r3.a(null, 1, null)).plus(kotlinx.coroutines.p1.f293216c));
        this.U = kotlinx.coroutines.y0.a(((kotlinx.coroutines.b3) kotlinx.coroutines.r3.a(null, 1, null)).plus(kotlinx.coroutines.internal.b0.f293133a));
        this.V = oh5.h.a(t5.f217390d);
        this.W = oh5.h.a(p4.f217322d);
        this.Y = oh5.h.a(d4.f217123d);
        this.Z = oh5.h.a(e4.f217142d);
        this.f217474p0 = (pa) bv4.n0.c(pa.class);
        this.f217489x0 = oh5.h.a(j4.f217227d);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f217491y0 = new IListener<ExptChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.FinderCommonFeatureService$entryConfigChangeListener$1
            {
                this.__eventId = -31521245;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExptChangeEvent event = (ExptChangeEvent) iEvent;
                o.g(event, "event");
                this.f68222d.sb();
                return false;
            }
        };
        this.f217477q1 = new v3();
        this.f217479r1 = new j2(this);
        this.f217481s1 = new s5();
        this.f217483t1 = new ConcurrentHashMap();
        new ArrayList();
        this.f217485u1 = new HashMap();
    }

    public static final HashMap da(w6 w6Var) {
        w6Var.getClass();
        HashMap map = new HashMap();
        map.put(1369323289, n3.f217287a);
        map.put(643438356, o3.f217309a);
        ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
        HashMap map2 = new HashMap();
        int i16 = gl.r4.T2;
        map2.put(633857321, com.tencent.mm.feature.finder.live.a3.f62755a);
        map.putAll(map2);
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0120 A[Catch: all -> 0x0142, TryCatch #1 {all -> 0x0142, blocks: (B:68:0x0039, B:73:0x0053, B:76:0x005c, B:78:0x0064, B:104:0x0139, B:79:0x007f, B:97:0x00f5, B:100:0x00fe, B:102:0x0106, B:103:0x0120, B:96:0x00eb, B:72:0x0049, B:69:0x003b, B:93:0x00dd), top: B:117:0x0039, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00d2 A[Catch: all -> 0x0140, TRY_LEAVE, TryCatch #0 {all -> 0x0140, blocks: (B:85:0x00a6, B:88:0x00af, B:90:0x00b7, B:91:0x00d2, B:84:0x009c, B:81:0x008e), top: B:116:0x008c, inners: #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final xu4.a0 fa(dz0.w6 r13, java.lang.String r14, java.util.HashMap r15) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.w6.fa(dz0.w6, java.lang.String, java.util.HashMap):xu4.a0");
    }

    public static final void ic(kotlin.jvm.internal.h0 h0Var, Context context) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = (com.tencent.mm.ui.widget.dialog.r3) h0Var.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        h0Var.f292782d = com.tencent.mm.ui.widget.dialog.r3.g(context, context.getString(R.string.zq), false, 3, null);
    }

    public static final pp2.v8 le(w6 w6Var) {
        if (!((Boolean) ((oh5.n) ((to2.g1) d05.u.f207372a.e(w6.class).a(to2.g1.class)).f366233g).getValue()).booleanValue()) {
            return w6Var.ge();
        }
        w6Var.getClass();
        rg0.j1.b().c();
        return (dl2.f0) ((oh5.n) w6Var.E).getValue();
    }

    public final h50 Ad() {
        return (h50) ((oh5.n) this.f217465J).getValue();
    }

    public void Af(n14 n14Var) {
        StringBuilder sb6 = new StringBuilder("notifyRedPacketCoverEditResult success:");
        sb6.append(n14Var != null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderOpenRedPacketEditPageHelper", sb6.toString(), null);
        if (n14Var != null) {
            pp2.m4 m4Var = q52.b0.f333194d;
            if (m4Var != null) {
                m4Var.a(n14Var);
            }
        } else {
            pp2.m4 m4Var2 = q52.b0.f333195e;
            if (m4Var2 != null) {
                m4Var2.a(-1);
            }
        }
        q52.b0.f333194d = null;
        q52.b0.f333195e = null;
    }

    public com.tencent.mm.modelbase.n1 Ba(String req_username, long j16, com.tencent.mm.protobuf.g gVar, int i16, al2 al2Var, int i17, long j17, boolean z16, Integer num, Long l16) {
        kotlin.jvm.internal.o.g(req_username, "req_username");
        g32.r6 r6Var = new g32.r6(req_username, j16, gVar, i16, al2Var, i17, j17, z16, null, 0L, num, l16, null, false, false, null, false, null, 258816, null);
        rg0.j1.d().g(r6Var);
        return r6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object Bf(android.content.Context r18, wq4.z05 r19, long r20, long r22, com.tencent.mm.protobuf.g r24, java.lang.String r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.w6.Bf(android.content.Context, wq4.z05, long, long, com.tencent.mm.protobuf.g, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void Ca(Context context, String tip, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(tip, "tip");
        if (com.tencent.mm.sdk.platformtools.x8.K0(np2.c.e(context))) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "need create finder contact", null);
            String string = context.getString(R.string.crn);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            com.tencent.mm.plugin.finder.assist.q1.f97009a.a(context, context.getString(R.string.crv), !com.tencent.mm.sdk.platformtools.x8.K0(tip) ? tip : string, context.getString(R.string.crr), context.getString(R.string.crl), new p2(false, i16, context), new q2(false), new r2(false));
        }
    }

    public void Cd(String str, pp2.m4 m4Var) {
        lf0.e eVar;
        if (str != null) {
            try {
                lf0.g gVar = new lf0.g(str);
                String strOptString = gVar.optString("businessType");
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "getFinderRedDot json: " + str + " businessType:" + strOptString, null);
                HashSet hashSet = new HashSet();
                Object objOpt = gVar.opt("redDotPath");
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "redDotPath :" + objOpt, null);
                if (objOpt instanceof String) {
                    eVar = new lf0.e((String) objOpt);
                } else if (objOpt instanceof lf0.e) {
                    kotlin.jvm.internal.o.d(objOpt);
                    eVar = (lf0.e) objOpt;
                } else {
                    eVar = new lf0.e("");
                }
                int length = eVar.length();
                for (int i16 = 0; i16 < length; i16++) {
                    String string = eVar.get(i16).toString();
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "getFinderRedDot path:" + string, null);
                    hashSet.add(string);
                }
                com.tencent.mm.plugin.finder.extension.reddot.o2 o2Var = com.tencent.mm.plugin.finder.extension.reddot.o2.f99957a;
                kotlin.jvm.internal.o.d(strOptString);
                String strB = o2Var.b(hashSet, strOptString);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "redDots :" + strB, null);
                if (m4Var != null) {
                    m4Var.a(strB);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderCommonFeatureService", e16, "getFinderRedDot exception", new Object[0]);
            }
        }
    }

    public wm0 Ce() {
        wm0 wm0Var = new wm0();
        Object objL = rg0.j1.u().d().l(67591, null);
        String str = objL instanceof String ? (String) objL : null;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "lbs location is null, no cached data!", null);
        } else {
            try {
                kotlin.jvm.internal.o.d(str);
                String[] strArr = (String[]) wk5.n0.b0(str, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
                wm0Var.set(1, Float.valueOf(Integer.valueOf(strArr[2]).intValue() / 1000000.0f));
                wm0Var.set(0, Float.valueOf(Integer.valueOf(strArr[3]).intValue() / 1000000.0f));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderCommonFeatureService", "getCurrentGPSData parse value error.", e16);
            }
        }
        return wm0Var;
    }

    public void Db(Context context, Intent intent) {
        boolean z16;
        ComponentName componentName;
        ComponentName componentName2;
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            return;
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        String stringExtra = intent.getStringExtra("KEY_FINDER_POST_ASYNC_AIGC_TASK_ID");
        bv4.m mVarC = bv4.n0.c(jb0.v.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        int i16 = MMRecordUI.f146413s;
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        Object systemService = context2.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null) {
            z16 = false;
        } else {
            try {
                Iterator<ActivityManager.AppTask> it = activityManager.getAppTasks().iterator();
                while (it.hasNext()) {
                    try {
                        ActivityManager.RecentTaskInfo taskInfo = it.next().getTaskInfo();
                        componentName = taskInfo.topActivity;
                        componentName2 = taskInfo.baseActivity;
                    } catch (Exception unused) {
                    }
                    if (kotlin.jvm.internal.o.b(componentName != null ? componentName.getClassName() : null, MMRecordUI.class.getName())) {
                        break;
                    }
                    if (kotlin.jvm.internal.o.b(componentName2 != null ? componentName2.getClassName() : null, MMRecordUI.class.getName())) {
                        break;
                    }
                }
            } catch (Exception unused2) {
            }
            try {
                for (ActivityManager.RunningTaskInfo runningTaskInfo : activityManager.getRunningTasks(Integer.MAX_VALUE)) {
                    ComponentName componentName3 = runningTaskInfo.topActivity;
                    ComponentName componentName4 = runningTaskInfo.baseActivity;
                    if (!kotlin.jvm.internal.o.b(componentName3 != null ? componentName3.getClassName() : null, MMRecordUI.class.getName())) {
                        if (kotlin.jvm.internal.o.b(componentName4 != null ? componentName4.getClassName() : null, MMRecordUI.class.getName())) {
                        }
                    }
                    z16 = true;
                }
            } catch (Exception unused3) {
            }
            z16 = false;
        }
        if (!z16) {
            AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
            kotlinx.coroutines.x0 x0VarB = appCompatActivity != null ? us4.m.b(appCompatActivity) : kotlinx.coroutines.h2.f293122d;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(x0VarB, kotlinx.coroutines.internal.b0.f293133a, null, new b4(stringExtra, context, intent, h0Var, null), 2, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "enterFinderAIGCGeneratePreviewUI " + stringExtra + " >> task return for isRecording", null);
        int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = context.getString(R.string.o88);
        b4Var.c();
    }

    public boolean Dg() {
        return si2.a.f356514a.a();
    }

    public String Ed() {
        AppCompatActivity context;
        Intent intent;
        String stringExtra;
        String str = fk2.p0.f230542b;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "keep searchH5 contextId", null);
        Context contextXg = ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Xg();
        MMActivity mMActivity = contextXg instanceof MMActivity ? (MMActivity) contextXg : null;
        return (mMActivity == null || (context = mMActivity.getContext()) == null || (intent = context.getIntent()) == null || (stringExtra = intent.getStringExtra("key_context_id")) == null) ? str : stringExtra;
    }

    public void Fa() {
        if (!Ie()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "[checkInsertLiveTaskRedDot] hasFinderAccount = false", null);
            return;
        }
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_MY_FINDER_LIVE_TASK_REDDOT_FLAG_INT_SYNC;
        if (r2VarD.r(y2Var, 0) == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "[checkInsertLiveTaskRedDot] hasShow = true", null);
            return;
        }
        if (!b32.h.f11556a.d("Entrance_PrimarySetting")) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "[checkInsertLiveTaskRedDot] getLiveTaskEnable = false", null);
            return;
        }
        pp2.z8 z8VarKe = ((w6) bv4.n0.c(w6.class)).ke();
        lk2 lk2Var = new lk2();
        lk2Var.f404138h = String.valueOf(kc.c());
        lk2Var.f404134d = 50000;
        lk2Var.f404135e = TXLiveConstants.PUSH_EVT_ROOM_OUT;
        kr2 kr2Var = new kr2();
        kr2Var.f403372d = 1;
        kr2Var.f403376h = 1;
        kr2Var.f403377i = "TLPersonalCenter";
        lk2Var.f404137g.add(kr2Var);
        kr2 kr2Var2 = new kr2();
        kr2Var2.f403372d = 1;
        kr2Var2.f403376h = 1;
        kr2Var2.f403377i = "FinderPosterEntrance";
        lk2Var.f404137g.add(kr2Var2);
        kr2 kr2Var3 = new kr2();
        kr2Var3.f403372d = 1;
        kr2Var3.f403376h = 1;
        kr2Var3.f403377i = "FinderSettingLiveTask";
        lk2Var.f404137g.add(kr2Var3);
        pp2.z8.u0(z8VarKe, lk2Var, "checkInsertLiveTaskRedDot", null, true, null, 20, null);
        rg0.j1.u().d().x(y2Var, 1);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "checkInsertLiveTaskRedDot", null);
    }

    public pp2.t9 Fd() {
        return com.tencent.mm.plugin.finder.service.m4.f118706a;
    }

    public final fd0 Fe() {
        return (fd0) ((oh5.n) this.A).getValue();
    }

    public void Hb(Context context, String str, int i16, String str2) {
        kotlin.jvm.internal.o.g(context, "context");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "enterProfileForWxPay finderUserName empty", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "enterProfileForWxPay finderUserName:" + str + ", enterCommentScene:" + i16 + ", extraInfo:" + str2, null);
        Intent intent = new Intent();
        intent.putExtra("finder_username", str);
        if (str2 == null) {
            str2 = "";
        }
        intent.putExtra("key_extra_info", str2);
        if (i16 > 0) {
            ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(i16, 2, 32, intent);
        }
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(context, intent);
    }

    public Object He(Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).b(new n5(nVar));
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public void Hg(long j16, String mediaId, String originalMediaId, String url, int i16, String specFormat, int i17, long j17, long j18, int i18, int i19, String str, String str2, boolean z16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(originalMediaId, "originalMediaId");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(specFormat, "specFormat");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "storeFinderMediaCache mediaId" + mediaId + " cacheSize:" + j17 + " totalSize:" + j18 + " state:" + i18 + " specFormat:" + specFormat, null);
        dl2.w.h(dl2.w.f214876a, j16, mediaId, originalMediaId, url, i16, specFormat, i17, j17, j18, i18, i19, str, str2, z16, false, 16384, null);
    }

    public boolean Ia(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        ff2.f fVar = ff2.f.f228669a;
        ff2.d dVar = (ff2.d) ((HashMap) ff2.f.f228670b).get(name);
        String str = "checkMemberStatusWithoutCgi name=" + name + " %d";
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(dVar != null ? dVar.f228665c : -1);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMemberStatusManager", str, objArr);
        return dVar != null && dVar.f228663a && kc.c() / ((long) 1000) <= dVar.f228666d && dVar.f228665c == 1;
    }

    public boolean Ie() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return np2.c.e(context).length() > 0;
    }

    public void Jb(com.tencent.mm.plugin.finder.extension.reddot.i2 actionType) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(actionType, "actionType");
        pp2.z8 z8Var = this.R;
        if (z8Var != null) {
            z8Var.t(actionType);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderCommonFeatureService", "exitFindTab(" + actionType + ") but redDotManager is null!", null);
        }
    }

    public a30 Jc() {
        return (a30) this.H.getValue();
    }

    public v52.c5 Jd() {
        return v52.p3.f378610a;
    }

    public boolean Je() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (com.tencent.mm.sdk.platformtools.x8.K0(np2.c.e(context))) {
            return false;
        }
        return !cl2.e0.f24667a.j(r0, 1).isEmpty();
    }

    public String Jg(int i16) {
        int iHashCode;
        if (i16 > 99990) {
            String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.d0u);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        if (i16 <= 9990) {
            return String.valueOf(i16);
        }
        DecimalFormat decimalFormat = new DecimalFormat("0.#");
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        String strF = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        if (strF == null || ((iHashCode = strF.hashCode()) == 115861276 ? !strF.equals("zh_CN") : iHashCode == 115861428 ? !strF.equals("zh_HK") : !(iHashCode == 115861812 && strF.equals("zh_TW")))) {
            return decimalFormat.format(Float.valueOf(i16 / 1000)) + com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f7y);
        }
        return decimalFormat.format(Float.valueOf(i16 / 10000)) + com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f7x);
    }

    public void Ka(jp1 jp1Var, int i16) {
        uz1 uz1Var;
        uz1 uz1Var2;
        long j16 = (jp1Var == null || (uz1Var2 = (uz1) jp1Var.getCustom(44)) == null) ? 0L : uz1Var2.getLong(12);
        long j17 = (jp1Var == null || (uz1Var = (uz1) jp1Var.getCustom(44)) == null) ? 0L : uz1Var.getLong(13);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "checkPreloadReplayFeed, replayFeedId:" + ah0.v.t(j16) + ", replay_control_flag:" + j17, null);
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119208s).getValue()).p()).intValue() == 1 || (j16 != 0 && ah0.v.z(j17, 1L))) {
            com.tencent.mm.plugin.finder.service.m2 m2Var = (com.tencent.mm.plugin.finder.service.m2) ((pp2.d6) bv4.n0.c(pp2.d6.class));
            m2Var.getClass();
            FinderItem finderItemH = cl2.k.f24702a.h(j16);
            if (finderItemH != null && finderItemH.isUrlValid()) {
                m2Var.da(finderItemH.getFinderObject(), i16, 1);
            } else {
                ((d2) ((pa) bv4.n0.c(pa.class))).aa(j16).j().K(new com.tencent.mm.plugin.finder.service.h2(m2Var, i16, 1));
            }
        }
    }

    public String Kd(com.tencent.mm.modelbase.n1 scene) {
        String str;
        kotlin.jvm.internal.o.g(scene, "scene");
        g32.s5 s5Var = scene instanceof g32.s5 ? (g32.s5) scene : null;
        if (s5Var == null) {
            return null;
        }
        try {
            List list = s5Var.f235717g;
            if (list == null) {
                return null;
            }
            if (!(!list.isEmpty())) {
                list = null;
            }
            if (list == null || (str = (String) ph5.n0.X(list)) == null) {
                return null;
            }
            return Uri.parse(str).getQueryParameter("promoter_token");
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n(s5Var.f235714d, th6, "getPromoterToken exception", new Object[0]);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final xu4.a0 Ke(xu4.a0[] a0VarArr, di5.a aVar) {
        if (a0VarArr[0] == 0) {
            synchronized (a0VarArr) {
                if (a0VarArr[0] == 0) {
                    a0VarArr[0] = aVar.invoke();
                }
            }
        }
        xu4.a0 a0Var = a0VarArr[0];
        kotlin.jvm.internal.o.d(a0Var);
        return a0Var;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02db A[Catch: all -> 0x0559, TRY_LEAVE, TryCatch #5 {all -> 0x0559, blocks: (B:235:0x02bd, B:236:0x02d5, B:238:0x02db), top: B:334:0x02bd }] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0331 A[Catch: all -> 0x03ea, Exception -> 0x03ed, TRY_LEAVE, TryCatch #1 {Exception -> 0x03ed, blocks: (B:245:0x0325, B:246:0x032b, B:248:0x0331), top: B:327:0x0325 }] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:360:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Kg() throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 1442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.w6.Kg():void");
    }

    public oh5.l Ld(boolean z16) {
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(w6.class).a(to2.c0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        to2.c0 c0Var = (to2.c0) c1VarA;
        oh5.l lVarC3 = c0Var.C3();
        if (!(((Number) lVarC3.f319907d).floatValue() == 0.0f)) {
            return lVarC3;
        }
        if (!(((Number) lVarC3.f319908e).floatValue() == 0.0f) || !z16) {
            return lVarC3;
        }
        to2.v vVarB3 = c0Var.B3();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "getLastLocation read global cache=" + vVarB3, null);
        return new oh5.l(Float.valueOf(vVarB3.f366385a), Float.valueOf(vVarB3.f366386b));
    }

    public void Ma() {
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_FINDER_IDENTITY_NORMAL_MSG_LAST_BUF_STRING_SYNC, "");
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_FINDER_IDENTITY_SYSTEM_MSG_LAST_BUF_STRING_SYNC, "");
        k12.b bVar = k12.b.f285577e;
        q12.c cVar = new q12.c(bVar.m0());
        cVar.field_messageLikeBuf = null;
        cVar.field_messageCommentBuf = null;
        cVar.field_messageFollowBuf = null;
        bVar.P2(cVar, q12.j.f332241w);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_FINDER_IDENTITY_NORMAL_MSG_LAST_BUF_WRITE_INT_SYNC, 0);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_FINDER_IDENTITY_SYSTEM_MSG_LAST_BUF_WRITE_INT_SYNC, 0);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_FINDER_IDENTITY_LIKE_MSG_LAST_BUF_WRITE_INT_SYNC, 0);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_FINDER_IDENTITY_COMMENT_MSG_LAST_BUF_WRITE_INT_SYNC, 0);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_FINDER_IDENTITY_FOLLOW_MSG_LAST_BUF_WRITE_INT_SYNC, 0);
    }

    public void Mb(String mpPassInfo, int i16, boolean z16) {
        FinderObject finderObjectOg;
        kotlin.jvm.internal.o.g(mpPassInfo, "mpPassInfo");
        try {
            we2 we2Var = new we2();
            we2Var.parseFrom(Base64.decode(mpPassInfo, 0));
            bv4.m mVarC = bv4.n0.c(ap.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            FinderItem finderItemAa = ap.i.aa((ap.i) mVarC, we2Var.getString(0), 0, 2, null);
            if (finderItemAa == null || (finderObjectOg = finderItemAa.getFeedObject()) == null) {
                String string = we2Var.getString(1);
                String string2 = we2Var.getString(0);
                if (string2 == null) {
                    string2 = "";
                }
                finderObjectOg = og(0L, string, i16, string2);
            }
            if (finderObjectOg != null) {
                al2 al2Var = new al2();
                al2Var.set(5, Integer.valueOf(i16));
                if (((Boolean) a20.f118939a.I0().p()).booleanValue()) {
                    jm2.d1 d1Var = jm2.d1.f281081b;
                    jm2.d1.a(jm2.d1.f281081b, FinderItem.Companion.a(finderObjectOg, 0), z16, 2, al2Var, 0, null, null, 112, null);
                } else {
                    jm2.o oVar = jm2.o.f281160e;
                    jm2.o.a(jm2.o.f281160e, FinderItem.Companion.a(finderObjectOg, 0), z16, 2, null, al2Var, 0, null, null, x61.b0.CTRL_INDEX, null);
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderCommonFeatureService", "favFeed e:" + th6, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public c75.c Mc(androidx.appcompat.app.AppCompatActivity r11) {
        /*
            r10 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.o.g(r11, r0)
            d05.z r0 = d05.z.f207384a
            d05.v r11 = r0.a(r11)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC> r0 = com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC.class
            androidx.lifecycle.c1 r11 = r11.a(r0)
            com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC r11 = (com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC) r11
            com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment r11 = r11.getActiveFragment()
            android.view.View r11 = r11.f193371h
            r0 = 0
            r1 = 0
            if (r11 == 0) goto L76
            r2 = 2131317737(0x7f0953e9, float:1.8253992E38)
            android.view.View r11 = r11.findViewById(r2)
            com.tencent.mm.view.RefreshLoadMoreLayout r11 = (com.tencent.mm.view.RefreshLoadMoreLayout) r11
            if (r11 == 0) goto L76
            androidx.recyclerview.widget.RecyclerView r11 = r11.getRecyclerView()
            if (r11 == 0) goto L76
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = r11.getLayoutManager()
            boolean r4 = r3 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r4 == 0) goto L3e
            androidx.recyclerview.widget.LinearLayoutManager r3 = (androidx.recyclerview.widget.LinearLayoutManager) r3
            goto L3f
        L3e:
            r3 = r1
        L3f:
            if (r3 == 0) goto L76
            int r4 = r3.t()
            int r3 = r3.x()
            if (r4 > r3) goto L76
            r5 = r0
            r6 = r1
        L4d:
            androidx.recyclerview.widget.h3 r7 = r11.p0(r4, r0)
            if (r7 != 0) goto L54
            goto L71
        L54:
            android.view.View r8 = r7.itemView
            java.lang.String r9 = "itemView"
            kotlin.jvm.internal.o.f(r8, r9)
            r8.getLocalVisibleRect(r2)
            int r8 = r2.height()
            if (r8 <= r5) goto L71
            int r5 = r2.height()
            boolean r6 = r7 instanceof c75.s0
            if (r6 == 0) goto L70
            c75.s0 r7 = (c75.s0) r7
            r6 = r7
            goto L71
        L70:
            r6 = r1
        L71:
            if (r4 == r3) goto L77
            int r4 = r4 + 1
            goto L4d
        L76:
            r6 = r1
        L77:
            if (r6 == 0) goto L89
            java.lang.Object r11 = r6.f20435i     // Catch: java.lang.Exception -> L7f
            c75.c r11 = (c75.c) r11     // Catch: java.lang.Exception -> L7f
            r1 = r11
            goto L89
        L7f:
            r11 = move-exception
            java.lang.String r2 = ""
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r3 = "Finder.FinderCommonFeatureService"
            com.tencent.mm.sdk.platformtools.m2.n(r3, r11, r2, r0)
        L89:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.w6.Mc(androidx.appcompat.app.AppCompatActivity):c75.c");
    }

    public String Md(com.tencent.mm.modelbase.n1 scene) {
        String str;
        kotlin.jvm.internal.o.g(scene, "scene");
        ib ibVar = scene instanceof ib ? (ib) scene : null;
        if (ibVar == null || (str = ibVar.f329490i) == null) {
            return null;
        }
        if (!(str.length() > 0)) {
            str = null;
        }
        if (str != null) {
            return Uri.parse(str).getQueryParameter("promoter_token");
        }
        return null;
    }

    public void Me(Context context, Intent intent, int i16, int i17) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        if (context instanceof MMFragmentActivity) {
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            int integer = al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0;
            gk2.e eVar = gk2.e.f247895f;
            gk2.e eVar2 = gk2.e.f247895f;
            MMFragmentActivity mMFragmentActivity = (MMFragmentActivity) context;
            f2 f2Var = new f2();
            eVar2.getClass();
            Integer numValueOf = Integer.valueOf(mMFragmentActivity.hashCode());
            ConcurrentHashMap concurrentHashMap = eVar2.f247897b;
            Integer num = (Integer) concurrentHashMap.get(numValueOf);
            if (num == null) {
                num = num;
            }
            if (num.intValue() > 0) {
                String simpleName = mMFragmentActivity.getClass().getSimpleName();
                int iHashCode = mMFragmentActivity.hashCode();
                eVar2.f247899d.put(Integer.valueOf(iHashCode), f2Var);
                Integer num2 = (Integer) concurrentHashMap.get(Integer.valueOf(iHashCode));
                int iIntValue = (num2 != null ? num2 : 0).intValue();
                Integer numValueOf2 = Integer.valueOf(iIntValue);
                ConcurrentHashMap concurrentHashMap2 = eVar2.f247898c;
                gk2.a aVar = (gk2.a) concurrentHashMap2.get(numValueOf2);
                if (aVar == null) {
                    aVar = new gk2.a();
                    concurrentHashMap2.put(Integer.valueOf(iIntValue), aVar);
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(integer);
                sb6.append('-');
                sb6.append(i17);
                sb6.append('-');
                sb6.append(i16);
                sb6.append('-');
                int i18 = integer;
                sb6.append(System.currentTimeMillis());
                String string = sb6.toString();
                if (aVar.f247888a.length() == 0) {
                    kotlin.jvm.internal.o.g(string, "<set-?>");
                    aVar.f247888a = string;
                    aVar.f247889b = iHashCode;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("sourceid", aVar.f247888a);
                    jSONObject.put("traceid", string);
                    String string2 = jSONObject.toString();
                    kotlin.jvm.internal.o.f(string2, "toString(...)");
                    intent.putExtra("key_jump_id", string2);
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("FinderJumpDataManager", e16.getMessage(), null);
                }
                com.tencent.mm.sdk.platformtools.m2.j("FinderJumpDataManager", "[initJumpData] " + simpleName + " taskId=" + iIntValue + ", finderTaskId=" + eVar2.f247900e + ", activityId=" + aVar.f247889b + ", sourceId=" + aVar.f247888a + ", traceId=" + string + ", fromCommentScene=" + i18 + ", toCommentScene=" + i16 + ", entranceType=" + i17, null);
            }
            if (jzVar == null) {
                return;
            }
            String stringExtra = intent.getStringExtra("key_jump_id");
            jzVar.f126855z = stringExtra != null ? wk5.i0.r(stringExtra, ",", ";", false) : "";
        }
    }

    public void Na(String str, pp2.m4 m4Var) {
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (str != null) {
            try {
                lf0.g gVar = new lf0.g(str);
                String strOptString = gVar.optString("businessType");
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "clearFinderRedDot json: " + str + " businessType:" + strOptString, null);
                Object obj = gVar.get("redDotPath");
                lf0.e eVar = obj instanceof String ? new lf0.e((String) obj) : obj instanceof lf0.e ? (lf0.e) obj : new lf0.e("");
                int length = eVar.length();
                for (int i16 = 0; i16 < length; i16++) {
                    String string = eVar.get(i16).toString();
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "clearFinderRedDot path:" + string, null);
                    ke().Q(string);
                    com.tencent.mm.plugin.finder.extension.reddot.o2 o2Var = com.tencent.mm.plugin.finder.extension.reddot.o2.f99957a;
                    kotlin.jvm.internal.o.d(strOptString);
                    o2Var.e("clearFinderRedDot", string, strOptString);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderCommonFeatureService", e16, "clearFinderRedDot exception", new Object[0]);
                if (m4Var != null) {
                    m4Var.a(0);
                }
            }
            if (m4Var != null) {
                m4Var.a(1);
            } else {
                f0Var = null;
            }
            if (f0Var != null) {
                return;
            }
        }
        if (m4Var != null) {
            m4Var.a(0);
        }
    }

    public final xu4.a0 Nc() {
        return Ke(this.f217468i, new h5(this));
    }

    public boolean Oe() {
        return ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Xd();
    }

    public final void Pa() {
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_REINIT_USER_VERSION_INT_SYNC, 0);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_MY_FINDER_REINIT_USERNAME_STRING_SYNC, "");
    }

    public void Qb(boolean z16, String objectNonceId, long j16, boolean z17) {
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        o30 o30Var = FinderItem.Companion;
        FinderObject finderObject = new FinderObject();
        finderObject.setId(j16);
        FinderItem finderItemA = o30Var.a(finderObject, 0);
        finderItemA.setObjectNonceId(objectNonceId);
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        a20 a20Var = a20.f118939a;
        if (!((Boolean) a20Var.x().p()).booleanValue()) {
            if (z17) {
                if (((Boolean) a20Var.O0().p()).booleanValue()) {
                    jm2.d1 d1Var = jm2.d1.f281081b;
                    jm2.d1.b(jm2.d1.f281081b, finderItemA, z16, false, 1200001, 0, new al2(), null, 80, null);
                    return;
                } else {
                    jm2.g1 g1Var = jm2.m1.f281150g;
                    jm2.m1.c(jm2.m1.f281151h, finderItemA, z16, false, 1200001, 0, null, new al2(), null, 176, null);
                    return;
                }
            }
            if (((Boolean) a20Var.I0().p()).booleanValue()) {
                jm2.d1 d1Var2 = jm2.d1.f281081b;
                jm2.d1.a(jm2.d1.f281081b, finderItemA, z16, 1200001, new al2(), 0, null, null, 112, null);
                return;
            } else {
                jm2.o oVar = jm2.o.f281160e;
                jm2.o.a(jm2.o.f281160e, finderItemA, z16, 1200001, null, new al2(), 0, null, null, x61.b0.CTRL_INDEX, null);
                return;
            }
        }
        al2 al2Var = new al2();
        al2Var.set(5, 1200001);
        if (z17) {
            if (((Boolean) a20Var.O0().p()).booleanValue()) {
                jm2.d1 d1Var3 = jm2.d1.f281081b;
                jm2.d1.b(jm2.d1.f281081b, finderItemA, z16, false, al2Var.getInteger(5), 0, al2Var, null, 80, null);
                return;
            } else {
                jm2.g1 g1Var2 = jm2.m1.f281150g;
                jm2.m1.c(jm2.m1.f281151h, finderItemA, z16, false, al2Var.getInteger(5), 0, null, al2Var, null, 176, null);
                return;
            }
        }
        if (((Boolean) a20Var.I0().p()).booleanValue()) {
            jm2.d1 d1Var4 = jm2.d1.f281081b;
            jm2.d1.a(jm2.d1.f281081b, finderItemA, z16, al2Var.getInteger(5), al2Var, 0, null, null, 112, null);
        } else {
            jm2.o oVar2 = jm2.o.f281160e;
            jm2.o.a(jm2.o.f281160e, finderItemA, z16, al2Var.getInteger(5), null, al2Var, 0, null, null, x61.b0.CTRL_INDEX, null);
        }
    }

    public final zi2.l Qd() {
        return (zi2.l) this.V.getValue();
    }

    public boolean Qe() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f119166p2).getValue()).p()).intValue() == 1;
    }

    public void Ra() {
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_WX_IDENTITY_NORMAL_MSG_LAST_BUF_STRING_SYNC, "");
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_WX_IDENTITY_NORMAL_MSG_LAST_BUF_WRITE_INT_SYNC, 0);
    }

    public String Rb(int i16, int i17, int i18, Intent intent) {
        return Zb(lc(i16, i17, i18), intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ht4.l0 Rd(int i16) {
        n30 n30Var;
        rg0.j1.b().c();
        if (i16 == 1) {
            gd0 gd0Var = this.K;
            gd0 gd0Var2 = gd0Var;
            if (gd0Var == null) {
                gd0Var2 = new gd0(Ke(this.f217471n, new m5(this)));
            }
            this.K = gd0Var2;
            n30Var = gd0Var2;
        } else {
            n30 n30Var2 = this.L;
            n30 n30Var3 = n30Var2;
            if (n30Var2 == null) {
                n30Var3 = new n30(Ke(this.f217470m, new i5(this)));
            }
            this.L = n30Var3;
            n30Var = n30Var3;
        }
        return n30Var;
    }

    public boolean Re() {
        Iterator it = this.f217485u1.entrySet().iterator();
        while (it.hasNext()) {
            if (((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public void Sa(Context context) {
        com.tencent.mm.plugin.finder.uniComments.b bVar;
        TextStatusCommentDrawer textStatusCommentDrawer;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        t44.b bVar2 = (t44.b) zVar.a((AppCompatActivity) context).a(t44.b.class);
        com.tencent.mm.plugin.finder.uniComments.b bVar3 = bVar2.f361445d;
        boolean z16 = false;
        if (bVar3 != null) {
            TextStatusCommentDrawer textStatusCommentDrawer2 = bVar3.f122424a;
            if (textStatusCommentDrawer2 != null && textStatusCommentDrawer2.getVisibility() == 0) {
                z16 = true;
            }
        }
        if (!z16 || (bVar = bVar2.f361445d) == null || (textStatusCommentDrawer = bVar.f122424a) == null) {
            return;
        }
        textStatusCommentDrawer.h();
    }

    public void Sf(LinkedList objectIds, int i16, int i17) {
        kotlin.jvm.internal.o.g(objectIds, "objectIds");
        ((bj2.l) d05.u.f207372a.e(w6.class).a(bj2.l.class)).getClass();
        aj2.l lVar = (aj2.l) ((oh5.n) aj2.l.f3998a).getValue();
        lVar.getClass();
        ((rd5.t0) rd5.t0.f344539d).h(new aj2.k(lVar, objectIds, i16, i17), "FinderSearchRelPreLoader");
    }

    public String Ta(po0 event) {
        kotlin.jvm.internal.o.g(event, "event");
        return (TextUtils.isEmpty(event.getString(2)) || !j42.v.c(event.getLong(4))) ? event.getString(1) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.cjl, event.getString(2), event.getString(1));
    }

    public boolean Te() {
        boolean z16 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("FinderOpenShareListFeedsIgnoreLimitedSwitch", 0) == 0;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "isEnableTeenModeCheckInShareScene:" + z16, null);
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long Tg(long r8, int r10) {
        /*
            r7 = this;
            d05.u r0 = d05.u.f207372a
            java.lang.Class<pp2.f5> r1 = pp2.f5.class
            d05.v r0 = r0.e(r1)
            java.lang.Class<y42.i0> r1 = y42.i0.class
            androidx.lifecycle.c1 r0 = r0.a(r1)
            y42.i0 r0 = (y42.i0) r0
            androidx.lifecycle.j0 r8 = r0.I3(r8, r10)
            java.lang.Object r8 = r8.getValue()
            java.util.Set r8 = (java.util.Set) r8
            r9 = 0
            if (r8 == 0) goto Le2
            java.util.Iterator r8 = r8.iterator()
        L22:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto Le2
            java.lang.Object r0 = r8.next()
            y42.t r0 = (y42.t) r0
            java.util.List r0 = r0.f429708d
            java.util.Iterator r0 = r0.iterator()
        L34:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L22
            java.lang.Object r1 = r0.next()
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r1 = (com.tencent.mm.protocal.protobuf.FinderJumpInfo) r1
            int r2 = r1.getBusiness_type()
            r3 = 39
            r4 = 1
            r5 = 0
            if (r2 == r3) goto L5d
            com.tencent.mm.protocal.protobuf.NativeInfo r2 = r1.getNative_info()
            if (r2 == 0) goto L5a
            int r2 = r2.getNative_type()
            r3 = 14
            if (r2 != r3) goto L5a
            r2 = r4
            goto L5b
        L5a:
            r2 = r5
        L5b:
            if (r2 == 0) goto L34
        L5d:
            java.util.LinkedList r8 = r1.getStyle()
            r0 = 0
            if (r8 == 0) goto L92
            java.util.Iterator r8 = r8.iterator()
        L68:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L84
            java.lang.Object r2 = r8.next()
            r3 = r2
            wq4.w26 r3 = (wq4.w26) r3
            r6 = 2
            int r3 = r3.getInteger(r6)
            r6 = 16
            if (r3 != r6) goto L80
            r3 = r4
            goto L81
        L80:
            r3 = r5
        L81:
            if (r3 == 0) goto L68
            goto L85
        L84:
            r2 = r0
        L85:
            wq4.w26 r2 = (wq4.w26) r2
            if (r2 == 0) goto L92
            r8 = 23
            com.tencent.mm.protobuf.f r8 = r2.getCustom(r8)
            wq4.ny3 r8 = (wq4.ny3) r8
            goto L93
        L92:
            r8 = r0
        L93:
            if (r8 == 0) goto L9b
            r2 = 3
            long r2 = r8.getLong(r2)
            goto L9c
        L9b:
            r2 = r9
        L9c:
            int r8 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r8 != 0) goto Le1
            lf0.g r8 = new lf0.g     // Catch: org.json.JSONException -> Ld7
            com.tencent.mm.protocal.protobuf.NativeInfo r9 = r1.getNative_info()     // Catch: org.json.JSONException -> Ld7
            java.lang.String r10 = ""
            if (r9 == 0) goto Lb0
            java.lang.String r9 = r9.getNecessary_params()     // Catch: org.json.JSONException -> Ld7
            if (r9 != 0) goto Lb1
        Lb0:
            r9 = r10
        Lb1:
            r8.<init>(r9)     // Catch: org.json.JSONException -> Ld7
            java.lang.String r9 = "liveid"
            boolean r1 = r8.has(r9)     // Catch: java.lang.Exception -> Lc5
            if (r1 != r4) goto Lbd
            goto Lbe
        Lbd:
            r4 = r5
        Lbe:
            if (r4 == 0) goto Ld0
            java.lang.String r8 = r8.getString(r9)     // Catch: java.lang.Exception -> Lc5
            goto Ld1
        Lc5:
            r8 = move-exception
            java.lang.String r9 = "safeGetString"
            java.lang.Object[] r8 = new java.lang.Object[]{r8}     // Catch: org.json.JSONException -> Ld7
            com.tencent.mm.sdk.platformtools.m2.m(r9, r10, r8)     // Catch: org.json.JSONException -> Ld7
        Ld0:
            r8 = r0
        Ld1:
            long r8 = ah0.v.Y(r8)     // Catch: org.json.JSONException -> Ld7
            r9 = r8
            goto Le2
        Ld7:
            r8 = move-exception
            java.lang.String r8 = r8.getMessage()
            java.lang.String r9 = "Finder.FeedGlobalJumperUIC"
            com.tencent.mm.sdk.platformtools.m2.e(r9, r8, r0)
        Le1:
            r9 = r2
        Le2:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.w6.Tg(long, int):long");
    }

    public ht4.i0 Vc(c30 dbType) {
        kotlin.jvm.internal.o.g(dbType, "dbType");
        int iOrdinal = dbType.ordinal();
        if (iOrdinal == 1) {
            return Ke(this.f217470m, new i5(this));
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? Nc() : Wd();
        }
        return Ke(this.f217471n, new m5(this));
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x009a, code lost:
    
        if (kotlin.jvm.internal.o.b(r4, r10.getString(3)) == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Vf(wq4.k91 r10, boolean r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.w6.Vf(wq4.k91, boolean, java.lang.String):void");
    }

    public final dl2.m Wc() {
        return (dl2.m) ((oh5.n) this.f217482t).getValue();
    }

    public final xu4.a0 Wd() {
        return Ke(this.f217472o, new k5(this));
    }

    public t40 Xd() {
        return (t40) ((oh5.n) this.f217478r).getValue();
    }

    public boolean Xe() {
        return ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg() && (((nt0.w1.k() & 34359738368L) > 0L ? 1 : ((nt0.w1.k() & 34359738368L) == 0L ? 0 : -1)) == 0) && !(((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode() && ((l44.a0) bv4.n0.c(l44.a0.class)).X7() == 2);
    }

    public Context Xg() {
        return com.tencent.mm.plugin.finder.assist.w1.f97146a.b();
    }

    public final boolean Ye(String str) {
        boolean z16 = false;
        if (str == null) {
            return false;
        }
        ConcurrentHashMap concurrentHashMap = this.f217483t1;
        Boolean boolValueOf = (Boolean) concurrentHashMap.get(str);
        if (boolValueOf == null) {
            if (!wk5.i0.l(str, "@stranger", false) && !com.tencent.mm.storage.d3.L3(str) && !kotlin.jvm.internal.o.b(str, nt0.w1.s()) && nt0.b2.H(str)) {
                z16 = true;
            }
            boolValueOf = Boolean.valueOf(z16);
            concurrentHashMap.put(str, boolValueOf);
        }
        return boolValueOf.booleanValue();
    }

    public void Yf(String filePath, String fromUsername, Activity activity) {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        kotlin.jvm.internal.o.g(fromUsername, "fromUsername");
        kotlin.jvm.internal.o.g(activity, "activity");
        long jCurrentTimeMillis = System.currentTimeMillis();
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        String str = String.format("%s#%s", Arrays.copyOf(new Object[]{Long.valueOf(System.currentTimeMillis()), fromUsername}, 2));
        kotlin.jvm.internal.o.f(str, "format(...)");
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        zk0 zk0Var = new zk0();
        bm0Var.e(fromUsername);
        bm0Var.j(nt0.w1.s());
        bm0Var.g(2);
        bm0Var.c(jCurrentTimeMillis);
        bm0Var.d(str);
        bm0Var.i(str);
        zk0Var.j0(str);
        zk0Var.V = filePath;
        boolean zK = com.tencent.mm.vfs.w6.k(filePath);
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        if (zK) {
            zk0Var.W = filePath;
        } else {
            d4Var.f212568l = R.string.cad;
        }
        zk0Var.k0(2);
        tl0Var.f410838f.add(zk0Var);
        tl0Var.o(bm0Var);
        d4Var.f212557a = tl0Var;
        d4Var.f212565i = activity;
        d4Var.f212559c = 2;
        doFavoriteEvent.e();
    }

    public FinderObject Yg(long j16, String str, int i16, boolean z16, boolean z17, String encryptedObjectId, pp2.e5 e5Var) {
        FinderObject finderObject;
        g32.w3 w3Var;
        kotlin.jvm.internal.o.g(encryptedObjectId, "encryptedObjectId");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "tryGetFinderObject " + j16 + ", enter", null);
        if (z16) {
            cl2.k.f24702a.l(j16);
        }
        FinderItem finderItemH = cl2.k.f24702a.h(j16);
        if (finderItemH == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "tryGetFinderObject " + j16 + ", start", null);
            finderObject = null;
            g32.w3 w3Var2 = new g32.w3(j16, str, i16, 2, "", true, null, null, 0L, null, false, false, encryptedObjectId, null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67096512, null);
            Context contextB = com.tencent.mm.plugin.finder.assist.w1.f97146a.b();
            if (z17) {
                w3Var = w3Var2;
                w3Var.q(contextB, contextB.getResources().getString(R.string.d0b), 1000L);
            } else {
                w3Var = w3Var2;
            }
            w3Var.j().i(new p6(e5Var, j16));
        } else {
            finderObject = null;
        }
        return finderItemH != null ? finderItemH.getFeedObject() : finderObject;
    }

    public String Zb(String str, Intent intent) {
        if (intent != null) {
            intent.putExtra("key_context_id", str);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "fillContextIdToIntent USERINFO_FINDER_CONTEXT_ID_STRING:" + str, null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_CONTEXT_ID_STRING, str);
        fk2.p0.f230541a = str;
        return str == null ? "" : str;
    }

    public u40 Zd() {
        return (u40) ((oh5.n) this.f217476q).getValue();
    }

    public boolean Ze() {
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).da("xlab");
        return true;
    }

    public final w40 ae() {
        return (w40) ((oh5.n) this.f217488x).getValue();
    }

    public void cb(Context context, Intent intent, String str, boolean z16, pp2.m4 m4Var) {
        kotlin.jvm.internal.o.g(context, "context");
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "[createAccount] in teen mode", null);
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = context.getString(R.string.f7n);
            b4Var.c();
            if (m4Var != null) {
                m4Var.a(2);
                return;
            }
            return;
        }
        if (!xg() || !Dg()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "[createAccount] no finder entry", null);
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var2.f198353c = context.getString(R.string.m7o);
            b4Var2.c();
            if (m4Var != null) {
                m4Var.a(2);
                return;
            }
            return;
        }
        if (str != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "json: ".concat(str), null);
            try {
                if (str.length() == 0) {
                    str = "{}";
                }
                com.tencent.mm.plugin.finder.assist.c2.f96572d.a(context, new lf0.g(str), z16, m4Var);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderCommonFeatureService", e16, "createAccount exception", new Object[0]);
            }
        }
    }

    public final boolean cf() {
        if (!xg()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "[isShowFinderEntrance] FinderEntry close!", null);
            return false;
        }
        if ((nt0.w1.k() & 34359738368L) != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "[isShowFinderEntrance] find more setting close!", null);
            return false;
        }
        if (!((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).da()) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "[isShowFinderEntrance] TeenMode close Finder!", null);
        return false;
    }

    public je2 dd(long j16, int i16) {
        return (je2) ((y42.i0) d05.u.f207372a.e(pp2.f5.class).a(y42.i0.class)).f429573t.get(y42.i0.f429557v.a(j16, i16));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object de(android.content.Context r16, com.tencent.mm.protobuf.g r17, boolean r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.w6.de(android.content.Context, com.tencent.mm.protobuf.g, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean df() {
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        return ((Boolean) a20.f118939a.s0().p()).booleanValue();
    }

    public boolean ef() {
        long jK = nt0.w1.k();
        boolean zX = nt0.b2.X();
        boolean z16 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("ExtFunctionSwitchEntry", 0) == 1;
        boolean z17 = (jK & 34359738368L) != 0;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "isWechatFinderDisable isShowWechatUserDialog:" + z16 + ", isWeChatUser:" + zX + ", close:" + z17, null);
        return zX && z16 && z17;
    }

    public oh5.l eh(long j16, String str, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "tryGetFinderObject " + j16 + ", start", null);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        Object obj = new Object();
        kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
        new g32.w3(j16, str, i16, 2, "", true, null, null, 0L, null, false, false, null, null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67100608, null).j().i(new q6(c0Var, obj, j16, h0Var, c0Var2));
        synchronized (obj) {
            if (!c0Var2.f292771d) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "requestFinderObject wait " + j16, null);
                obj.wait(5000L);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "requestFinderObject notify " + j16, null);
            }
        }
        return new oh5.l(Boolean.valueOf(c0Var.f292771d), h0Var.f292782d);
    }

    public void ga(Activity activity, long j16, String str, String coverUrl, String nickName, String headUrl, long j17, Bitmap bitmap, Rect rect, int i16, long j18, String str2) throws JSONException, Resources.NotFoundException {
        Window window;
        String title = str;
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(coverUrl, "coverUrl");
        kotlin.jvm.internal.o.g(nickName, "nickName");
        kotlin.jvm.internal.o.g(headUrl, "headUrl");
        f94 f94Var = new f94();
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            title = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.cw6, nickName);
        }
        kotlin.jvm.internal.o.d(title);
        f94Var.set(3, 0);
        LinkedList list = f94Var.getList(1);
        if (list != null) {
            list.clear();
        }
        LinkedList list2 = f94Var.getList(6);
        if (list2 != null) {
            list2.clear();
        }
        f94Var.set(9, Long.valueOf(j16));
        f94Var.set(10, coverUrl);
        FinderItem finderItemH = cl2.k.f24702a.h(j16);
        if (finderItemH != null) {
            LinkedList list3 = f94Var.getList(6);
            if (list3 != null) {
                list3.add(finderItemH.getFeedObject());
            }
            ed2 client_local_buffer = finderItemH.getFeedObject().getClient_local_buffer();
            f94Var.set(7, Long.valueOf(client_local_buffer != null ? client_local_buffer.getLong(0) : kc.c()));
            finderItemH.getFeedObject().getUrlValidDuration();
        }
        com.tencent.mm.plugin.finder.megavideo.multitask.i iVar = new com.tencent.mm.plugin.finder.megavideo.multitask.i(activity, null, (activity == null || (window = activity.getWindow()) == null) ? null : window.getDecorView());
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        com.tencent.mm.plugin.finder.megavideo.multitask.h hVar = new com.tencent.mm.plugin.finder.megavideo.multitask.h(context, iVar);
        hVar.y(i16, ((fk2.f3) bv4.n0.c(fk2.f3.class)).je());
        long jC = j18 == 0 ? kc.c() : j18;
        MultiTaskInfo multiTaskInfo = hVar.f13397a;
        if (multiTaskInfo != null) {
            multiTaskInfo.field_id = str2 == null || str2.length() == 0 ? ah0.v.t(j16) : str2;
            multiTaskInfo.E0().set(1, title);
            multiTaskInfo.E0().set(5, headUrl);
            multiTaskInfo.field_data = f94Var.toByteArray();
            multiTaskInfo.E0().set(0, nickName);
            multiTaskInfo.E0().set(3, Integer.valueOf((int) j17));
            multiTaskInfo.field_createTime = jC;
        }
        hVar.f13437j = new h2(hVar);
        hVar.A = i2.f217217d;
        if (rect != null && bitmap != null) {
            iVar.s(new Rect(rect), bitmap);
        }
        hVar.V(true, 9, b93.c.f13401e);
        int iGa = ((com.tencent.mm.plugin.multitask.p1) ((com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class))).ga(ah0.v.t(j16), 22);
        fk2.p5 p5Var = fk2.p5.f230556a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("feedid", ah0.v.t(j16));
        jSONObject.put("feed_index", iGa + 1);
        jSONObject.put("import_time", jC);
        fk2.p5.e(p5Var, null, "float_feed_import", 1, jSONObject, false, 16, null);
    }

    public kr2 gc(gl.u4 ctrlInfo, String path) {
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        kotlin.jvm.internal.o.g(path, "path");
        com.tencent.mm.plugin.finder.extension.reddot.ra raVar = ctrlInfo instanceof com.tencent.mm.plugin.finder.extension.reddot.ra ? (com.tencent.mm.plugin.finder.extension.reddot.ra) ctrlInfo : null;
        if (raVar != null) {
            return raVar.P0(path);
        }
        return null;
    }

    public final dl2.h0 ge() {
        rg0.j1.b().c();
        return (dl2.h0) this.D.getValue();
    }

    public void gf(MMActivity activity, int i16, Intent intent, int i17) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if (intent == null) {
            intent = new Intent();
        }
        intent.putExtra("key_scene", 1);
        intent.putExtra("key_remind_finder_half_screen_source", i17);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Dg(activity, intent, i16, true);
    }

    public r64.a hb(FinderMedia finderMedia, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(finderMedia, "finderMedia");
        return zi2.c.f445005a.a(finderMedia, j16, z16);
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:162:0x0331 -> B:163:0x033c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object hc(android.content.Context r21, wq4.z05 r22, long r23, long r25, com.tencent.mm.protobuf.g r27, java.lang.String r28, kotlin.coroutines.Continuation r29) {
        /*
            Method dump skipped, instructions count: 1026
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.w6.hc(android.content.Context, wq4.z05, long, long, com.tencent.mm.protobuf.g, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public LinkedList hg() {
        byte[] bArrJ = com.tencent.mm.sdk.platformtools.r4.H("_finder_at_mmkv" + rg0.j1.b().h()).j("_finder_at_mmkv_recent_at");
        if (bArrJ != null) {
            if (!(bArrJ.length == 0)) {
                x04 x04Var = new x04();
                try {
                    x04Var.parseFrom(bArrJ);
                    return x04Var.getList(0);
                } catch (IOException e16) {
                    int i16 = FinderPostAtUI.A;
                    int i17 = FinderPostAtUI.A;
                    com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderPostAtUI", e16, "_readRecentAt, LocalFinderRecentAtContactCache, _read: %s", e16.getMessage());
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object hh(long r37, java.lang.String r39, int r40, kotlin.coroutines.Continuation r41) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.w6.hh(long, java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final m30 jd() {
        return (m30) this.f217480s.getValue();
    }

    public final com.tencent.mm.plugin.finder.extension.reddot.z4 je() {
        rg0.j1.b().c();
        return (com.tencent.mm.plugin.finder.extension.reddot.z4) this.F.getValue();
    }

    public void jh(String finderUser, long j16) {
        kotlin.jvm.internal.o.g(finderUser, "finderUser");
        sf2.x1.c(sf2.x1.f355650a, new al2(), finderUser, 2, j16, false, 0, null, null, 0L, com.tencent.mm.plugin.appbrand.jsapi.storage.e0.CTRL_INDEX, null);
    }

    public pp2.z8 ke() {
        pp2.z8 k7Var;
        if (this.R == null) {
            synchronized (this) {
                if (this.R == null) {
                    if (((Boolean) ((oh5.n) ((to2.g1) d05.u.f207372a.e(w6.class).a(to2.g1.class)).f366232f).getValue()).booleanValue()) {
                        bv4.n0.c(y20.i.class);
                        FinderCppToNativeOnLoader.getInstance().registerAffFinderProvider(com.tencent.mm.plugin.finder.service.b.class);
                        k7Var = new com.tencent.mm.plugin.finder.extension.reddot.h9(le(this));
                    } else {
                        k7Var = new com.tencent.mm.plugin.finder.extension.reddot.k7(le(this));
                    }
                    this.R = k7Var;
                }
            }
        }
        pp2.z8 z8Var = this.R;
        kotlin.jvm.internal.o.d(z8Var);
        return z8Var;
    }

    public void kh(FinderObject feed, String source) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(source, "source");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "[updateFinderCache] feed=" + ah0.v.t(feed.getId()) + " source=" + source, null);
        cl2.k kVar = cl2.k.f24702a;
        FinderItem finderItemA = FinderItem.Companion.a(feed, 0);
        cl2.j jVar = cl2.j.f24690b;
        kVar.n(finderItemA, cl2.j.f24700l);
    }

    public r64.a lb(FinderObject finderObject) {
        LinkedList<FinderMedia> media;
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        zi2.c cVar = zi2.c.f445005a;
        com.tencent.mm.sdk.platformtools.m2.j("FinderTPMediaInfoHelper", "createTPMediaInfo, id:" + finderObject.getId(), null);
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        FinderMedia finderMedia = (objectDesc == null || (media = objectDesc.getMedia()) == null) ? null : (FinderMedia) ph5.n0.X(media);
        if (finderMedia == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderTPMediaInfoHelper", "invalid media", null);
            return null;
        }
        r64.a aVarA = cVar.a(finderMedia, finderObject.getId(), true);
        StringBuilder sb6 = new StringBuilder("createTPMediaInfo, tpMediaInfo:");
        sb6.append(aVarA);
        sb6.append(", fileFormat:");
        sb6.append(aVarA != null ? aVarA.f342866b : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderTPMediaInfoHelper", sb6.toString(), null);
        return aVarA;
    }

    public String lc(int i16, int i17, int i18) {
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return i16 + '-' + i17 + '-' + i18 + '-' + wk5.i0.r(string, "-", "", false);
    }

    public final com.tencent.mm.plugin.finder.feed.u2 ld() {
        return (com.tencent.mm.plugin.finder.feed.u2) this.Z.getValue();
    }

    public Object lh(Context context, int i16, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = nVar;
        if (context instanceof FragmentActivity) {
            af4.n nVar2 = new af4.n();
            nVar2.f2916a = i16;
            nVar2.f2928m = true;
            nVar2.f2919d = new u6(h0Var);
            ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).d((FragmentActivity) context, nVar2);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "#weCoinChargeDialog context not FragmentActivity", null);
            Continuation continuation2 = (Continuation) h0Var.f292782d;
            if (continuation2 != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation2.resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.FALSE, new Integer(0))));
            }
            h0Var.f292782d = null;
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public void ma(Context context, String json) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(json, "json");
        ConcurrentHashMap concurrentHashMap = s52.a.f351935a;
        com.tencent.mm.sdk.platformtools.m2.j("FinderJsHandler", "json = ".concat(json), null);
        try {
            lf0.g gVar = new lf0.g(json);
            String strOptString = gVar.optString("businessType", "0");
            kotlin.jvm.internal.o.f(strOptString, "optString(...)");
            int i16 = Integer.parseInt(strOptString);
            String strOptString2 = gVar.optString("finderJumpId", "");
            String strOptString3 = gVar.optString("commentScene", "0");
            kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
            int i17 = Integer.parseInt(strOptString3);
            String strOptString4 = gVar.optString("status", "0");
            kotlin.jvm.internal.o.f(strOptString4, "optString(...)");
            Integer.parseInt(strOptString4);
            if (i16 == 1) {
                kotlin.jvm.internal.o.d(strOptString2);
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) s52.a.f351935a.remove(strOptString2);
                if (baseFinderFeed == null) {
                    return;
                }
                androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(pp2.f5.class).a(y42.i0.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                y42.i0.P3((y42.i0) c1VarA, baseFinderFeed.getFeedObject().getFeedObject(), i17, null, 1, null, 20, null);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("FinderJsHandler", th6, "callFinderJsHandler exception", new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mc(long r43, java.lang.String r45, int r46, long r47, pp2.k4 r49, pp2.ma r50, kotlin.coroutines.Continuation r51) {
        /*
            Method dump skipped, instructions count: 668
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.w6.mc(long, java.lang.String, int, long, pp2.k4, pp2.ma, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public Object mf(Context context, byte[] bArr, String str, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = nVar;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ge4.l lVar = new ge4.l(1, (FragmentActivity) context, new p5(h0Var), new q5(h0Var), new r5(h0Var));
        kotlin.jvm.internal.o.g(str, "<set-?>");
        lVar.f237859g = bArr;
        ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).getClass();
        new cf4.u(lVar).f();
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ob(android.content.Context r9, wq4.vt2 r10, android.content.Intent r11, int r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.w6.ob(android.content.Context, wq4.vt2, android.content.Intent, int):void");
    }

    public FinderObject og(long j16, String str, int i16, String encryptedObjectId) {
        String str2;
        Object obj;
        kotlin.jvm.internal.c0 c0Var;
        kotlin.jvm.internal.h0 h0Var;
        FinderObject finderObject;
        kotlin.jvm.internal.o.g(encryptedObjectId, "encryptedObjectId");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "requestFinderObject " + j16 + ", " + str + " enter", null);
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        FinderItem finderItemH = cl2.k.f24702a.h(j16);
        h0Var2.f292782d = finderItemH;
        Object obj2 = new Object();
        kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
        if (finderItemH == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "requestFinderObject " + j16 + ", start", null);
            obj = obj2;
            c0Var = c0Var2;
            str2 = "requestFinderObject wait ";
            new g32.w3(j16, str, i16, 2, "", true, null, null, 0L, null, false, false, encryptedObjectId, null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67096512, null).j().i(new j6(obj, j16, h0Var2, c0Var));
            h0Var = h0Var2;
        } else {
            str2 = "requestFinderObject wait ";
            obj = obj2;
            c0Var = c0Var2;
            h0Var = h0Var2;
        }
        if (h0Var.f292782d == null) {
            Object obj3 = obj;
            synchronized (obj3) {
                if (c0Var.f292771d) {
                    finderObject = null;
                } else {
                    finderObject = null;
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", str2 + j16, null);
                    obj3.wait(2000L);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "requestFinderObject notify " + j16, null);
                }
            }
        } else {
            finderObject = null;
        }
        FinderItem finderItem = (FinderItem) h0Var.f292782d;
        return finderItem != null ? finderItem.getFeedObject() : finderObject;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) throws Throwable {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1279L, 40L, 1L);
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_DB_VERSION_STRING_SYNC;
        Object objM = r2VarD.m(y2Var, this.f217467h);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "[onAccountInitialized] Log appendIsSync=" + XLogSetup.appendIsSync + " false " + this.f217466g + ' ' + objM, null);
        if (!kotlin.jvm.internal.o.b(rg0.j1.u().d().m(y2Var, this.f217466g), this.f217466g)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "resetConfig oldVer:" + objM + " CURRENT_DB_VERSION:" + this.f217466g, null);
            try {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderContactPage", "clearAll", null);
                String strGa = ((ap.i) bv4.n0.c(ap.i.class)).ga(1);
                if (com.tencent.mm.vfs.w6.k(strGa)) {
                    com.tencent.mm.vfs.w6.g(strGa, true);
                }
                cl2.e0.f24667a.c(true);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FansContactPage", "clearAll", null);
                String strGa2 = ((ap.i) bv4.n0.c(ap.i.class)).ga(3);
                if (com.tencent.mm.vfs.w6.k(strGa2)) {
                    com.tencent.mm.vfs.w6.g(strGa2, true);
                }
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_SYNC_KEYBUF2_STRING_SYNC, "");
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_WX_IDENTITY_NORMAL_MSG_LAST_BUF_STRING_SYNC, "");
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_FINDER_IDENTITY_NORMAL_MSG_LAST_BUF_STRING_SYNC, "");
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_FINDER_IDENTITY_SYSTEM_MSG_LAST_BUF_STRING_SYNC, "");
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_WX_IDENTITY_NORMAL_MSG_LAST_BUF_WRITE_INT_SYNC, 0);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_FINDER_IDENTITY_NORMAL_MSG_LAST_BUF_WRITE_INT_SYNC, 0);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_FINDER_IDENTITY_SYSTEM_MSG_LAST_BUF_WRITE_INT_SYNC, 0);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_FINDERITEM_MAXID_LONG_SYNC, 1L);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_MY_FINDER_USERNAME_STRING_SYNC, "");
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_MY_FINDER_LOCAL_COVER_IMG_STRING_SYNC, "");
                k12.b bVar = k12.b.f285577e;
                Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                bVar.s0(np2.c.e(context2), q12.j.f332241w);
                q12.f fVar = new q12.f();
                fVar.e().set(17, 0);
                fVar.d().set(1, null);
                bVar.B0(fVar, q12.j.f332232n);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_USER_VERSION_INT_SYNC, 0);
                Pa();
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_TIMELINE_ALL_LASTBUF_STRING_SYNC, "");
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_TIMELINE_HEADER_WORDING_STRING_SYNC, "");
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_TIMELINE_FOOTER_WORDING_STRING_SYNC, "");
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_HOT_LIST_SEARCH_REQUEST_ID_STRING, "");
                Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                String strE = np2.c.e(context3);
                if (strE == null) {
                    strE = "";
                }
                q12.c cVar = new q12.c(strE);
                cVar.field_systemMsgCount = 0;
                bVar.P2(cVar, q12.j.A);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_MSG_SYSTEM_INT_SYNC, 0);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_COMMENT_INT_SYNC, 0);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_LIKE_INT_SYNC, 0);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_OBJECT_LIEK_LIKE_INT_SYNC, 0);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_OBJECT_RECOMMEND_LIKE_INT_SYNC, 0);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_FOLLOW_ACCEPT_INT_SYNC, 0);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_FRIEND_RECOMMEND_INT_SYNC, 0);
                com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
                com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_FINDER_FIRST_CREATE_USER_BOOLEAN;
                Boolean bool = Boolean.FALSE;
                r2VarD2.x(y2Var2, bool);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_NOT_INTERESTED_CONFIG_STRING, "");
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_FOLLOW_COUNT_INT_SYNC, 0);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_FIND_MORE_UI_RED_DOT_BOOLEAN_SYNC, bool);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderCommonFeatureService", e16, "resetConfig error", new Object[0]);
            }
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_DB_VERSION_STRING_SYNC, this.f217466g);
        com.tencent.mm.storage.r2 r2VarD3 = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var3 = com.tencent.mm.storage.y2.USERINFO_FINDER_USER_AUTO_INCREMENT_ID_INT_SYNC;
        int iR = r2VarD3.r(y2Var3, -1);
        if (iR == -1) {
            int iR2 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_USER_VERSION_INT_SYNC, 0);
            rg0.j1.u().d().x(y2Var3, Integer.valueOf(iR2));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "[onAccountInitialized] user auto increment id=" + iR + " userVersion=" + iR2, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "[onAccountInitialized] user auto increment id=" + iR, null);
        }
        r20 r20Var = g20.f119695e;
        if (r20Var != null) {
            r20Var.b();
        }
        int iR3 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_NEW_CGI_INT_SYNC, 0);
        if (iR3 == 1) {
            g32.j4.f235526a = "/cgi-bin/mmfinder-bin";
        } else if (iR3 != 2) {
            g32.j4.f235526a = "/cgi-bin/micromsg-bin";
        } else {
            g32.j4.f235526a = "/cgi-bin/micromsg-bin";
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCgiConstants", "config " + iR3 + ' ' + g32.j4.f235526a, null);
        bv4.n0.c(y20.i.class);
        FinderCppToNativeOnLoader.getInstance().registerAffFinderProvider(com.tencent.mm.plugin.finder.service.b.class);
        FinderDataService finderDataService = FinderDataService.getInstance();
        com.tencent.mm.plugin.finder.assist.j9 j9Var = com.tencent.mm.plugin.finder.assist.j9.f96800a;
        StringBuilder sb6 = new StringBuilder();
        String str = com.tencent.mm.plugin.finder.assist.j9.f96801b;
        sb6.append(str);
        sb6.append("aff");
        finderDataService.configService("", sb6.toString(), str + "aff");
        sb();
        HashMap map = tk2.h.f365182a;
        if (vs4.c.a()) {
            tk2.h.f365183b.alive();
            new tk2.g();
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_MY_FINDER_LOCAL_COVER_IMG_STRING_SYNC, "");
        r53.m3 m3Var = (r53.m3) bv4.n0.c(r53.m3.class);
        w5 w5Var = new w5();
        ConcurrentHashMap concurrentHashMap = ((com.tencent.mm.plugin.messenger.foundation.x1) m3Var).f139960d;
        if (!concurrentHashMap.containsKey(19)) {
            concurrentHashMap.put(19, w5Var);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderActionStorage", "cleanCanRemoveFeed ret" + qc().f119951d.i("FinderAction", "DELETE FROM FinderAction WHERE actionType = 1") + " DELETE FROM FinderAction WHERE actionType = 1", null);
        if (xg()) {
            ((rd5.t0) rd5.t0.f344539d).g(x5.f217508d);
        }
        b32.g gVar = b32.h.f11556a;
        gVar.n(gVar.e());
        jm2.g1 g1Var = jm2.m1.f281150g;
        com.tencent.mm.app.x.INSTANCE.a(this.f217479r1);
        com.tencent.mm.app.c5.b().a(this.f217481s1);
        sf2.c3.f355292h.sendEmptyMessage(3);
        cl2.r0 r0Var = cl2.r0.f24728a;
        ik2 ik2Var = new ik2();
        byte[] bArrO = com.tencent.mm.vfs.w6.O(r0Var.a(), 0, -1);
        if (bArrO == null) {
            ik2Var = null;
        } else {
            try {
                ik2Var.parseFrom(bArrO);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
            }
        }
        StringBuilder sb7 = new StringBuilder("[setup] isExist=");
        sb7.append(com.tencent.mm.vfs.w6.k(r0Var.a()));
        sb7.append(" touchFile=");
        sb7.append(r0Var.a());
        sb7.append(" info: ");
        sb7.append(ik2Var != null ? Integer.valueOf(ik2Var.getInteger(1)) : null);
        sb7.append(' ');
        sb7.append(ik2Var != null ? Long.valueOf(ik2Var.getLong(0)) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PageRecovery", sb7.toString(), null);
        if (ik2Var != null) {
            ik2 ik2Var2 = ik2Var.getInteger(1) >= 2 ? ik2Var : null;
            if (ik2Var2 != null) {
                cl2.e0.f24667a.c(true);
                com.tencent.mm.vfs.w6.h(cl2.r0.f24728a.a());
                ik2Var2.set(1, 0);
                ik2Var2.set(0, 0L);
            }
        }
        com.tencent.mm.app.a4.a(new cl2.o0(new cl2.p0(ik2Var)));
        com.tencent.mm.plugin.finder.assist.v2 v2Var = com.tencent.mm.plugin.finder.assist.v2.f97121a;
        ah0.v.J(null, com.tencent.mm.plugin.finder.assist.t2.f97071d);
        ah0.v.J(null, new y5(this));
        d05.u uVar = d05.u.f207372a;
        FinderStreamTabPreloadCore finderStreamTabPreloadCore = (FinderStreamTabPreloadCore) uVar.e(w6.class).a(FinderStreamTabPreloadCore.class);
        finderStreamTabPreloadCore.f115632g.alive();
        ah0.v.w(com.tencent.mm.plugin.finder.extension.reddot.k9.f99852d, finderStreamTabPreloadCore);
        ProcessUIStartedStateOwner.INSTANCE.addLifecycleCallback(new cj2.k(finderStreamTabPreloadCore));
        cj2.l lVar = new cj2.l(finderStreamTabPreloadCore);
        ah0.v.w(com.tencent.mm.plugin.finder.extension.reddot.k9.f99884t, lVar);
        ah0.v.w(com.tencent.mm.plugin.finder.extension.reddot.k9.f99886u, lVar);
        ah0.v.w(com.tencent.mm.plugin.finder.extension.reddot.k9.f99890w, lVar);
        l52.o0 o0Var = l52.p1.L;
        zh1.x xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da();
        if (xVarDa != null) {
            xVarDa.a0(32, l52.p1.P);
        }
        y34.l lVar2 = (y34.l) bv4.n0.c(y34.l.class);
        com.tencent.mm.plugin.finder.megavideo.multitask.b bVar2 = com.tencent.mm.plugin.finder.megavideo.multitask.h.C;
        x34.r0 r0Var2 = (x34.r0) lVar2;
        r0Var2.getClass();
        SparseArray sparseArray = r0Var2.f419893d;
        HashSet hashSet = (HashSet) sparseArray.get(22);
        if (hashSet == null) {
            hashSet = new HashSet();
        }
        hashSet.add(bVar2);
        sparseArray.put(22, hashSet);
        y34.l lVar3 = (y34.l) bv4.n0.c(y34.l.class);
        com.tencent.mm.plugin.finder.megavideo.multitask.l lVar4 = com.tencent.mm.plugin.finder.megavideo.multitask.n.B;
        x34.r0 r0Var3 = (x34.r0) lVar3;
        r0Var3.getClass();
        SparseArray sparseArray2 = r0Var3.f419893d;
        HashSet hashSet2 = (HashSet) sparseArray2.get(25);
        if (hashSet2 == null) {
            hashSet2 = new HashSet();
        }
        hashSet2.add(lVar4);
        sparseArray2.put(25, hashSet2);
        FinderTeenModeLimitVM finderTeenModeLimitVM = (FinderTeenModeLimitVM) uVar.e(w6.class).a(FinderTeenModeLimitVM.class);
        finderTeenModeLimitVM.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderTeenModeLimitVM", "FinderTeenModeLimitVM init", null);
        Context applicationContext = com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationContext();
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(finderTeenModeLimitVM.f128541q);
        }
        finderTeenModeLimitVM.f128542r.alive();
        ((l44.a0) bv4.n0.c(l44.a0.class)).Vb(4, new yl2.c());
        ((l44.a0) bv4.n0.c(l44.a0.class)).Vb(6, new yl2.d());
        ((l44.a0) bv4.n0.c(l44.a0.class)).Vb(5, new yl2.d());
        ((l44.a0) bv4.n0.c(l44.a0.class)).Vb(11, new yl2.e());
        ((l44.a0) bv4.n0.c(l44.a0.class)).Vb(10, new yl2.e());
        ((l44.a0) bv4.n0.c(l44.a0.class)).V2(4, new xo2.a());
        ((l44.a0) bv4.n0.c(l44.a0.class)).V2(6, new xo2.a());
        ((l44.a0) bv4.n0.c(l44.a0.class)).V2(5, new xo2.a());
        ((l44.a0) bv4.n0.c(l44.a0.class)).V2(11, new xo2.a());
        ((l44.a0) bv4.n0.c(l44.a0.class)).V2(10, new xo2.a());
        ja0.g0 g0Var = (ja0.g0) bv4.n0.c(ja0.g0.class);
        qj2.e eVar = new qj2.e();
        ((StatusThirdShareFeatureService) g0Var).getClass();
        HashMap map2 = h64.z0.f259496b;
        map2.put("5", eVar);
        ja0.g0 g0Var2 = (ja0.g0) bv4.n0.c(ja0.g0.class);
        qj2.g gVar2 = new qj2.g();
        ((StatusThirdShareFeatureService) g0Var2).getClass();
        map2.put("14", gVar2);
        Kg();
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_posting_folder_vfsstrategy_size, 512);
        int iSa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_posting_folder_vfsstrategy_time, 2);
        com.tencent.mm.sdk.platformtools.r4.G().putInt("FINDER_FOLDER_MAX_SIZE_MB", iSa);
        com.tencent.mm.sdk.platformtools.r4.G().putInt("FINDER_FOLDER_LRU_EXPIRE_DAY", iSa2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "refreshXLabConfigToMMKV size:" + iSa + ", time:" + iSa2, null);
        if (((Number) ((o32.g) ((oh5.n) x52.c2.f420125v).getValue()).p()).intValue() == 1) {
            aq2.b.f8723b = true;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveTracker", "enableDebug " + aq2.b.f8723b, null);
        }
        ((d80.r2) ((e80.e1) bv4.n0.c(e80.e1.class))).f208906e.add(h12.f2.class);
        gk2.e.f247895f.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderJumpDataManager", "register ", null);
        ik2.d.f270569b.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderProcessOutReporter", "register", null);
        ah0.v.V(z5.f217545d);
        ((CopyOnWriteArrayList) oq4.l.f321458b).add(a6.f217059a);
        long j16 = 1024;
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("remaining_storage", ph5.c1.j(new oh5.l("view_id", "finder_version_psm_base_report"), new oh5.l("remaining_storage", Long.valueOf((eo.m.b().getFreeSpace() / j16) / j16))), 32016);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l lVar5 = new oh5.l("view_id", "finder_version_psm_base_report");
        xm2.i4 i4Var = xm2.i4.f424949a;
        ((kq1.a) vVar).lc("recharge_event", ph5.c1.j(lVar5, new oh5.l("is_recharge", Integer.valueOf(i4Var.e()))), 32016);
        ((gb0.z0) ((hb0.m0) bv4.n0.c(hb0.m0.class))).getClass();
        xm2.i4.f424960l = mu0.r.ga(4);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNetworkStatusStatistic", "setup isSupportHevc:" + xm2.i4.f424960l, null);
        ah0.v.J(null, xm2.f4.f424906d);
        com.tencent.mm.app.x.INSTANCE.a(xm2.i4.f424959k);
        i4Var.m();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(xm2.i4.f424962n, intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("android.intent.action.SCREEN_OFF");
        intentFilter2.addAction("android.intent.action.SCREEN_ON");
        com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(xm2.i4.f424963o, intentFilter2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "do something important after start", null);
        a20 a20Var = a20.f118939a;
        ((o32.g) ((oh5.n) a20.f119100kb).getValue()).p();
        ((o32.g) ((oh5.n) a20.f119115lb).getValue()).p();
    }

    @Override // gu4.k0, bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "onAccountRelease", null);
        super.onAccountReleased(context);
        rg0.j1.d().s(3520, sf2.c3.f355288d);
        rg0.j1.d().s(665, this);
        pp2.z8 z8Var = this.R;
        if (z8Var != null) {
            z8Var.k0();
        }
        com.tencent.mm.app.x xVar = com.tencent.mm.app.x.INSTANCE;
        xVar.p(this.f217479r1);
        com.tencent.mm.app.c5.b().d(this.f217481s1);
        ((nl1.d) ((ol1.u) bv4.n0.c(ol1.u.class))).aa(1);
        ((nl1.d) ((ol1.u) bv4.n0.c(ol1.u.class))).aa(5);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).getClass();
        com.tencent.mm.pluginsdk.ui.p1 p1VarC = com.tencent.mm.pluginsdk.ui.u.c();
        if (p1VarC instanceof com.tencent.mm.pluginsdk.ui.w) {
            com.tencent.mm.pluginsdk.ui.w wVar = (com.tencent.mm.pluginsdk.ui.w) p1VarC;
            synchronized (wVar.f181571e) {
                wVar.f181571e.remove("@findermsg");
            }
            synchronized (wVar.f181571e) {
                wVar.f181571e.remove("@finder");
            }
        }
        ((StatusThirdShareFeatureService) ((ja0.g0) bv4.n0.c(ja0.g0.class))).getClass();
        h64.z0 z0Var = h64.z0.f259495a;
        s44.r0 r0VarA = z0Var.a("5");
        if (r0VarA != null) {
            r0VarA.release();
        }
        HashMap map = h64.z0.f259496b;
        map.remove("5");
        ((StatusThirdShareFeatureService) ((ja0.g0) bv4.n0.c(ja0.g0.class))).getClass();
        s44.r0 r0VarA2 = z0Var.a("14");
        if (r0VarA2 != null) {
            r0VarA2.release();
        }
        map.remove("14");
        FinderTeenModeLimitVM finderTeenModeLimitVM = (FinderTeenModeLimitVM) d05.u.f207372a.e(w6.class).a(FinderTeenModeLimitVM.class);
        finderTeenModeLimitVM.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderTeenModeLimitVM", "FinderTeenModeLimitVM release", null);
        Context applicationContext = com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationContext();
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(finderTeenModeLimitVM.f128541q);
        }
        finderTeenModeLimitVM.f128542r.dead();
        xm2.i4 i4Var = xm2.i4.f424949a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNetworkStatusStatistic", "release", null);
        ah0.v.J(null, xm2.e4.f424881d);
        i4Var.n();
        xVar.p(xm2.i4.f424959k);
        xu4.a0[] a0VarArr = this.f217468i;
        if (a0VarArr[0] != null) {
            synchronized (a0VarArr) {
                xu4.a0 a0Var = a0VarArr[0];
                if (a0Var != null) {
                    a0Var.o();
                    a0VarArr[0] = null;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderCommonFeatureService", "releaseDB: inside lock: dbHolder does not contain a db, return directly.", null);
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderCommonFeatureService", "releaseDB: inside lock: dbHolder does not contain a db, return directly.", null);
        }
        com.tencent.mm.plugin.finder.feed.model.r9 r9Var = (com.tencent.mm.plugin.finder.feed.model.r9) com.tencent.mm.plugin.finder.feed.model.s.f102443a.f102009a;
        synchronized (r9Var) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LRUCacheHelper", "clearExpiredCache", null);
            r9Var.f102442a.c(-1);
        }
        com.tencent.mm.plugin.finder.feed.model.r9 r9Var2 = (com.tencent.mm.plugin.finder.feed.model.r9) com.tencent.mm.plugin.finder.feed.model.s.f102444b.f102009a;
        synchronized (r9Var2) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LRUCacheHelper", "clearExpiredCache", null);
            r9Var2.f102442a.c(-1);
        }
        this.f256203f.f207366f.a();
        dead();
        l52.o0 o0Var = l52.p1.L;
        zh1.x xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da();
        if (xVarDa != null) {
            xVarDa.n0(32, l52.p1.P);
        }
        y34.l lVar = (y34.l) bv4.n0.c(y34.l.class);
        com.tencent.mm.plugin.finder.megavideo.multitask.b bVar = com.tencent.mm.plugin.finder.megavideo.multitask.h.C;
        x34.r0 r0Var = (x34.r0) lVar;
        r0Var.getClass();
        HashSet hashSet = (HashSet) r0Var.f419893d.get(22);
        if (hashSet != null) {
            hashSet.remove(bVar);
        }
        y34.l lVar2 = (y34.l) bv4.n0.c(y34.l.class);
        com.tencent.mm.plugin.finder.megavideo.multitask.l lVar3 = com.tencent.mm.plugin.finder.megavideo.multitask.n.B;
        x34.r0 r0Var2 = (x34.r0) lVar2;
        r0Var2.getClass();
        HashSet hashSet2 = (HashSet) r0Var2.f419893d.get(25);
        if (hashSet2 != null) {
            hashSet2.remove(lVar3);
        }
        ((com.tencent.mm.plugin.finder.service.l3) ((pp2.b8) bv4.n0.c(pp2.b8.class))).ma(true);
        xd().getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderNetworkFlowReport", "onDetach", null);
        xm2.y8 y8Var = this.X;
        if (y8Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderVideoPlayMonitor", "onDetach", null);
            s64.r rVarGa = ((na0.z) ((oa0.s) bv4.n0.c(oa0.s.class))).ga();
            xm2.x8 callback = y8Var.f425307c;
            rVarGa.getClass();
            kotlin.jvm.internal.o.g(callback, "callback");
            rVarGa.f352327e.remove(callback);
            y8Var.f425305a.clear();
            y8Var.f425306b.clear();
        }
        com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(xm2.i4.f424962n);
        com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(xm2.i4.f424963o);
        com.tencent.mm.plugin.finder.feed.u2 u2VarLd = ld();
        ((ConcurrentHashMap) ((oh5.n) u2VarLd.f103281a).getValue()).clear();
        u2VarLd.f103282b = null;
        kotlinx.coroutines.y0.d(this.T, this + " onCleared.", null, 2, null);
        kotlinx.coroutines.y0.d(this.U, this + " onCleared.", null, 2, null);
    }

    @Override // gu4.k0, bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        aa();
        pl2.j jVar = pl2.j.f328145d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLifecycleCallback", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Application");
        ((Application) context2).registerActivityLifecycleCallbacks(jVar);
        pl2.i iVar = new pl2.i();
        CopyOnWriteArrayList copyOnWriteArrayList = pl2.j.f328150i;
        copyOnWriteArrayList.add(iVar);
        copyOnWriteArrayList.add(new b6());
        to.c.f366055a = context;
        to.c.f366056b = false;
        tb5.f fVar = tb5.f.f363403a;
        Context applicationContext = com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationContext();
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(tb5.f.f363408f);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var != null && n1Var.getType() == 3512 && i16 == 0 && i17 == 0) {
            com.tencent.mm.network.v0 reqResp = n1Var.getReqResp();
            kotlin.jvm.internal.o.e(reqResp, "null cannot be cast to non-null type com.tencent.mm.modelbase.CommReqResp");
            com.tencent.mm.protobuf.f fVar = ((com.tencent.mm.modelbase.o) reqResp).f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetUserResponse");
            LinkedList list = ((j51) fVar).getList(1);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    b32.g.m(b32.h.f11556a, (FinderContact) it.next(), false, 2, null);
                }
            }
        }
    }

    public rc0 pe() {
        return (rc0) this.I.getValue();
    }

    public final com.tencent.mm.plugin.finder.storage.l qc() {
        return (com.tencent.mm.plugin.finder.storage.l) ((oh5.n) this.f217484u).getValue();
    }

    public void qh(LinkedList atContacts) {
        k04 k04Var;
        kotlin.jvm.internal.o.g(atContacts, "atContacts");
        if (atContacts.isEmpty()) {
            return;
        }
        LinkedList linkedListHg = hg();
        if (linkedListHg == null) {
            linkedListHg = new LinkedList();
        }
        HashMap map = new HashMap(linkedListHg.size());
        Iterator it = linkedListHg.iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            k04 k04Var2 = (k04) it.next();
            String string = k04Var2.getString(0);
            if (string != null) {
                str = string;
            }
            map.put(str, k04Var2);
        }
        Iterator it5 = atContacts.iterator();
        while (it5.hasNext()) {
            k04 k04Var3 = (k04) it5.next();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(k04Var3.getString(0)) && ((k04Var = (k04) map.get(k04Var3.getString(0))) == null || k04Var.getLong(4) == 0 || k04Var.getLong(4) < k04Var3.getLong(4))) {
                String string2 = k04Var3.getString(0);
                if (string2 == null) {
                    string2 = "";
                }
                map.put(string2, k04Var3);
            }
        }
        linkedListHg.clear();
        for (Map.Entry entry : map.entrySet()) {
            linkedListHg.add((k04) entry.getValue());
        }
        Collections.sort(linkedListHg, v6.f217450d);
        if (linkedListHg.size() > 5) {
            for (int size = linkedListHg.size() - 1; 4 < size; size--) {
                linkedListHg.remove(size);
            }
        }
        x04 x04Var = new x04();
        x04Var.set(0, linkedListHg);
        try {
            byte[] byteArray = x04Var.toByteArray();
            if (byteArray == null) {
                return;
            }
            com.tencent.mm.sdk.platformtools.r4.H("_finder_at_mmkv" + rg0.j1.b().h()).D("_finder_at_mmkv_recent_at", byteArray);
        } catch (IOException e16) {
            int i16 = FinderPostAtUI.A;
            int i17 = FinderPostAtUI.A;
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderPostAtUI", e16, "_writeRecentAt, LocalFinderRecentAtContactCache, _write: %s", e16.getMessage());
        }
    }

    public FinderContact rd(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        b32.s1 s1VarX0 = yc().x0(username);
        if (s1VarX0 != null) {
            return b32.d.i(s1VarX0);
        }
        return null;
    }

    public void rf(String mpPassInfo, int i16, boolean z16) {
        FinderObject finderObjectOg;
        kotlin.jvm.internal.o.g(mpPassInfo, "mpPassInfo");
        try {
            we2 we2Var = new we2();
            we2Var.parseFrom(Base64.decode(mpPassInfo, 0));
            bv4.m mVarC = bv4.n0.c(ap.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            FinderItem finderItemAa = ap.i.aa((ap.i) mVarC, we2Var.getString(0), 0, 2, null);
            if (finderItemAa == null || (finderObjectOg = finderItemAa.getFeedObject()) == null) {
                String string = we2Var.getString(1);
                String string2 = we2Var.getString(0);
                if (string2 == null) {
                    string2 = "";
                }
                finderObjectOg = og(0L, string, i16, string2);
            }
            if (finderObjectOg != null) {
                if (((Boolean) a20.f118939a.O0().p()).booleanValue()) {
                    jm2.d1 d1Var = jm2.d1.f281081b;
                    jm2.d1 d1Var2 = jm2.d1.f281081b;
                    FinderItem finderItemA = FinderItem.Companion.a(finderObjectOg, 0);
                    al2 al2Var = new al2();
                    al2Var.set(5, Integer.valueOf(i16));
                    jm2.d1.b(d1Var2, finderItemA, z16, false, 2, 0, al2Var, null, 80, null);
                    return;
                }
                jm2.g1 g1Var = jm2.m1.f281150g;
                jm2.m1 m1Var = jm2.m1.f281151h;
                FinderItem finderItemA2 = FinderItem.Companion.a(finderObjectOg, 0);
                al2 al2Var2 = new al2();
                al2Var2.set(5, Integer.valueOf(i16));
                jm2.m1.c(m1Var, finderItemA2, z16, false, 2, 0, null, al2Var2, null, 176, null);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderCommonFeatureService", "likeFeed e:" + th6, null);
        }
    }

    public void rg(Activity activity, String jsonStr, pp2.m4 didOpenCallback, pp2.m4 failCallback, boolean z16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(jsonStr, "jsonStr");
        kotlin.jvm.internal.o.g(didOpenCallback, "didOpenCallback");
        kotlin.jvm.internal.o.g(failCallback, "failCallback");
        try {
            ah.f100397a.a((MMActivity) activity, jsonStr, didOpenCallback, failCallback, z16);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderCommonFeatureService", e16, "reserveChannelsLive exception", new Object[0]);
            failCallback.a(-1);
        }
    }

    public boolean sa() {
        boolean z16;
        boolean z17 = false;
        if (((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Xd() || ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Ce()) {
            ah0.v.V(k2.f217242d);
            z16 = false;
        } else {
            z16 = true;
        }
        if (z16 && !gp.b.q(com.tencent.mm.sdk.platformtools.a3.f181960a, true)) {
            z17 = true;
        }
        ah0.v.V(l2.f217256d);
        return z17;
    }

    public final void sb() {
        boolean z16;
        alive();
        if (this.f217469l1) {
            return;
        }
        boolean zXg = xg();
        a20 a20Var = a20.f118939a;
        boolean z17 = ((Number) ((o32.g) ((oh5.n) a20.H2).getValue()).p()).intValue() == 1;
        StringBuilder sb6 = new StringBuilder("[doSomethingImportantOnStart] ");
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        sb6.append(np2.c.e(context));
        sb6.append(" isDoSomethingCompleted=");
        sb6.append(this.f217469l1);
        sb6.append(", isShowFinderEntry=");
        sb6.append(zXg);
        sb6.append(" FIX_REINIT_SELECTOR_ENABLE_VALUE=");
        sb6.append(z17);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", sb6.toString(), null);
        if (zXg) {
            this.f217469l1 = true;
            j12.i iVar = (j12.i) ((oh5.n) this.Q).getValue();
            iVar.getClass();
            k12.b bVar = k12.b.f285577e;
            bVar.p3().f332220g.add(iVar);
            bVar.p3().f332221h.add(iVar);
            bVar.p3().f332222i.add(new j12.d());
            bVar.p3().f332222i.add(new j12.b());
            com.tencent.mm.app.x.INSTANCE.a(iVar);
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_USER_HARD_REINIT_INT_SYNC;
            int iR = r2VarD.r(y2Var, -1);
            com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_FINDER_USER_VERSION_INT_SYNC;
            int iR2 = r2VarD2.r(y2Var2, 0);
            com.tencent.mm.storage.r2 r2VarD3 = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var3 = com.tencent.mm.storage.y2.USERINFO_FINDER_REINIT_USER_VERSION_INT_SYNC;
            int iR3 = r2VarD3.r(y2Var3, 0);
            Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_MY_FINDER_REINIT_USERNAME_STRING_SYNC, "");
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
            String str = (String) objM;
            if (iR == -1 && iR2 != iR3 && iR3 != 0) {
                rg0.j1.u().d().x(y2Var, 1);
                iR = 1;
            }
            StringBuilder sb7 = new StringBuilder("[isNeedDoReInit] userVersion=");
            sb7.append(iR2);
            sb7.append(", reInitUserVersion=");
            sb7.append(iR3);
            sb7.append(", reInitUsername=");
            sb7.append(str);
            sb7.append(" isNeedDoReInit=");
            sb7.append(iR == 1);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", sb7.toString(), null);
            boolean z18 = iR == 1;
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(np2.c.e(context2))) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1279L, 34L, 1L);
            }
            if (z18) {
                int iR4 = rg0.j1.u().d().r(y2Var3, 0);
                try {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1279L, 21L, 1L);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderContactPage", "clearAll", null);
                    String strGa = ((ap.i) bv4.n0.c(ap.i.class)).ga(1);
                    if (com.tencent.mm.vfs.w6.k(strGa)) {
                        com.tencent.mm.vfs.w6.g(strGa, true);
                    }
                    cl2.e0.f24667a.c(true);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FansContactPage", "clearAll", null);
                    String strGa2 = ((ap.i) bv4.n0.c(ap.i.class)).ga(3);
                    if (com.tencent.mm.vfs.w6.k(strGa2)) {
                        com.tencent.mm.vfs.w6.g(strGa2, true);
                    }
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_SYNC_KEYBUF2_STRING_SYNC, "");
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_WX_IDENTITY_NORMAL_MSG_LAST_BUF_STRING_SYNC, "");
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_WX_IDENTITY_LIKE_MSG_LAST_BUF_STRING_SYNC, "");
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_WX_IDENTITY_COMMENT_MSG_LAST_BUF_STRING_SYNC, "");
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_FINDER_IDENTITY_NORMAL_MSG_LAST_BUF_STRING_SYNC, "");
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_FINDER_IDENTITY_SYSTEM_MSG_LAST_BUF_STRING_SYNC, "");
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_WX_IDENTITY_NORMAL_MSG_LAST_BUF_WRITE_INT_SYNC, 0);
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_FINDER_IDENTITY_NORMAL_MSG_LAST_BUF_WRITE_INT_SYNC, 0);
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_FINDER_IDENTITY_SYSTEM_MSG_LAST_BUF_WRITE_INT_SYNC, 0);
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_FINDER_IDENTITY_LIKE_MSG_LAST_BUF_WRITE_INT_SYNC, 0);
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_FINDER_IDENTITY_COMMENT_MSG_LAST_BUF_WRITE_INT_SYNC, 0);
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_FINDER_IDENTITY_FOLLOW_MSG_LAST_BUF_WRITE_INT_SYNC, 0);
                    q12.j jVar = q12.j.f332232n;
                    bVar.F(jVar);
                    bVar.q2(jVar);
                    rg0.j1.u().d().x(y2Var2, Integer.valueOf(iR4));
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_MSG_SYSTEM_INT_SYNC, 0);
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_HOT_LIST_SEARCH_REQUEST_ID_STRING, "");
                    rg0.j1.u().d().x(y2Var, 0);
                    com.tencent.mm.storage.r2 r2VarD4 = rg0.j1.u().d();
                    com.tencent.mm.storage.y2 y2Var4 = com.tencent.mm.storage.y2.USERINFO_FINDER_USER_AUTO_INCREMENT_ID_INT_SYNC;
                    int iR5 = r2VarD4.r(y2Var4, 0) + 1;
                    rg0.j1.u().d().x(y2Var4, Integer.valueOf(iR5));
                    Pa();
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "[doReInit] reInit done. incrementId=" + iR5, null);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderCommonFeatureService", e16, "do ReInit occur error!", new Object[0]);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1279L, 22L, 1L);
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "[doPrepareUser]... ", null);
                kotlinx.coroutines.l.d(this.T, null, null, new w3(null), 3, null);
                if (!z17) {
                    this.N.e(289389565, 6);
                }
            } else {
                Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                if (com.tencent.mm.sdk.platformtools.x8.K0(np2.c.e(context3))) {
                    rg0.j1.d().a(3930, this);
                    ((j12.i) ((oh5.n) this.Q).getValue()).b("without any finder username.");
                    if (!z17) {
                        this.N.e(289389053, 6);
                    }
                } else {
                    uv.a aVar = uv.a.f376162a;
                    y3 y3Var = new y3(this);
                    if (!uv.a.f376164c) {
                        synchronized (aVar) {
                            if (!uv.a.f376164c) {
                                if (uv.a.f376163b) {
                                    z16 = true;
                                } else {
                                    uv.a.f376165d = y3Var;
                                    z16 = false;
                                }
                                if (z16) {
                                    y3Var.invoke();
                                }
                            }
                        }
                    }
                }
            }
            if (z17) {
                this.N.e(289389565, 6);
            }
            k42.i0 i0Var = this.N;
            com.tencent.mm.plugin.finder.extension.reddot.q qVar = new com.tencent.mm.plugin.finder.extension.reddot.q();
            i0Var.getClass();
            k42.i0.f286198q.add(qVar);
            try {
                ke().prepare();
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderCommonFeatureService", e17, "reddot prepare", new Object[0]);
            }
            com.tencent.mm.plugin.finder.assist.v5 v5Var = com.tencent.mm.plugin.finder.assist.v5.f97131d;
            rg0.j1.n().f345592b.a(3862, v5Var);
            rg0.j1.n().f345592b.a(7143, v5Var);
            rg0.j1.n().f345592b.a(3906, v5Var);
            com.tencent.mm.plugin.finder.extension.reddot.s1 s1Var = (com.tencent.mm.plugin.finder.extension.reddot.s1) bv4.n0.c(com.tencent.mm.plugin.finder.extension.reddot.s1.class);
            s1Var.f100107i.alive();
            ue.e.e(new com.tencent.mm.plugin.finder.extension.reddot.m1(s1Var));
            Context context4 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.e(context4, "null cannot be cast to non-null type android.app.Application");
            ((Application) context4).registerActivityLifecycleCallbacks(new com.tencent.mm.plugin.finder.extension.reddot.n1(s1Var));
            com.tencent.mm.storage.r2 r2VarD5 = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var5 = com.tencent.mm.storage.y2.USERINFO_FINDER_HAS_CLEAR_WX_IDENTITY_MSG_LAST_BUF_INT_SYNC;
            if (r2VarD5.r(y2Var5, 0) == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "doSomethingImportantOnStart: clear wx identity message last buffer when upgrade", null);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_WX_IDENTITY_LIKE_MSG_LAST_BUF_STRING_SYNC, "");
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GET_WX_IDENTITY_COMMENT_MSG_LAST_BUF_STRING_SYNC, "");
                rg0.j1.u().d().x(y2Var5, 1);
            }
        }
    }

    public pp2.t6 sd() {
        return (t32.r1) ((oh5.n) ((o1) bv4.n0.c(o1.class)).f217303d).getValue();
    }

    public final uc0 se() {
        return (uc0) ((oh5.n) this.f217487w).getValue();
    }

    public void sg(al2 al2Var, int i16, hj0 extStats) {
        kotlin.jvm.internal.o.g(extStats, "extStats");
        rg0.j1.d().g(new g32.u4(al2Var, i16, extStats, (String) null));
    }

    public void tg(pp2.d5 state, boolean z16) {
        kotlin.jvm.internal.o.g(state, "state");
        this.f217485u1.put(state, Boolean.valueOf(z16));
    }

    public void vb(Context context, String str, String str2, boolean z16, int i16, String str3) {
        kotlin.jvm.internal.o.g(context, "context");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "enterProfileForWxPay exportId empty", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "enterFeedForWxPay exportId:" + str + ", enterCommentScene:" + i16 + ", extraInfo:" + str3, null);
        Intent intent = new Intent();
        intent.putExtra("from_user", nt0.w1.s());
        intent.putExtra("feed_encrypted_object_id", str);
        if (str2 == null) {
            str2 = "";
        }
        intent.putExtra("feed_object_nonceId", str2);
        intent.putExtra("key_need_related_list", true);
        intent.putExtra("key_comment_scene", i16);
        intent.putExtra("key_reuqest_scene", 22);
        if (str3 == null) {
            str3 = "";
        }
        intent.putExtra("key_extra_info", str3);
        if (xp2.d.f425846a.b("entrance") != 0) {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).qh(context);
        } else {
            ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(i16, 2, 25, intent);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Je(context, intent, false);
        }
    }

    public void vg(Context context, String username, String subTitle, boolean z16, String okText, com.tencent.mm.ui.widget.dialog.g dialogClick, DialogInterface.OnDismissListener onDismissListener) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(subTitle, "subTitle");
        kotlin.jvm.internal.o.g(okText, "okText");
        kotlin.jvm.internal.o.g(dialogClick, "dialogClick");
        xn2.i iVar = new xn2.i(context);
        if (onDismissListener != null) {
            iVar.f425476e = onDismissListener;
        }
        iVar.c(username);
        is4.a.b(context, (int) (is4.a.q(context) * 14.0f));
        if (!com.tencent.mm.sdk.platformtools.x8.K0(subTitle)) {
            iVar.f425473b.f198396b.f198336t = ((nt1.b) ((qt1.r) bv4.n0.c(qt1.r.class))).da(context, subTitle);
        }
        iVar.b(Boolean.valueOf(z16));
        iVar.f425475d = okText;
        iVar.a(dialogClick);
        iVar.f425474c.show();
    }

    public int we() {
        int iB = j42.y.b(((to2.l0) d05.u.f207372a.e(w6.class).a(to2.l0.class)).E3());
        if (-1 == iB) {
            return 1;
        }
        return iB;
    }

    public final fn2.y xd() {
        return (fn2.y) this.W.getValue();
    }

    public void xf() {
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_HAS_GET_REWARD_BOOLEAN_SYNC;
        if (r2VarD.o(y2Var, false)) {
            return;
        }
        rg0.j1.u().d().x(y2Var, Boolean.TRUE);
        lk2 lk2Var = new lk2();
        lk2Var.f404138h = String.valueOf(kc.c());
        lk2Var.f404134d = 0;
        lk2Var.f404135e = 1018;
        kr2 kr2Var = new kr2();
        kr2Var.f403372d = 1;
        kr2Var.f403376h = 1;
        kr2Var.f403377i = "TLPersonalCenter";
        lk2Var.f404137g.add(kr2Var);
        kr2 kr2Var2 = new kr2();
        kr2Var2.f403372d = 1;
        kr2Var2.f403376h = 1;
        kr2Var2.f403377i = "FinderPosterEntrance";
        lk2Var.f404137g.add(kr2Var2);
        kr2 kr2Var3 = new kr2();
        kr2Var3.f403372d = 1;
        kr2Var3.f403376h = 1;
        kr2Var3.f403377i = "FinderLiveIncomeEntrance";
        kr2Var3.f403378m = "TLPersonalCenter";
        lk2Var.f404137g.add(kr2Var3);
        pp2.z8.u0(ke(), lk2Var, "notifyFinderLiveFirstReward", null, false, null, 28, null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "notifyFinderLiveFirstReward", null);
    }

    public boolean xg() {
        return si2.a.f356514a.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object ya(java.lang.String r20, long r21, int r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.w6.ya(java.lang.String, long, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public v20 yc() {
        return (v20) this.f217473p.getValue();
    }

    public void yg(Context context, String title, String content, DialogInterface.OnClickListener onClickListener) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(content, "content");
        FinderBottomCustomDialogHelper.INSTANCE.showOverSeaAgreeConfirmDiaglog(context, title, content, onClickListener);
    }

    public void zf(boolean z16, int i16, boolean z17) {
        FinderVideoCtrlEvent finderVideoCtrlEvent = new FinderVideoCtrlEvent();
        pd pdVar = finderVideoCtrlEvent.f51682g;
        pdVar.f213829a = z16;
        pdVar.f213830b = i16;
        pdVar.f213831c = z17;
        finderVideoCtrlEvent.b(Looper.getMainLooper());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "notifyFinderVideoPlayStateToChange, shouldPlay=" + z16, null);
    }
}
