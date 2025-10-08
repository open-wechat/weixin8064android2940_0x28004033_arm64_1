package fk2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderPostPageDeleteStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderPostStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderPostTraceSourceDataStruct;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderMediaExtra;
import com.tencent.mm.protocal.protobuf.FinderMediaReportInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import dz0.w6;
import gf5.el;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import nt0.kc;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a72;
import wq4.al2;
import wq4.c40;
import wq4.e72;
import wq4.gb2;
import wq4.k04;
import wq4.l34;
import wq4.q04;
import wq4.q14;
import wq4.vh2;
import wq4.vt2;
import wq4.w04;
import wq4.wa6;

/* loaded from: classes13.dex */
public final class k2 {

    /* renamed from: b */
    public static FinderFeedReportObject f230403b;

    /* renamed from: a */
    public static final k2 f230402a = new k2();

    /* renamed from: c */
    public static final ConcurrentHashMap f230404c = new ConcurrentHashMap();

    /* renamed from: d */
    public static final ConcurrentHashMap f230405d = new ConcurrentHashMap();

    /* renamed from: e */
    public static final ConcurrentHashMap f230406e = new ConcurrentHashMap();

    /* renamed from: f */
    public static final Set f230407f = ph5.z.y0(new Integer[]{7, 13, 16, 27, 28});

    /* renamed from: g */
    public static final List f230408g = ph5.c0.i(el.FinderMusicReportInfoSceneShoot, el.FinderMusicReportInfoSceneEdit);

    /* renamed from: h */
    public static final oh5.g f230409h = oh5.h.a(b2.f230219d);

    /* renamed from: i */
    public static final long f230410i = 2;

    /* renamed from: j */
    public static final im2.u0 f230411j = new d2();

    public static void G(k2 k2Var, String customKey, FinderItem finderItem, int i16, String str, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        if ((i17 & 8) != 0) {
            str = "";
        }
        k2Var.getClass();
        kotlin.jvm.internal.o.g(customKey, "customKey");
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        k2Var.H(customKey, finderItem.field_reportObject, k2Var.q(finderItem.field_reportObject, finderItem, i16, str));
    }

    public static /* synthetic */ void K(k2 k2Var, Context context, int i16, vt2 vt2Var, long j16, int i17, int i18, Object obj) throws JSONException {
        if ((i18 & 8) != 0) {
            j16 = 0;
        }
        long j17 = j16;
        if ((i18 & 16) != 0) {
            i17 = 0;
        }
        k2Var.J(context, i16, vt2Var, j17, i17);
    }

    public static /* synthetic */ void M(k2 k2Var, Context context, int i16, String str, long j16, int i17, int i18, Object obj) throws JSONException {
        if ((i18 & 4) != 0) {
            str = null;
        }
        String str2 = str;
        if ((i18 & 8) != 0) {
            j16 = 0;
        }
        long j17 = j16;
        if ((i18 & 16) != 0) {
            i17 = 0;
        }
        k2Var.L(context, i16, str2, j17, i17);
    }

    public static void N(k2 k2Var, View view, String viewId, int i16, Map map, tq1.a aVar, int i17, Object obj) {
        Intent intent;
        Intent intent2;
        int i18 = (i17 & 4) != 0 ? 40 : i16;
        Map map2 = (i17 & 8) != 0 ? null : map;
        tq1.a aVar2 = (i17 & 16) != 0 ? null : aVar;
        k2Var.getClass();
        kotlin.jvm.internal.o.g(viewId, "viewId");
        if (view == null) {
            return;
        }
        Context context = view.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        long longExtra = 0;
        if (activity != null && (intent2 = activity.getIntent()) != null) {
            longExtra = intent2.getLongExtra("key_ref_feed_id", 0L);
        }
        String strT = ah0.v.t(longExtra);
        int intExtra = (activity == null || (intent = activity.getIntent()) == null) ? 0 : intent.getIntExtra("key_ref_comment_scene", 0);
        String strMd = ((f3) bv4.n0.c(f3.class)).Md(longExtra, intExtra);
        Map mapK = ph5.c1.k(new oh5.l("source_feedid", strT), new oh5.l("source_feed_commentscene", Integer.valueOf(intExtra)), new oh5.l("source_feed_sessionbuffer", strMd));
        if (map2 != null) {
            mapK.putAll(map2);
        }
        StringBuilder sb6 = new StringBuilder("[reportViewEventToSession3] viewId:");
        sb6.append(viewId);
        sb6.append(" sourceFeedId:");
        sb6.append(strT);
        sb6.append(" sourceCommentScene:");
        sb6.append(intExtra);
        sb6.append(" sourceFeedSessionBuffer:");
        sb6.append(strMd.length() == 0);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostReportLogic", sb6.toString(), null);
        j42.o0.e(view, viewId, i18, 0, false, true, mapK, aVar2, 12, null);
    }

    public static void W(k2 k2Var, int i16, a72 a72Var, int i17, int i18, Object obj) {
        if ((i18 & 2) != 0) {
            a72Var = null;
        }
        if ((i18 & 4) != 0) {
            i17 = -1;
        }
        k2Var.getClass();
        FinderFeedReportObject finderFeedReportObject = f230403b;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setLbsFlag(i16);
            finderFeedReportObject.setSelectLocation(a72Var);
            finderFeedReportObject.setRecommend_lbs_position(i17);
        }
    }

    public static final String a(k2 k2Var) {
        k2Var.getClass();
        return j9.f96811l + "post_loading_info";
    }

    public static /* synthetic */ void e(k2 k2Var, FinderPostStruct finderPostStruct, int i16, int i17, FinderFeedReportObject finderFeedReportObject, FinderItem finderItem, boolean z16, int i18, Object obj) throws JSONException, Resources.NotFoundException {
        if ((i18 & 16) != 0) {
            finderItem = null;
        }
        FinderItem finderItem2 = finderItem;
        if ((i18 & 32) != 0) {
            z16 = false;
        }
        k2Var.d(finderPostStruct, i16, i17, finderFeedReportObject, finderItem2, z16);
    }

    public static vh2 o(k2 k2Var, FinderFeedReportObject finderFeedReportObject, String moduleName, String str, String str2, int i16, long j16, di5.q qVar, int i17, Object obj) {
        Object next;
        vh2 vh2Var;
        vh2 vh2Var2;
        String str3 = (i17 & 4) != 0 ? "" : str;
        String str4 = (i17 & 8) != 0 ? "" : str2;
        int i18 = (i17 & 16) != 0 ? -1 : i16;
        long j17 = (i17 & 32) != 0 ? 0L : j16;
        vh2 vh2Var3 = null;
        di5.q qVar2 = (i17 & 64) != 0 ? null : qVar;
        k2Var.getClass();
        kotlin.jvm.internal.o.g(finderFeedReportObject, "<this>");
        kotlin.jvm.internal.o.g(moduleName, "moduleName");
        LinkedList<vh2> loadingInfoList = finderFeedReportObject.getLoadingInfoList();
        kotlin.jvm.internal.o.f(loadingInfoList, "getLoadingInfoList(...)");
        synchronized (loadingInfoList) {
            LinkedList<vh2> loadingInfoList2 = finderFeedReportObject.getLoadingInfoList();
            kotlin.jvm.internal.o.f(loadingInfoList2, "getLoadingInfoList(...)");
            Iterator<T> it = loadingInfoList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                vh2 vh2Var4 = (vh2) next;
                boolean z16 = true;
                if (!kotlin.jvm.internal.o.b(vh2Var4 != null ? vh2Var4.getString(1) : null, moduleName) || !hk2.a.a(vh2Var4.getString(0), str3) || !hk2.a.a(vh2Var4.getString(2), str4) || j17 != vh2Var4.getLong(3)) {
                    z16 = false;
                }
                if (z16) {
                    break;
                }
            }
            vh2Var = (vh2) next;
        }
        if (vh2Var == null) {
            if (qVar2 != null && (vh2Var2 = (vh2) qVar2.invoke(moduleName, str3, str4)) != null) {
                LinkedList<vh2> loadingInfoList3 = finderFeedReportObject.getLoadingInfoList();
                kotlin.jvm.internal.o.f(loadingInfoList3, "getLoadingInfoList(...)");
                synchronized (loadingInfoList3) {
                    finderFeedReportObject.getLoadingInfoList().add(vh2Var2);
                }
                vh2Var3 = vh2Var2;
            }
            vh2Var = vh2Var3;
        }
        if (vh2Var != null) {
            vh2Var.set(5, Integer.valueOf(i18));
        }
        return vh2Var;
    }

    public static kotlinx.coroutines.q2 s(k2 k2Var, th5.l lVar, kotlinx.coroutines.z0 z0Var, di5.p pVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            lVar = th5.m.f364638d;
        }
        if ((i16 & 2) != 0) {
            z0Var = kotlinx.coroutines.z0.DEFAULT;
        }
        k2Var.getClass();
        return kotlinx.coroutines.l.c((kotlinx.coroutines.x0) ((oh5.n) f230409h).getValue(), lVar, z0Var, pVar);
    }

    public static void u(k2 k2Var, FinderItem finderItem, String str, String str2, String str3, int i16, long j16, int i17, Object obj) {
        String str4 = (i17 & 4) != 0 ? "" : str2;
        String str5 = (i17 & 8) != 0 ? "" : str3;
        int i18 = (i17 & 16) != 0 ? -1 : i16;
        long j17 = (i17 & 32) != 0 ? 0L : j16;
        k2Var.getClass();
        FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
        if (finderFeedReportObject != null) {
            f230402a.t(finderFeedReportObject, str, str4, str5, i18, j17);
            dl2.t.f214868a.l(finderItem);
        }
    }

    public static void v(k2 k2Var, String moduleName, String str, String str2, int i16, long j16, int i17, Object obj) {
        String str3 = (i17 & 2) != 0 ? "" : str;
        String str4 = (i17 & 4) != 0 ? "" : str2;
        int i18 = (i17 & 8) != 0 ? -1 : i16;
        long j17 = (i17 & 16) != 0 ? 0L : j16;
        k2Var.getClass();
        kotlin.jvm.internal.o.g(moduleName, "moduleName");
        FinderFeedReportObject finderFeedReportObject = f230403b;
        if (finderFeedReportObject != null) {
            f230402a.t(finderFeedReportObject, moduleName, str3, str4, i18, j17);
        }
    }

    public static void x(k2 k2Var, FinderItem finderItem, String str, String str2, String str3, int i16, long j16, int i17, Object obj) {
        String str4 = (i17 & 4) != 0 ? "" : str2;
        String str5 = (i17 & 8) != 0 ? "" : str3;
        int i18 = (i17 & 16) != 0 ? -1 : i16;
        long j17 = (i17 & 32) != 0 ? 0L : j16;
        k2Var.getClass();
        FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
        if (finderFeedReportObject != null) {
            f230402a.w(finderFeedReportObject, str, str4, str5, i18, j17);
            dl2.t.f214868a.l(finderItem);
        }
    }

    public static void y(k2 k2Var, String moduleName, String str, String str2, int i16, long j16, int i17, Object obj) {
        String str3 = (i17 & 2) != 0 ? "" : str;
        String str4 = (i17 & 4) != 0 ? "" : str2;
        int i18 = (i17 & 8) != 0 ? -1 : i16;
        long j17 = (i17 & 16) != 0 ? 0L : j16;
        k2Var.getClass();
        kotlin.jvm.internal.o.g(moduleName, "moduleName");
        FinderFeedReportObject finderFeedReportObject = f230403b;
        if (finderFeedReportObject != null) {
            f230402a.w(finderFeedReportObject, moduleName, str3, str4, i18, j17);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A(int r4) {
        /*
            r3 = this;
            com.tencent.mm.protocal.protobuf.FinderFeedReportObject r0 = fk2.k2.f230403b
            if (r0 == 0) goto L48
            int r1 = r0.getEnterScene()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.util.Set r2 = fk2.k2.f230407f
            boolean r1 = r2.contains(r1)
            if (r1 == 0) goto L18
            r1 = 4
            if (r4 == r1) goto L18
            goto L19
        L18:
            r1 = r4
        L19:
            r0.setVideoSource(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "[pickMedia] videoSource:"
            r1.<init>(r2)
            int r2 = r0.getVideoSource()
            r1.append(r2)
            java.lang.String r2 = " mediaSource:"
            r1.append(r2)
            r1.append(r4)
            java.lang.String r4 = " enterScene:"
            r1.append(r4)
            int r4 = r0.getEnterScene()
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0 = 0
            java.lang.String r1 = "Finder.FinderPostReportLogic"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r4, r0)
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.k2.A(int):void");
    }

    public final void B(int i16, FinderItem finderItem) {
        FinderFeedReportObject finderFeedReportObject = f230403b;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setExitPageId(i16);
            if (i16 == 4) {
                finderFeedReportObject.setSendOrExitButtonTime(kc.c());
            }
            FinderFeedReportObject finderFeedReportObject2 = f230403b;
            if (finderFeedReportObject2 != null) {
                ah0.v.N("Finder.FinderPostReportLogic", new f2(finderFeedReportObject2, finderItem));
            }
            FinderFeedReportObject finderFeedReportObject3 = f230403b;
            if (finderFeedReportObject3 != null) {
                ah0.v.N("Finder.FinderPostReportLogic", new g2(finderFeedReportObject3, false));
            }
        }
        s(this, null, null, new e2("exit", null), 3, null);
    }

    public final void C(Context context, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        boolean z17 = np2.c.e(context).length() > 0;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(rg0.j1.b().j());
        sb6.append('_');
        boolean z18 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        String string = sb6.toString();
        int i17 = (((w6) bv4.n0.c(w6.class)).ke().G0("TLPostCamera") == null && ((w6) bv4.n0.c(w6.class)).ke().G0("TLCamera") == null) ? 0 : 1;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[5];
        objArr[0] = string;
        objArr[1] = Integer.valueOf(z16 ? 1 : 2);
        objArr[2] = Integer.valueOf(i16);
        objArr[3] = Integer.valueOf(z17 ? 1 : 2);
        objArr[4] = Integer.valueOf(i17);
        g0Var.c(20949, objArr);
    }

    public final void D(int i16, int i17, long j16, long j17) {
        FinderPostPageDeleteStruct finderPostPageDeleteStruct = new FinderPostPageDeleteStruct();
        FinderFeedReportObject finderFeedReportObject = f230403b;
        if (finderFeedReportObject != null) {
            finderPostPageDeleteStruct.f54697d = finderPostPageDeleteStruct.b("PostId", finderFeedReportObject.getPostId(), true);
            finderPostPageDeleteStruct.f54698e = finderPostPageDeleteStruct.b("EditId", finderFeedReportObject.getEditId(), true);
            finderPostPageDeleteStruct.f54699f = finderFeedReportObject.getVideoSource();
            finderPostPageDeleteStruct.f54700g = i17;
            finderPostPageDeleteStruct.f54701h = j16;
            finderPostPageDeleteStruct.f54702i = j17;
            finderPostPageDeleteStruct.f54703j = i16;
            finderPostPageDeleteStruct.k();
            ((f3) bv4.n0.c(f3.class)).Dg(finderPostPageDeleteStruct);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:328:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0859  */
    /* JADX WARN: Removed duplicated region for block: B:533:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [com.tencent.mm.protobuf.e] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E(com.tencent.mm.plugin.finder.storage.FinderItem r41, boolean r42) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.k2.E(com.tencent.mm.plugin.finder.storage.FinderItem, boolean):void");
    }

    public final void F(String customKey, w04 w04Var) {
        kotlin.jvm.internal.o.g(customKey, "customKey");
        FinderFeedReportObject finderFeedReportObject = f230403b;
        if (w04Var == null) {
            w04Var = q(finderFeedReportObject, null, 0, "");
        }
        H(customKey, finderFeedReportObject, w04Var);
    }

    public final void H(String str, FinderFeedReportObject finderFeedReportObject, w04 w04Var) {
        if (finderFeedReportObject == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostReportLogic", "[reportPostTrace28992] reportObject is null, customKey:" + str, null);
            return;
        }
        FinderPostTraceSourceDataStruct finderPostTraceSourceDataStruct = new FinderPostTraceSourceDataStruct();
        finderPostTraceSourceDataStruct.f54768f = finderPostTraceSourceDataStruct.b("TraceKey", finderFeedReportObject.getTraceKey(), true);
        finderPostTraceSourceDataStruct.f54769g = finderPostTraceSourceDataStruct.b("CustomKey", str, true);
        finderPostTraceSourceDataStruct.f54770h = kc.e();
        finderPostTraceSourceDataStruct.f54779q = finderPostTraceSourceDataStruct.b("FinderUsername", k12.b.f285577e.A(), true);
        finderPostTraceSourceDataStruct.f54773k = CdnLogic.getRecentAverageSpeed(2);
        finderPostTraceSourceDataStruct.f54775m = w04Var.getLong(3);
        finderPostTraceSourceDataStruct.f54776n = w04Var.getLong(2);
        finderPostTraceSourceDataStruct.f54778p = w04Var.getInteger(0);
        finderPostTraceSourceDataStruct.f54772j = w04Var.getInteger(5);
        finderPostTraceSourceDataStruct.f54777o = finderPostTraceSourceDataStruct.b("RetMsg", w04Var.getString(6), true);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enterScene", finderFeedReportObject.getEnterScene());
        jSONObject.put("mediaCount", w04Var.getInteger(1));
        jSONObject.put("feedId", w04Var.getString(4));
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderPostTraceSourceDataStruct.f54771i = finderPostTraceSourceDataStruct.b("ClientInfo", wk5.i0.r(string, ",", ";", false), true);
        finderPostTraceSourceDataStruct.k();
        ((f3) bv4.n0.c(f3.class)).Dg(finderPostTraceSourceDataStruct);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostReportLogic", "[reportPostTrace28992] traceKey:" + finderFeedReportObject.getTraceKey() + " customKey:" + str, null);
    }

    public final void I(boolean z16, e30 e30Var) {
        FinderItem finderItemY0 = e30Var.y0();
        FinderFeedReportObject finderFeedReportObject = finderItemY0.field_reportObject;
        if (finderFeedReportObject != null) {
            if (finderFeedReportObject.getDraftObjectId() == 0) {
                long j16 = e30Var.field_objectId;
                if (j16 != 0) {
                    finderFeedReportObject.setDraftObjectId(j16);
                }
            }
            ah0.v.N("Finder.FinderPostReportLogic", new h2(z16, finderFeedReportObject, e30Var, finderItemY0));
        }
        FinderFeedReportObject finderFeedReportObject2 = f230403b;
        if (finderFeedReportObject2 != null) {
            ah0.v.N("Finder.FinderPostReportLogic", new g2(finderFeedReportObject2, true));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void J(android.content.Context r9, int r10, wq4.vt2 r11, long r12, int r14) throws org.json.JSONException {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.String r0 = ""
            if (r11 == 0) goto L42
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L23
            r1.<init>()     // Catch: org.json.JSONException -> L23
            java.lang.String r2 = "template_id"
            java.lang.String r3 = r11.f412819d     // Catch: org.json.JSONException -> L23
            r1.put(r2, r3)     // Catch: org.json.JSONException -> L23
            java.lang.String r2 = "template_type"
            int r11 = r11.f412820e     // Catch: org.json.JSONException -> L23
            r1.put(r2, r11)     // Catch: org.json.JSONException -> L23
            java.lang.String r11 = r1.toString()     // Catch: org.json.JSONException -> L23
            goto L3d
        L23:
            r11 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "reportClickToSession2 >> "
            r1.<init>(r2)
            java.lang.String r11 = r11.getMessage()
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            r1 = 0
            java.lang.String r2 = "Finder.FinderPostReportLogic"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r11, r1)
            r11 = r0
        L3d:
            if (r11 != 0) goto L40
            goto L42
        L40:
            r4 = r11
            goto L43
        L42:
            r4 = r0
        L43:
            r1 = r8
            r2 = r9
            r3 = r10
            r5 = r12
            r7 = r14
            r1.L(r2, r3, r4, r5, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.k2.J(android.content.Context, int, wq4.vt2, long, int):void");
    }

    public final void L(Context context, int i16, String str, long j16, int i17) throws JSONException {
        JSONObject jSONObject;
        int integer;
        kotlin.jvm.internal.o.g(context, "context");
        Activity activity = context instanceof Activity ? (Activity) context : null;
        Intent intent = activity != null ? activity.getIntent() : null;
        long longExtra = intent != null ? intent.getLongExtra("key_ref_feed_id", 0L) : 0L;
        if (longExtra == 0) {
            longExtra = j16;
        }
        String strT = ah0.v.t(longExtra);
        int intExtra = intent != null ? intent.getIntExtra("key_ref_comment_scene", 0) : 0;
        if (intExtra == 0) {
            intExtra = i17;
        }
        String strMd = ((f3) bv4.n0.c(f3.class)).Md(longExtra, intExtra);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostReportLogic", "[reportToSession2] actionType=" + i16 + " sourceFeedId=" + strT + ", sourcecommentScene=" + intExtra, null);
        FinderItem finderItemH = cl2.k.f24702a.h(longExtra);
        if (finderItemH == null) {
            finderItemH = new FinderItem();
            finderItemH.field_id = longExtra;
            FinderObject finderObject = new FinderObject();
            finderObject.setId(longExtra);
            finderItemH.setFeedObject(finderObject);
        }
        FinderItem finderItem = finderItemH;
        if (str == null || str.length() == 0) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderPostReportLogic", e16.getMessage(), null);
                jSONObject = new JSONObject();
            }
        }
        JSONObject jSONObject2 = jSONObject;
        try {
            jSONObject2.put("feedId", strT);
            FinderFeedReportObject finderFeedReportObject = f230403b;
            if (finderFeedReportObject != null) {
                jSONObject2.put("song_source_position", finderFeedReportObject.getSourcePosition());
                jSONObject2.put("source_feedid", strT);
                jSONObject2.put("source_feed_commentScene", intExtra);
                jSONObject2.put("source_feed_sessionbuffer", strMd);
                jSONObject2.put("source_song_id", finderFeedReportObject.getSongId());
                jSONObject2.put("enter_child_scene", finderFeedReportObject.getChildEnterScene());
            }
        } catch (JSONException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderPostReportLogic", e17.getMessage(), null);
        }
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        i0 i0Var = i0.f230361a;
        String string = jSONObject2.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        if (intExtra == 0) {
            integer = al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0;
        } else {
            integer = intExtra;
        }
        i0Var.c(al2VarJ3, finderItem, i16, string, integer);
    }

    public final void O(long j16, int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostReportLogic", "savePostError " + j16 + ", " + i16 + ", " + i17, null);
        dl2.s sVar = dl2.t.f214868a;
        FinderItem finderItemF = sVar.f(j16);
        if (finderItemF != null) {
            FinderFeedReportObject finderFeedReportObject = finderItemF.field_reportObject;
            if (finderFeedReportObject != null) {
                finderFeedReportObject.setCgiErrorType(i16);
            }
            FinderFeedReportObject finderFeedReportObject2 = finderItemF.field_reportObject;
            if (finderFeedReportObject2 != null) {
                finderFeedReportObject2.setCgiErrorCode(i17);
            }
            sVar.l(finderItemF);
        }
    }

    public final void P(ArrayList arrayList, int i16, int i17) {
        FinderFeedReportObject finderFeedReportObject = f230403b;
        if (finderFeedReportObject != null) {
            if (arrayList != null) {
                HashSet hashSet = new HashSet();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String string = ((k04) it.next()).getString(0);
                    if (string == null) {
                        string = "";
                    }
                    hashSet.add(string);
                }
                finderFeedReportObject.setMentionCount(hashSet.size());
            }
            finderFeedReportObject.setClickMentionCount(i16);
            finderFeedReportObject.setClickSucMentionCount(i17);
            finderFeedReportObject.setMentionRepeatCount(arrayList != null ? arrayList.size() : 0);
        }
    }

    public final void Q(String clickId) {
        kotlin.jvm.internal.o.g(clickId, "clickId");
        FinderFeedReportObject finderFeedReportObject = f230403b;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setClickId(clickId);
        }
    }

    public final void R(el reportInfoScene, gb2 gb2Var) {
        kotlin.jvm.internal.o.g(reportInfoScene, "reportInfoScene");
        String strN = n(reportInfoScene);
        if (gb2Var != null) {
            f230405d.put(strN, gb2Var);
        }
    }

    public final void S(String postId, String str) {
        kotlin.jvm.internal.o.g(postId, "postId");
        FinderFeedReportObject finderFeedReportObject = f230403b;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setPostId(postId);
            if (str != null) {
                finderFeedReportObject.setEditId(str);
            }
        }
    }

    public final void T(long j16, int i16) {
        FinderFeedReportObject finderFeedReportObject = f230403b;
        if (finderFeedReportObject != null) {
            if (finderFeedReportObject.getSourceFeedInfo() == null) {
                finderFeedReportObject.setSourceFeedInfo(new q14());
            }
            q14 sourceFeedInfo = finderFeedReportObject.getSourceFeedInfo();
            if (sourceFeedInfo != null) {
                sourceFeedInfo.set(0, Long.valueOf(j16));
            }
            q14 sourceFeedInfo2 = finderFeedReportObject.getSourceFeedInfo();
            if (sourceFeedInfo2 != null) {
                sourceFeedInfo2.set(1, Integer.valueOf(i16));
            }
            q14 sourceFeedInfo3 = finderFeedReportObject.getSourceFeedInfo();
            if (sourceFeedInfo3 == null) {
                return;
            }
            sourceFeedInfo3.set(2, ((f3) bv4.n0.c(f3.class)).Md(j16, i16));
        }
    }

    public final void U(String templateInfo) {
        kotlin.jvm.internal.o.g(templateInfo, "templateInfo");
        FinderFeedReportObject finderFeedReportObject = f230403b;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setTempateInfo(templateInfo);
        }
    }

    public final void V(FinderFeedReportObject reportObject) {
        kotlin.jvm.internal.o.g(reportObject, "reportObject");
        StringBuilder sb6 = new StringBuilder("[startPost] entrance:");
        sb6.append(reportObject.getEnterScene());
        sb6.append(" isDraft:");
        sb6.append(reportObject.getDraft() == 1);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostReportLogic", sb6.toString(), null);
        f230403b = reportObject;
        String str = kc.c() + '_' + k12.b.f285577e.A();
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        FinderFeedReportObject finderFeedReportObject = f230403b;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setFlowId(str);
        }
        FinderFeedReportObject finderFeedReportObject2 = f230403b;
        if (finderFeedReportObject2 != null) {
            finderFeedReportObject2.setSessionId(strYa);
        }
        F("andr_Post_Entry", null);
        hk2.b bVar = hk2.b.f262407a;
        hk2.d dVar = hk2.c.f262408a;
        bVar.b(str, hk2.c.f262408a);
    }

    public final void X(e72 finderMJPublisherInfo) {
        kotlin.jvm.internal.o.g(finderMJPublisherInfo, "finderMJPublisherInfo");
        FinderFeedReportObject finderFeedReportObject = f230403b;
        if (finderFeedReportObject != null) {
            ah0.v.N("Finder.FinderPostReportLogic", new j2(finderFeedReportObject, finderMJPublisherInfo));
        }
    }

    public final String b(List multiMediaInfo) throws JSONException {
        kotlin.jvm.internal.o.g(multiMediaInfo, "multiMediaInfo");
        JSONArray jSONArray = new JSONArray();
        Iterator it = multiMediaInfo.iterator();
        while (it.hasNext()) {
            FinderMediaReportInfo finderMediaReportInfo = (FinderMediaReportInfo) it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("w", finderMediaReportInfo.getWidth());
            jSONObject.put("h", finderMediaReportInfo.getHeight());
            jSONObject.put(V2TXJSAdapterConstants.PUSHER_KEY_FPS, finderMediaReportInfo.getFps());
            jSONObject.put("audiobitrate", finderMediaReportInfo.getAudioBitrate());
            jSONObject.put("videobitrate", finderMediaReportInfo.getVideoBitrate());
            jSONArray.put(jSONObject);
        }
        String string = jSONArray.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final void c(FinderItem finderItem) {
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        long jC = kc.c();
        u(this, finderItem, "PostConfirmCgi", null, null, 0, jC, 28, null);
        u(this, finderItem, "RealWait", null, null, 0, jC, 28, null);
    }

    public final void d(FinderPostStruct finderPostStruct, int i16, int i17, FinderFeedReportObject finderFeedReportObject, FinderItem finderItem, boolean z16) throws JSONException, Resources.NotFoundException {
        a72 selectLocation;
        boolean z17;
        FinderMediaExtra mediaExtra;
        JSONObject jSONObject;
        finderPostStruct.f54724f = i16;
        finderPostStruct.f54737l0 = i17;
        finderPostStruct.f54720d = finderPostStruct.b("SessionId", finderFeedReportObject.getSessionId(), true);
        finderPostStruct.f54722e = finderFeedReportObject.getEnterScene();
        finderPostStruct.f54726g = finderPostStruct.b("FeedID", z16 ? ah0.v.t(finderFeedReportObject.getDraftObjectId()) : ah0.v.t(finderItem != null ? finderItem.getId() : 0L), true);
        finderPostStruct.f54725f0 = finderPostStruct.b("draftId", ah0.v.t(finderFeedReportObject.getDraftObjectId()), true);
        finderPostStruct.f54727g0 = finderFeedReportObject.getDraftType();
        finderPostStruct.f54728h = finderFeedReportObject.getExitPageId();
        finderPostStruct.f54730i = finderFeedReportObject.getEnterTakePhotoTime();
        finderPostStruct.f54732j = finderFeedReportObject.getEnterVideoEditTime();
        finderPostStruct.f54734k = finderFeedReportObject.getSendOrExitButtonTime();
        finderPostStruct.f54736l = r(finderFeedReportObject);
        finderPostStruct.f54738m = finderFeedReportObject.getVideoSource();
        finderPostStruct.f54740n = finderFeedReportObject.getVideoEmojiCount();
        finderPostStruct.f54742o = finderFeedReportObject.getVideoWordingCount();
        String videoMusicId = finderFeedReportObject.getVideoMusicId();
        String str = "";
        if (videoMusicId == null) {
            videoMusicId = "";
        }
        finderPostStruct.f54744p = finderPostStruct.b("VideoMusicId", videoMusicId, true);
        String likeMusicFeedId = finderFeedReportObject.getLikeMusicFeedId();
        if (likeMusicFeedId == null) {
            likeMusicFeedId = "";
        }
        finderPostStruct.f54761x0 = finderPostStruct.b("LikeFeedid", likeMusicFeedId, true);
        finderPostStruct.f54746q = finderFeedReportObject.getVideoMusicIndex();
        finderPostStruct.f54748r = finderFeedReportObject.getVideoMusicSearch();
        finderPostStruct.f54750s = finderFeedReportObject.getVideoPostType();
        finderPostStruct.f54754u = finderFeedReportObject.getExistDesc();
        finderPostStruct.f54756v = finderFeedReportObject.getDescCount();
        String actionTrace = finderFeedReportObject.getActionTrace();
        if (actionTrace == null) {
            actionTrace = "";
        }
        finderPostStruct.f54758w = finderPostStruct.b("Action", actionTrace, true);
        finderPostStruct.f54760x = finderFeedReportObject.getLbsFlag();
        finderPostStruct.f54747q0 = finderFeedReportObject.getSubLbsFlag();
        String link = finderFeedReportObject.getLink();
        if (link == null) {
            link = "";
        }
        finderPostStruct.f54762y = finderPostStruct.b("Url", link, true);
        finderPostStruct.f54764z = finderFeedReportObject.getDraft();
        finderPostStruct.B = finderPostStruct.b("TagId", "", true);
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        finderPostStruct.C = f230410i;
        finderPostStruct.F = finderFeedReportObject.getMentionCount();
        finderPostStruct.G = finderFeedReportObject.getClickMentionCount();
        finderPostStruct.H = finderFeedReportObject.getClickSucMentionCount();
        finderPostStruct.I = finderFeedReportObject.getMentionRepeatCount();
        JSONObject jSONObjectZ = z(z(z(null, "is_change_product_title", finderFeedReportObject.getIs_change_product_title()), "isBeauty", finderFeedReportObject.getIsBeauty()), "isDurationCut", (finderFeedReportObject.getVideoRecordTime() <= finderFeedReportObject.getVideoCropTime() || finderFeedReportObject.getVideoCropTime() <= 0) ? 0 : 1);
        try {
            jSONObjectZ.put("originDuration", finderFeedReportObject.getVideoRecordTime());
        } catch (Exception unused) {
        }
        try {
            jSONObjectZ.put("targetDuration", finderFeedReportObject.getVideoCropTime());
        } catch (Exception unused2) {
        }
        JSONObject jSONObjectZ2 = z(z(z(jSONObjectZ, "addEditMusic", !kotlin.jvm.internal.o.b(finderFeedReportObject.getVideoMusicId(), "0") ? 1 : 0), "hasEmojiSticky", finderFeedReportObject.getVideoEmojiCount() > 0 ? 1 : 0), "hasTextSticky", finderFeedReportObject.getVideoWordingCount() > 0 ? 1 : 0);
        if (finderFeedReportObject.getRecommend_lbs_position() >= 0) {
            jSONObjectZ2 = z(jSONObjectZ2, "recommend_lbs_position", finderFeedReportObject.getRecommend_lbs_position());
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostReportLogic", "[getEditInfo] editInfo: " + jSONObjectZ2, null);
        String string = jSONObjectZ2.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderPostStruct.D = finderPostStruct.b("EditInfo", wk5.i0.r(string, ",", ";", false), true);
        finderPostStruct.f54719c0 = finderPostStruct.b("ForwardingAppId", finderFeedReportObject.getForwardingAppId(), true);
        finderPostStruct.f54721d0 = finderPostStruct.b("ActivityID", finderFeedReportObject.getTopicActivityId(), true);
        finderPostStruct.f54723e0 = finderFeedReportObject.getTopicActivityType();
        finderPostStruct.f54753t0 = finderFeedReportObject.getBusinessType();
        String string2 = z(z(z(z(z(null, "IsMultiShot", finderFeedReportObject.getIsMultiShot()), "MultiShotChangeCnt", finderFeedReportObject.getMultiShotChangeCnt()), "MultiShotClickCnt", finderFeedReportObject.getMultiShotClickCnt()), "MultiShotSuccessCnt", finderFeedReportObject.getMultiShotSuccessCnt()), "MultiShotVideoCnt", finderFeedReportObject.getMultiShotVideoCnt()).toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        finderPostStruct.f54716J = finderPostStruct.b("RecordInfo", wk5.i0.r(string2, ",", ";", false), true);
        finderPostStruct.K = finderFeedReportObject.getVideoSubType();
        finderPostStruct.L = finderPostStruct.b("PostId", finderFeedReportObject.getPostId(), true);
        finderPostStruct.M = finderPostStruct.b("EditId", finderFeedReportObject.getEditId(), true);
        finderPostStruct.R = finderPostStruct.b("ClickId", finderFeedReportObject.getClickId(), true);
        finderPostStruct.O = finderFeedReportObject.getRemuxType();
        finderPostStruct.W = finderFeedReportObject.getMusicType();
        finderPostStruct.Y = finderPostStruct.b("FollowSoundTrackId", finderFeedReportObject.getFollowSoundTrackId(), true);
        finderPostStruct.X = finderFeedReportObject.getSoundTrackType();
        finderPostStruct.f54729h0 = finderPostStruct.b("MusicFeedid", finderFeedReportObject.getMusicFeedId(), true);
        finderPostStruct.f54763y0 = finderFeedReportObject.getCommentScene();
        String tempateInfo = finderFeedReportObject.getTempateInfo();
        if (!(tempateInfo == null || tempateInfo.length() == 0)) {
            finderPostStruct.Z = finderPostStruct.b("TemplateInfo", finderFeedReportObject.getTempateInfo(), true);
        }
        String svrEntryExtInfo = finderFeedReportObject.getSvrEntryExtInfo();
        if (!(svrEntryExtInfo == null || svrEntryExtInfo.length() == 0)) {
            finderPostStruct.f54751s0 = finderPostStruct.b("svrEntryExtInfo", finderFeedReportObject.getSvrEntryExtInfo(), true);
        }
        String originalPostInfo = finderFeedReportObject.getOriginalPostInfo();
        if (!(originalPostInfo == null || originalPostInfo.length() == 0)) {
            finderPostStruct.f54749r0 = finderPostStruct.b("originalPostInfo", finderFeedReportObject.getOriginalPostInfo(), true);
        }
        finderPostStruct.f54745p0 = finderFeedReportObject.getParentEnterScene();
        finderPostStruct.f54755u0 = finderFeedReportObject.getChildEnterScene();
        finderPostStruct.D0 = finderFeedReportObject.getSourceEnterScene();
        finderPostStruct.f54759w0 = finderPostStruct.b("MJPublisherSessionID", finderFeedReportObject.getMjPublisherSessionID(), true);
        l34 mjPublisherInfo = finderFeedReportObject.getMjPublisherInfo();
        if (mjPublisherInfo != null) {
            finderPostStruct.B0 = finderPostStruct.b("mjPublisherExportScene", String.valueOf(mjPublisherInfo.getInteger(8)), true);
        }
        finderPostStruct.f54733j0 = finderPostStruct.b(ExifInterface.TAG_COLOR_SPACE, finderFeedReportObject.getOriginColorSpace(), true);
        if (finderItem == null || (selectLocation = finderItem.getLocation()) == null) {
            selectLocation = finderFeedReportObject.getSelectLocation();
        }
        if (selectLocation != null) {
            String string3 = selectLocation.getString(2);
            String string4 = selectLocation.getString(3);
            if (!x8.N0(string3, string4)) {
                string3 = com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.el5, string3, string4);
            } else if (x8.K0(string3)) {
                string3 = !x8.K0(string4) ? string4 : "";
            }
            finderPostStruct.N = finderPostStruct.b("LbsInfo", string3, true);
        }
        finderPostStruct.f54731i0 = finderPostStruct.b("active_info", finderFeedReportObject.getActiveInfo(), true);
        if ((finderItem != null ? finderItem.field_postinfo : null) != null) {
            String string5 = finderItem.field_postinfo.getString(14);
            try {
                String str3 = finderPostStruct.f54731i0;
                if (str3 == null || str3.length() == 0) {
                    jSONObject = new JSONObject();
                } else {
                    String str4 = finderPostStruct.f54731i0;
                    kotlin.jvm.internal.o.f(str4, "getActive_info(...)");
                    jSONObject = new JSONObject(wk5.i0.r(str4, ";", ",", false));
                }
                JSONObject jSONObject2 = jSONObject;
                try {
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e16);
                }
                JSONObject jSONObject3 = jSONObject2.has("ActiveId_utf_kv") ? jSONObject2.getJSONObject("ActiveId_utf_kv") : null;
                if (jSONObject3 == null) {
                    jSONObject3 = new JSONObject();
                    jSONObject2.put("ActiveId_utf_kv", jSONObject3);
                }
                jSONObject3.put("vst_id", string5);
                String string6 = jSONObject2.toString();
                kotlin.jvm.internal.o.f(string6, "toString(...)");
                finderPostStruct.f54731i0 = finderPostStruct.b("active_info", wk5.i0.r(string6, ",", ";", false), true);
            } catch (JSONException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderPostReportLogic", "JSONException %s", e17.getMessage());
            }
        }
        finderPostStruct.E0 = finderPostStruct.b("music_report_info", finderFeedReportObject.getMusicReportInfo(), true);
        JSONObject jSONObject4 = new JSONObject();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedList<vh2> loadingInfoList = finderFeedReportObject.getLoadingInfoList();
        kotlin.jvm.internal.o.f(loadingInfoList, "getLoadingInfoList(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : loadingInfoList) {
            vh2 vh2Var = (vh2) obj;
            kotlin.jvm.internal.o.d(vh2Var);
            if (vh2Var.getLong(4) - vh2Var.getLong(3) >= 0) {
                arrayList.add(obj);
            }
        }
        int iIntValue = ((Number) ((o32.g) ((oh5.n) c70.I).getValue()).p()).intValue();
        int iIntValue2 = ((Number) ((o32.g) ((oh5.n) c70.H).getValue()).p()).intValue();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            vh2 vh2Var2 = (vh2) it.next();
            kotlin.jvm.internal.o.d(vh2Var2);
            String string7 = vh2Var2.getString(0);
            Iterator it5 = it;
            String str5 = str;
            String strB = hk2.a.b(string7 == null ? str5 : string7, vh2Var2.getString(1));
            Integer num = (Integer) linkedHashMap.get(strB);
            int iIntValue3 = num != null ? num.intValue() : 0;
            if (iIntValue3 < iIntValue2) {
                arrayList2.add(vh2Var2);
                linkedHashMap.put(strB, Integer.valueOf(iIntValue3 + 1));
            }
            it = it5;
            str = str5;
        }
        String str6 = str;
        int size = arrayList2.size();
        Collection<vh2> collectionSubList = arrayList2;
        if (size > iIntValue) {
            collectionSubList = arrayList2.subList(0, iIntValue);
        }
        for (vh2 vh2Var3 : collectionSubList) {
            try {
                Result.Companion companion = Result.INSTANCE;
                kotlin.jvm.internal.o.g(vh2Var3, "<this>");
                String string8 = vh2Var3.getString(0);
                if (string8 == null) {
                    string8 = str6;
                }
                String strB2 = hk2.a.b(hk2.a.b(string8, vh2Var3.getString(1)), vh2Var3.getString(2));
                String string9 = vh2Var3.getString(2);
                if (!(string9 == null || string9.length() == 0)) {
                    strB2 = hk2.a.b(strB2, String.valueOf(vh2Var3.getLong(3)));
                }
                Result.m311constructorimpl(jSONObject4.put(strB2, hk2.a.c(vh2Var3)));
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
        }
        String string10 = jSONObject4.toString();
        kotlin.jvm.internal.o.f(string10, "toString(...)");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostReportLogic", "[genPostLoadingInfo] result:" + string10 + " totalMaxSize:" + iIntValue + " moduleMaxSize:" + iIntValue2, null);
        finderPostStruct.F0 = finderPostStruct.b("post_loading_info", wk5.i0.r(string10, ",", ";", false), true);
        if (finderPostStruct.f54722e == 34) {
            finderPostStruct.I0 = finderFeedReportObject.getSourcePosition();
            finderFeedReportObject.getEnterScene();
        }
        if (finderItem != null) {
            z17 = false;
            finderPostStruct.A = finderPostStruct.b("Tag", wk5.i0.r(f3.f230312r.a(finderItem), ",", ";", false), true);
            LinkedList<q04> mediaList = finderItem.getMediaList();
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(mediaList, 10));
            String str7 = str6;
            int i18 = 0;
            for (q04 q04Var : mediaList) {
                str7 = str7 + q04Var.getInteger(2) + ';' + q04Var.getInteger(3) + '#';
                i18 = !x8.K0(q04Var.getString(16)) ? 1 : 0;
                arrayList3.add(oh5.f0.f319900a);
            }
            finderPostStruct.f54752t = finderPostStruct.b("ExtInfo", str7, true);
            finderPostStruct.E = i18;
            finderPostStruct.U = f230402a.l(finderItem);
            if (finderItem.isLongVideo()) {
                finderPostStruct.S = finderPostStruct.b("LongVideoId", ah0.v.t(finderItem.getId()), true);
                finderPostStruct.T = ((q04) ph5.n0.X(finderItem.getMediaList())) != null ? r0.getInteger(3) : 0;
                finderPostStruct.V = finderPostStruct.U;
            }
            FinderObjectDesc objectDesc = finderItem.getFeedObject().getObjectDesc();
            finderPostStruct.G0 = (objectDesc == null || (mediaExtra = objectDesc.getMediaExtra()) == null) ? 0L : mediaExtra.getIs_realshoot();
        } else {
            z17 = false;
        }
        String clientKvReportInfo = finderFeedReportObject.getClientKvReportInfo();
        if (clientKvReportInfo != null) {
            if (clientKvReportInfo.length() == 0) {
                z17 = true;
            }
            if (!z17) {
                try {
                    finderPostStruct.f54735k0 = finderPostStruct.b("vst_id", new JSONObject(clientKvReportInfo).optString("vstId"), true);
                } catch (Exception e18) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderPostReportLogic", e18.getMessage(), null);
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostReportLogic", "[fillCommonInfo] fileSize:" + finderPostStruct.U + " musicReportInfo:" + finderFeedReportObject.getMusicReportInfo(), null);
    }

    public final void f(RecordMediaReportInfo reportInfo) {
        kotlin.jvm.internal.o.g(reportInfo, "reportInfo");
        Long l16 = (Long) reportInfo.b("KEY_ORIGIN_MEDIA_DURATION_MS_LONG", 0L);
        Long l17 = (Long) reportInfo.b("KEY_VIDEO_CROP_DURATION_MS_INT", 0L);
        Integer num = (Integer) reportInfo.b("KEY_ADD_EMOJI_COUNT_INT", 0);
        Integer num2 = (Integer) reportInfo.b("KEY_ADD_TEXT_COUNT_INT", 0);
        StringBuilder sb6 = new StringBuilder("[finishEdit] originTimeMs:");
        sb6.append(l16);
        sb6.append(" cropTimeMs:");
        sb6.append(l17);
        sb6.append(" emojiCount:");
        sb6.append(num);
        sb6.append(" textCount:");
        sb6.append(num2);
        sb6.append(" videoSource:");
        FinderFeedReportObject finderFeedReportObject = f230403b;
        sb6.append(finderFeedReportObject != null ? Integer.valueOf(finderFeedReportObject.getVideoSource()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostReportLogic", sb6.toString(), null);
        FinderFeedReportObject finderFeedReportObject2 = f230403b;
        if (finderFeedReportObject2 != null) {
            kotlin.jvm.internal.o.d(l16);
            finderFeedReportObject2.setVideoRecordTime(l16.longValue());
            kotlin.jvm.internal.o.d(l17);
            finderFeedReportObject2.setVideoCropTime(l17.longValue());
            finderFeedReportObject2.setVideoMusicId((String) reportInfo.b("KEY_MUSIC_ID_STRING", ""));
            finderFeedReportObject2.setLikeMusicFeedId((String) reportInfo.b("KEY_MUSIC_LIKE_FINDER_FEED_ID_STRING", ""));
            Object objB = reportInfo.b("KEY_SEARCH_MUSIC_INT", 0);
            kotlin.jvm.internal.o.f(objB, "getReportValue(...)");
            finderFeedReportObject2.setVideoMusicSearch(((Number) objB).intValue());
            Object objB2 = reportInfo.b("KEY_MUSIC_INDEX_INT", 0);
            kotlin.jvm.internal.o.f(objB2, "getReportValue(...)");
            finderFeedReportObject2.setVideoMusicIndex(((Number) objB2).intValue());
            kotlin.jvm.internal.o.d(num);
            finderFeedReportObject2.setVideoEmojiCount(num.intValue());
            kotlin.jvm.internal.o.d(num2);
            finderFeedReportObject2.setVideoWordingCount(num2.intValue());
            Object objB3 = reportInfo.b("KEY_ENTER_EDIT_PAGE_TIME_MS_LONG", 0L);
            kotlin.jvm.internal.o.f(objB3, "getReportValue(...)");
            finderFeedReportObject2.setEnterVideoEditTime(((Number) objB3).longValue());
            Object objB4 = reportInfo.b("KEY_VIDEO_SUB_TYPE_INT", 0);
            kotlin.jvm.internal.o.f(objB4, "getReportValue(...)");
            finderFeedReportObject2.setVideoSubType(((Number) objB4).intValue());
            finderFeedReportObject2.setPostId((String) reportInfo.b("KEY_MULTI_MEDIA_POST_ID_STRING", ""));
            finderFeedReportObject2.setEditId((String) reportInfo.b("KEY_MULTI_MEDIA_EDIT_ID_STRING", ""));
            Object objB5 = reportInfo.b("KEY_IS_SUB_RECORD_BOOLEAN", Boolean.FALSE);
            kotlin.jvm.internal.o.f(objB5, "getReportValue(...)");
            finderFeedReportObject2.setIsMultiShot(((Boolean) objB5).booleanValue() ? 1 : 0);
            Object objB6 = reportInfo.b("KEY_CHANGE_SUB_RECORD_TAB_INT", 0);
            kotlin.jvm.internal.o.f(objB6, "getReportValue(...)");
            finderFeedReportObject2.setMultiShotChangeCnt(((Number) objB6).intValue());
            Object objB7 = reportInfo.b("KEY_SUB_VIDEO_RECORD_CLICK_INT", 0);
            kotlin.jvm.internal.o.f(objB7, "getReportValue(...)");
            finderFeedReportObject2.setMultiShotClickCnt(((Number) objB7).intValue());
            Object objB8 = reportInfo.b("KEY_SUB_VIDEO_RECORD_SUCCESS_INT", 0);
            kotlin.jvm.internal.o.f(objB8, "getReportValue(...)");
            finderFeedReportObject2.setMultiShotSuccessCnt(((Number) objB8).intValue());
            Object objB9 = reportInfo.b("KEY_SUB_VIDEO_NUM_INT", 0);
            kotlin.jvm.internal.o.f(objB9, "getReportValue(...)");
            finderFeedReportObject2.setMultiShotVideoCnt(((Number) objB9).intValue());
            if (finderFeedReportObject2.getVideoSource() == 0) {
                finderFeedReportObject2.setVideoSource(1);
            }
            finderFeedReportObject2.getVideoMusicId();
            finderFeedReportObject2.getLikeMusicFeedId();
            finderFeedReportObject2.getVideoSource();
        }
    }

    public final void g(RecordMediaReportInfo reportInfo) {
        kotlin.jvm.internal.o.g(reportInfo, "reportInfo");
        Long l16 = (Long) reportInfo.b("KEY_ORIGIN_MEDIA_DURATION_MS_LONG", 0L);
        Long l17 = (Long) reportInfo.b("KEY_VIDEO_CROP_DURATION_MS_INT", 0L);
        Integer num = (Integer) reportInfo.b("KEY_ADD_EMOJI_COUNT_INT", 0);
        Integer num2 = (Integer) reportInfo.b("KEY_ADD_TEXT_COUNT_INT", 0);
        Integer num3 = (Integer) reportInfo.b("KEY_MEDIA_SOURCE_INT", 0);
        StringBuilder sb6 = new StringBuilder("[finishTakePhoto] originTimeMs:");
        sb6.append(l16);
        sb6.append(" cropTimeMs:");
        sb6.append(l17);
        sb6.append(" emojiCount:");
        sb6.append(num);
        sb6.append(" textCount:");
        sb6.append(num2);
        sb6.append(" mediaSource:");
        sb6.append(num3);
        sb6.append(" videoSource:");
        FinderFeedReportObject finderFeedReportObject = f230403b;
        sb6.append(finderFeedReportObject != null ? Integer.valueOf(finderFeedReportObject.getVideoSource()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostReportLogic", sb6.toString(), null);
        FinderFeedReportObject finderFeedReportObject2 = f230403b;
        if (finderFeedReportObject2 != null) {
            kotlin.jvm.internal.o.d(l16);
            finderFeedReportObject2.setVideoRecordTime(l16.longValue());
            kotlin.jvm.internal.o.d(l17);
            finderFeedReportObject2.setVideoCropTime(l17.longValue());
            Boolean bool = Boolean.FALSE;
            Object objB = reportInfo.b("KEY_RECORD_IS_BEAUTIFY", bool);
            kotlin.jvm.internal.o.f(objB, "getReportValue(...)");
            finderFeedReportObject2.setIsBeauty(((Boolean) objB).booleanValue() ? 1 : 0);
            finderFeedReportObject2.setVideoSource(((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).Pa(reportInfo));
            finderFeedReportObject2.setVideoMusicId((String) reportInfo.b("KEY_MUSIC_ID_STRING", ""));
            finderFeedReportObject2.setLikeMusicFeedId((String) reportInfo.b("KEY_MUSIC_LIKE_FINDER_FEED_ID_STRING", ""));
            Object objB2 = reportInfo.b("KEY_SEARCH_MUSIC_INT", 0);
            kotlin.jvm.internal.o.f(objB2, "getReportValue(...)");
            finderFeedReportObject2.setVideoMusicSearch(((Number) objB2).intValue());
            Object objB3 = reportInfo.b("KEY_MUSIC_INDEX_INT", 0);
            kotlin.jvm.internal.o.f(objB3, "getReportValue(...)");
            finderFeedReportObject2.setVideoMusicIndex(((Number) objB3).intValue());
            kotlin.jvm.internal.o.d(num);
            finderFeedReportObject2.setVideoEmojiCount(num.intValue());
            kotlin.jvm.internal.o.d(num2);
            finderFeedReportObject2.setVideoWordingCount(num2.intValue());
            Object objB4 = reportInfo.b("KEY_ENTER_EDIT_PAGE_TIME_MS_LONG", 0L);
            kotlin.jvm.internal.o.f(objB4, "getReportValue(...)");
            finderFeedReportObject2.setEnterVideoEditTime(((Number) objB4).longValue());
            Object objB5 = reportInfo.b("KEY_ENTER_TIME_MS_LONG", 0L);
            kotlin.jvm.internal.o.f(objB5, "getReportValue(...)");
            finderFeedReportObject2.setEnterTakePhotoTime(((Number) objB5).longValue());
            Object objB6 = reportInfo.b("KEY_IS_SUB_RECORD_BOOLEAN", bool);
            kotlin.jvm.internal.o.f(objB6, "getReportValue(...)");
            finderFeedReportObject2.setIsMultiShot(((Boolean) objB6).booleanValue() ? 1 : 0);
            Object objB7 = reportInfo.b("KEY_CHANGE_SUB_RECORD_TAB_INT", 0);
            kotlin.jvm.internal.o.f(objB7, "getReportValue(...)");
            finderFeedReportObject2.setMultiShotChangeCnt(((Number) objB7).intValue());
            Object objB8 = reportInfo.b("KEY_SUB_VIDEO_RECORD_CLICK_INT", 0);
            kotlin.jvm.internal.o.f(objB8, "getReportValue(...)");
            finderFeedReportObject2.setMultiShotClickCnt(((Number) objB8).intValue());
            Object objB9 = reportInfo.b("KEY_SUB_VIDEO_RECORD_SUCCESS_INT", 0);
            kotlin.jvm.internal.o.f(objB9, "getReportValue(...)");
            finderFeedReportObject2.setMultiShotSuccessCnt(((Number) objB9).intValue());
            Object objB10 = reportInfo.b("KEY_SUB_VIDEO_NUM_INT", 0);
            kotlin.jvm.internal.o.f(objB10, "getReportValue(...)");
            finderFeedReportObject2.setMultiShotVideoCnt(((Number) objB10).intValue());
            finderFeedReportObject2.getVideoMusicId();
            finderFeedReportObject2.getLikeMusicFeedId();
            finderFeedReportObject2.getVideoSource();
        }
    }

    public final String h(String str, String str2, String str3) {
        if (!(str2 == null || str2.length() == 0)) {
            str = str2 + '_' + str;
        }
        if (str3 == null || str3.length() == 0) {
            return str;
        }
        return str + '_' + str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.protocal.protobuf.FinderFeedReportObject i(android.content.Context r4, int r5, boolean r6) {
        /*
            r3 = this;
            com.tencent.mm.protocal.protobuf.FinderFeedReportObject r0 = new com.tencent.mm.protocal.protobuf.FinderFeedReportObject
            r0.<init>()
            r0.setEnterScene(r5)
            r0.setDraft(r6)
            if (r4 == 0) goto L33
            boolean r5 = r4 instanceof com.tencent.mm.ui.MMFragmentActivity
            r6 = 0
            if (r5 == 0) goto L23
            androidx.appcompat.app.AppCompatActivity r4 = (androidx.appcompat.app.AppCompatActivity) r4
            d05.z r5 = d05.z.f207384a
            d05.v r4 = r5.a(r4)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.jz> r5 = com.tencent.mm.plugin.finder.viewmodel.component.jz.class
            androidx.lifecycle.c1 r4 = r4.a(r5)
            com.tencent.mm.plugin.finder.viewmodel.component.jz r4 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r4
            goto L24
        L23:
            r4 = r6
        L24:
            if (r4 == 0) goto L2c
            int r4 = r4.f126830m
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
        L2c:
            if (r6 == 0) goto L33
            int r4 = r6.intValue()
            goto L34
        L33:
            r4 = 0
        L34:
            r0.setCommentScene(r4)
            long r4 = nt0.kc.c()
            java.lang.String r6 = nt0.w1.s()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "finder_upload_"
            r1.<init>(r2)
            r1.append(r4)
            r4 = 95
            r1.append(r4)
            r1.append(r6)
            java.lang.String r4 = r1.toString()
            r0.setTraceKey(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.k2.i(android.content.Context, int, boolean):com.tencent.mm.protocal.protobuf.FinderFeedReportObject");
    }

    public final Map j(FinderFeedReportObject finderFeedReportObject) throws Resources.NotFoundException {
        oh5.l[] lVarArr = new oh5.l[27];
        lVarArr[0] = new oh5.l("EnterScene", String.valueOf(finderFeedReportObject.getEnterScene()));
        lVarArr[1] = new oh5.l("VideoSource", String.valueOf(finderFeedReportObject.getVideoSource()));
        lVarArr[2] = new oh5.l("parentEnterScene", String.valueOf(finderFeedReportObject.getParentEnterScene()));
        lVarArr[3] = new oh5.l("ExitUI", String.valueOf(finderFeedReportObject.getExitPageId()));
        lVarArr[4] = new oh5.l("VideoEmoji", String.valueOf(finderFeedReportObject.getVideoEmojiCount()));
        lVarArr[5] = new oh5.l("VideoText", String.valueOf(finderFeedReportObject.getVideoWordingCount()));
        String videoMusicId = finderFeedReportObject.getVideoMusicId();
        if (videoMusicId == null) {
            videoMusicId = "";
        }
        lVarArr[6] = new oh5.l("VideoMusicId", videoMusicId);
        lVarArr[7] = new oh5.l("VideoMusicIndex", String.valueOf(finderFeedReportObject.getVideoMusicIndex()));
        lVarArr[8] = new oh5.l("IsSearchMusic", String.valueOf(finderFeedReportObject.getVideoMusicSearch()));
        lVarArr[9] = new oh5.l("VideoType", String.valueOf(finderFeedReportObject.getVideoPostType()));
        lVarArr[10] = new oh5.l("HasWording", String.valueOf(finderFeedReportObject.getExistDesc()));
        lVarArr[11] = new oh5.l("WordingCount", String.valueOf(finderFeedReportObject.getDescCount()));
        lVarArr[12] = new oh5.l("LbsFlag", String.valueOf(finderFeedReportObject.getLbsFlag()));
        lVarArr[13] = new oh5.l("EditDraftFlag", String.valueOf(finderFeedReportObject.getDraft()));
        lVarArr[14] = new oh5.l("MentionUsercnt", String.valueOf(finderFeedReportObject.getMentionCount()));
        lVarArr[15] = new oh5.l("ClickMentionCnt", String.valueOf(finderFeedReportObject.getClickMentionCount()));
        lVarArr[16] = new oh5.l("MentionCnt", String.valueOf(finderFeedReportObject.getMentionCount()));
        lVarArr[17] = new oh5.l("MentionRepeatCnt", String.valueOf(finderFeedReportObject.getMentionRepeatCount()));
        lVarArr[18] = new oh5.l("VideoSubType", String.valueOf(finderFeedReportObject.getVideoSubType()));
        lVarArr[19] = new oh5.l("MusicType", String.valueOf(finderFeedReportObject.getMusicType()));
        lVarArr[20] = new oh5.l("SoundTrackType", String.valueOf(finderFeedReportObject.getSoundTrackType()));
        String followSoundTrackId = finderFeedReportObject.getFollowSoundTrackId();
        if (followSoundTrackId == null) {
            followSoundTrackId = "";
        }
        lVarArr[21] = new oh5.l("FollowSoundTrackId", followSoundTrackId);
        String topicActivityId = finderFeedReportObject.getTopicActivityId();
        if (topicActivityId == null) {
            topicActivityId = "";
        }
        lVarArr[22] = new oh5.l("ActivityID", topicActivityId);
        lVarArr[23] = new oh5.l("ActivityType", String.valueOf(finderFeedReportObject.getTopicActivityType()));
        lVarArr[24] = new oh5.l("videoDuration", String.valueOf(r(finderFeedReportObject)));
        lVarArr[25] = new oh5.l("child_enterscene", String.valueOf(finderFeedReportObject.getChildEnterScene()));
        String tempateInfo = finderFeedReportObject.getTempateInfo();
        if (tempateInfo == null) {
            tempateInfo = "";
        }
        lVarArr[26] = new oh5.l("TemplateInfo", tempateInfo);
        Map mapC = kotlin.jvm.internal.m0.c(ph5.c1.j(lVarArr));
        a72 selectLocation = finderFeedReportObject.getSelectLocation();
        if (selectLocation != null) {
            String string = selectLocation.getString(2);
            String string2 = selectLocation.getString(3);
            if (!x8.N0(string, string2)) {
                string = com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.el5, string, string2);
            } else if (x8.K0(string)) {
                string = !x8.K0(string2) ? string2 : "";
            }
            if (string == null) {
                string = "";
            }
            mapC.put("LbsInfo", string);
        }
        l34 mjPublisherInfo = finderFeedReportObject.getMjPublisherInfo();
        if (mjPublisherInfo != null) {
            String string3 = mjPublisherInfo.getString(1);
            if (string3 == null) {
                string3 = "";
            }
            mapC.put("sourceFeedId", string3);
            String string4 = mjPublisherInfo.getString(2);
            if (string4 == null) {
                string4 = "";
            }
            mapC.put("sourceSongId", string4);
            String string5 = mjPublisherInfo.getString(3);
            if (string5 == null) {
                string5 = "";
            }
            mapC.put("followFeedTemplateId", string5);
            String string6 = mjPublisherInfo.getString(4);
            if (string6 == null) {
                string6 = "";
            }
            mapC.put("TemplateID", string6);
            String string7 = mjPublisherInfo.getString(5);
            mapC.put("TemplateTabID", string7 != null ? string7 : "");
            mapC.put("TemplatePosition", String.valueOf(mjPublisherInfo.getInteger(6)));
            mapC.put("TemplateType", String.valueOf(mjPublisherInfo.getInteger(12)));
            mapC.put("ExportScene", String.valueOf(mjPublisherInfo.getInteger(8)));
            mapC.put("IsSCAssetGenerate", mjPublisherInfo.getBoolean(10) ? "1" : "0");
            mapC.put("CreationPageID", String.valueOf(mjPublisherInfo.getInteger(11)));
            mapC.put("TemplateIsFavorite", mjPublisherInfo.getBoolean(13) ? "1" : "0");
            mapC.put("TemplateIsAIGC", mjPublisherInfo.getBoolean(14) ? "1" : "0");
        }
        return mapC;
    }

    public final Map k(FinderFeedReportObject finderFeedReportObject) {
        oh5.l[] lVarArr = new oh5.l[4];
        lVarArr[0] = new oh5.l("video_duration", Long.valueOf(r(finderFeedReportObject)));
        lVarArr[1] = new oh5.l("video_source", Integer.valueOf(finderFeedReportObject.getVideoSource()));
        lVarArr[2] = new oh5.l("enter_scene", Integer.valueOf(finderFeedReportObject.getEnterScene()));
        String mjPublisherSessionID = finderFeedReportObject.getMjPublisherSessionID();
        if (mjPublisherSessionID == null) {
            mjPublisherSessionID = "";
        }
        lVarArr[3] = new oh5.l("mj_publisher_session_id", mjPublisherSessionID);
        Map mapC = kotlin.jvm.internal.m0.c(ph5.c1.j(lVarArr));
        l34 mjPublisherInfo = finderFeedReportObject.getMjPublisherInfo();
        if (mjPublisherInfo != null) {
            String string = mjPublisherInfo.getString(1);
            if (string == null) {
                string = "";
            }
            mapC.put("source_feed_id", string);
            String string2 = mjPublisherInfo.getString(2);
            if (string2 == null) {
                string2 = "";
            }
            mapC.put("source_song_id", string2);
            String string3 = mjPublisherInfo.getString(3);
            if (string3 == null) {
                string3 = "";
            }
            mapC.put("follow_feed_template_id", string3);
            String string4 = mjPublisherInfo.getString(4);
            if (string4 == null) {
                string4 = "";
            }
            mapC.put("template_id", string4);
            String string5 = mjPublisherInfo.getString(5);
            if (string5 == null) {
                string5 = "";
            }
            mapC.put("template_tab_id", string5);
            mapC.put("template_position", Integer.valueOf(mjPublisherInfo.getInteger(6)));
            String string6 = mjPublisherInfo.getString(7);
            mapC.put("template_session_buffer", string6 != null ? string6 : "");
            mapC.put("template_type", Integer.valueOf(mjPublisherInfo.getInteger(12)));
            mapC.put("template_is_favorite", Boolean.valueOf(mjPublisherInfo.getBoolean(13)));
            mapC.put("template_is_aigc", Boolean.valueOf(mjPublisherInfo.getBoolean(14)));
            mapC.put("export_scene", Integer.valueOf(mjPublisherInfo.getInteger(8)));
            mapC.put("is_sc_asset_generate", Boolean.valueOf(mjPublisherInfo.getBoolean(10)));
            mapC.put("creation_page_id", Integer.valueOf(mjPublisherInfo.getInteger(11)));
        }
        return mapC;
    }

    public final long l(FinderItem finderItem) {
        LinkedList<q04> mediaList;
        LinkedList linkedList;
        wa6 wa6Var;
        long j16 = 0;
        if (finderItem != null && (mediaList = finderItem.getMediaList()) != null) {
            for (q04 q04Var : mediaList) {
                int integer = q04Var.getInteger(7);
                if (integer == 0) {
                    c40 c40Var = (c40) q04Var.getCustom(21);
                    integer = (int) com.tencent.mm.vfs.w6.l((c40Var == null || (linkedList = c40Var.f396126d) == null || (wa6Var = (wa6) ph5.n0.X(linkedList)) == null) ? null : wa6Var.f413244d);
                }
                j16 += integer;
            }
        }
        return j16;
    }

    public final gb2 m(el elVar) {
        gb2 gb2Var = (gb2) f230405d.get(n(elVar));
        if (gb2Var != null) {
            return gb2Var;
        }
        gb2 gb2Var2 = new gb2();
        gb2Var2.set(2, Integer.valueOf(elVar.f239685d));
        return gb2Var2;
    }

    public final String n(el elVar) {
        String flowId;
        FinderFeedReportObject finderFeedReportObject = f230403b;
        if (finderFeedReportObject == null || (flowId = finderFeedReportObject.getFlowId()) == null) {
            flowId = "";
        }
        return flowId + '_' + elVar.f239685d;
    }

    public final String p(FinderFeedReportObject finderFeedReportObject) {
        String flowId = finderFeedReportObject != null ? finderFeedReportObject.getFlowId() : null;
        return flowId == null ? "" : flowId;
    }

    public final w04 q(FinderFeedReportObject finderFeedReportObject, FinderItem finderItem, int i16, String str) {
        LinkedList<q04> mediaList;
        q04 q04Var;
        c40 c40Var;
        LinkedList<q04> mediaList2;
        q04 q04Var2;
        LinkedList<q04> mediaList3;
        w04 w04Var = new w04();
        int size = 0;
        w04Var.set(0, Integer.valueOf(finderFeedReportObject != null ? finderFeedReportObject.getVideoPostType() : 0));
        if (finderItem != null && (mediaList3 = finderItem.getMediaList()) != null) {
            size = mediaList3.size();
        }
        w04Var.set(1, Integer.valueOf(size));
        w04Var.set(2, Long.valueOf(f230402a.l(finderItem)));
        Long lValueOf = null;
        Long lValueOf2 = (finderItem == null || (mediaList2 = finderItem.getMediaList()) == null || (q04Var2 = (q04) ph5.n0.X(mediaList2)) == null) ? null : Long.valueOf(q04Var2.getInteger(3));
        long draftObjectId = 0;
        if ((lValueOf2 != null && lValueOf2.longValue() == 0) || lValueOf2 == null) {
            if (finderItem != null && (mediaList = finderItem.getMediaList()) != null && (q04Var = (q04) ph5.n0.X(mediaList)) != null && (c40Var = (c40) q04Var.getCustom(21)) != null) {
                lValueOf = Long.valueOf(c40Var.f396128f);
            }
            lValueOf2 = lValueOf;
        }
        if (lValueOf2 != null) {
            w04Var.set(3, Long.valueOf(lValueOf2.longValue()));
        }
        long id6 = finderItem != null ? finderItem.getId() : 0L;
        if (id6 != 0) {
            draftObjectId = id6;
        } else if (finderFeedReportObject != null) {
            draftObjectId = finderFeedReportObject.getDraftObjectId();
        }
        w04Var.set(4, ah0.v.t(draftObjectId));
        w04Var.set(5, Integer.valueOf(i16));
        w04Var.set(6, str);
        return w04Var;
    }

    public final long r(FinderFeedReportObject finderFeedReportObject) {
        long videoRecordTime = (finderFeedReportObject.getVideoRecordTime() <= finderFeedReportObject.getVideoCropTime() || finderFeedReportObject.getVideoCropTime() <= 0) ? finderFeedReportObject.getVideoRecordTime() : finderFeedReportObject.getVideoCropTime();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostReportLogic", "[getVideoDurationMs] videoDurationMs=" + videoRecordTime, null);
        return videoRecordTime;
    }

    public final void t(FinderFeedReportObject finderFeedReportObject, String str, String str2, String str3, int i16, long j16) {
        Long l16 = (Long) f230406e.remove(h(str, str2, str3));
        if (l16 == null) {
            l16 = 0L;
        }
        vh2 vh2VarO = o(this, finderFeedReportObject, str, str2, str3, i16, l16.longValue(), null, 64, null);
        if (vh2VarO != null) {
            vh2VarO.set(4, Long.valueOf(j16 > 0 ? j16 : kc.c()));
            s(f230402a, null, null, new i2(finderFeedReportObject, null), 3, null);
        }
    }

    public final void w(FinderFeedReportObject finderFeedReportObject, String str, String str2, String str3, int i16, long j16) {
        vh2 vh2VarO = o(this, finderFeedReportObject, str, str2, str3, i16, 0L, new c2(this), 32, null);
        if (vh2VarO != null) {
            vh2VarO.set(3, Long.valueOf(j16 > 0 ? j16 : kc.c()));
            k2 k2Var = f230402a;
            String strH = k2Var.h(str, str2, str3);
            if (strH.length() > 0) {
                f230406e.put(strH, Long.valueOf(vh2VarO.getLong(3)));
            }
            s(k2Var, null, null, new i2(finderFeedReportObject, null), 3, null);
        }
    }

    public final JSONObject z(JSONObject jSONObject, String str, int i16) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put(str, i16);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
