package rj2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import b32.s1;
import bv4.n0;
import bv4.w;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SnsPostSyncFinderPostStruct;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.publish.FinderPublishFeatureService$snsPostListener$2$1;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.storage.m30;
import com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo;
import com.tencent.mm.plugin.vlog.model.b0;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.dialog.i1;
import dz0.a7;
import dz0.w6;
import f12.o2;
import fk2.a2;
import fk2.f3;
import fk2.k2;
import fk2.y;
import im2.e0;
import iw1.c0;
import iw1.f0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import jb0.v;
import js0.m0;
import js0.m7;
import m00.k0;
import oe2.o1;
import oe2.p1;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.ia;
import rg0.j1;
import vj2.u;
import wk5.i0;
import wq4.a72;
import wq4.ak2;
import wq4.bb2;
import wq4.eo2;
import wq4.gm6;
import wq4.ir0;
import wq4.jr0;
import wq4.mj;
import wq4.v04;
import wq4.vt2;
import x90.x;
import zj0.h0;
import zj0.l0;

@cv4.b
/* loaded from: classes2.dex */
public final class p extends w implements w00.e {

    /* renamed from: d */
    public final oh5.g f346591d = oh5.h.a(i.f346579d);

    /* renamed from: e */
    public final oh5.g f346592e = oh5.h.a(o.f346590d);

    /* renamed from: f */
    public final oh5.g f346593f = oh5.h.a(new n(this));

    public String Ba() {
        j9 j9Var = j9.f96800a;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j9.f96810k);
        byte[] bytes = String.valueOf(System.currentTimeMillis()).getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        sb6.append(rj.k.g(bytes));
        return sb6.toString();
    }

    public int Ca() {
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f118999e).getValue()).p()).intValue();
        int iIntValue2 = ((Number) ((o32.g) ((oh5.n) a20.f119014f).getValue()).p()).intValue();
        if (!Sa()) {
            iIntValue = iIntValue2;
        }
        m2.j("FinderPublishFeatureService", "[getAlbumMaxVideoDuration] maxDuration:" + iIntValue, null);
        return iIntValue;
    }

    public void Db(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        if (Ta()) {
            intent.putExtra("KEY_FINDER_JUMP_HOT_TAB", true);
            intent.putExtra("KEY_FINDER_IS_NEED_REFRESH_TAB", true);
            intent.putExtra("KEY_TARGET_TAB_TYPE", 4);
        } else {
            intent.putExtra("KEY_FINDER_JUMP_FOLLOW_TAB", true);
        }
        intent.putExtra("KEY_FINDER_JUMP_FROM_POST", true);
        a20 a20Var = a20.f118939a;
        ((o32.g) ((oh5.n) a20.L6).getValue()).j();
    }

    public long Fa() {
        long jT;
        e0 e0Var = e0.f270956a;
        synchronized (m30.f120016i) {
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_FINDER_FINDERITEM_MAXID_LONG_SYNC;
            jT = r2VarD.t(y2Var, 1L);
            j1.u().d().x(y2Var, Long.valueOf(1 + jT));
        }
        return jT;
    }

    public i1 Ia(Context context, String username, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(username, "username");
        i1 i1Var = new i1(context, 1, true);
        if (((w6) ((f5) n0.c(f5.class))).Ie()) {
            View viewInflate = ad.b(context).inflate(R.layout.b96, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.kbf);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.a9m);
            s1 s1VarB = b32.h.f11556a.b(username);
            if (s1VarB != null) {
                x xVar = (x) n0.c(x.class);
                String strG0 = s1VarB.G0();
                ((w90.e) xVar).getClass();
                textView.setText(a0.i(context, strG0));
                p1 p1Var = p1.f319052a;
                fj0.d dVarA = p1Var.a();
                oe2.w wVar = new oe2.w(s1VarB.field_avatarUrl, null, 2, null);
                kotlin.jvm.internal.o.d(imageView);
                o1 o1Var = o1.f319029h;
                dVarA.c(wVar, imageView, p1Var.h(o1Var));
                boolean z16 = b32.d.a(s1VarB, true) != null;
                View viewFindViewById = viewInflate.findViewById(R.id.as3);
                if (viewFindViewById != null) {
                    int i17 = z16 ? 0 : 8;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(i17));
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/publish/FinderPublishFeatureService", "checkPostDialogHeader", "(Lcom/tencent/mm/plugin/finder/api/LocalFinderContact;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/publish/FinderPublishFeatureService", "checkPostDialogHeader", "(Lcom/tencent/mm/plugin/finder/api/LocalFinderContact;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.obh);
                if (textView2 != null) {
                    textView2.setText(z16 ? R.string.f59 : R.string.f58);
                }
                mj mjVarA = b32.d.a(s1VarB, true);
                if (mjVarA != null) {
                    TextView textView3 = (TextView) viewInflate.findViewById(R.id.kbf);
                    if (textView3 != null) {
                        x xVar2 = (x) n0.c(x.class);
                        Context context2 = a3.f181960a;
                        String string = mjVarA.getString(1);
                        ((w90.e) xVar2).getClass();
                        textView3.setText(a0.i(context2, string));
                    }
                    ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.a9m);
                    if (imageView2 != null) {
                        p1Var.a().c(new oe2.w(mjVarA.getString(2), null, 2, null), imageView2, p1Var.h(o1Var));
                    }
                }
                i1Var.r(viewInflate, true);
            }
        }
        ((o2) ((v) n0.c(v.class))).getClass();
        u.n(i16, false);
        return i1Var;
    }

    public String Ka() {
        k2 k2Var = k2.f230402a;
        FinderFeedReportObject finderFeedReportObject = k2.f230403b;
        String postId = finderFeedReportObject != null ? finderFeedReportObject.getPostId() : null;
        return postId == null ? "" : postId;
    }

    public long Ma() {
        long jBa;
        if (Sa()) {
            a20 a20Var = a20.f118939a;
            jBa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Ba(c0.clicfg_finder_post_to_dynamic_bitrate_video_max_size, 943718400L);
        } else {
            a20 a20Var2 = a20.f118939a;
            jBa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Ba(c0.clicfg_finder_post_to_dynamic_bitrate_video_max_size_low, 943718400L);
        }
        m2.j("FinderPublishFeatureService", "[getPostToDynamicBitrateVideoMaxSize] maxSize:" + jBa, null);
        return jBa;
    }

    public String Na(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        String strD = dl2.c0.f214813a.d("FinderObjectDynamicItemKey_SnsPostEntry");
        String string = x8.K0(strD) ? context.getResources().getString(R.string.jdu) : strD == null ? "" : strD;
        kotlin.jvm.internal.o.d(string);
        m2.j("FinderPublishFeatureService", "getSnsPostEntranceTips: text = " + string + ", dynamicWording=" + strD, null);
        return string;
    }

    public int Pa(RecordMediaReportInfo reportInfo) {
        kotlin.jvm.internal.o.g(reportInfo, "reportInfo");
        Integer num = (Integer) reportInfo.b("KEY_MEDIA_SOURCE_INT", 0);
        int i16 = (num == null || num.intValue() != 0) ? (num != null && num.intValue() == 1) ? 2 : 3 : 1;
        m2.j("FinderPublishFeatureService", "[getVideoSource] videoSource:" + i16 + " mediaSource:" + num, null);
        return i16;
    }

    public boolean Ra(s1 s1Var) {
        jr0 jr0Var;
        LinkedList list;
        Object next;
        if (((ad0) ((ia) n0.c(ia.class))).isTeenMode()) {
            return false;
        }
        a20 a20Var = a20.f118939a;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) a20.Z6).getValue()).p()).intValue() == 1;
        if (s1Var != null && (jr0Var = s1Var.field_bindInfoList) != null && (list = jr0Var.getList(0)) != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((ir0) next).getInteger(0) == 5) {
                    break;
                }
            }
            ir0 ir0Var = (ir0) next;
            if (ir0Var != null && ((eo2) ir0Var.getCustom(5)) != null) {
                return true;
            }
        }
        return z16;
    }

    public final boolean Sa() {
        oh5.l lVarFa = ((a7) ((k0) n0.c(k0.class))).fa();
        float fFloatValue = ((Number) lVarFa.f319907d).floatValue();
        float fFloatValue2 = ((Number) lVarFa.f319908e).floatValue();
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119029g).getValue()).p()).intValue();
        int iIntValue2 = ((Number) ((o32.g) ((oh5.n) a20.f119044h).getValue()).p()).intValue();
        boolean z16 = fFloatValue >= ((float) iIntValue) && fFloatValue2 >= ((float) iIntValue2);
        m2.j("FinderPublishFeatureService", "[isNotLowDevice] notLow:" + z16 + "  [cpuScore:" + fFloatValue + ",cpuBenchmark:" + iIntValue + "] [gpuScore:" + fFloatValue2 + ",gpuBenchmark:" + iIntValue2 + ']', null);
        return z16;
    }

    public boolean Ta() {
        ak2 ak2Var = (ak2) k12.b.f285577e.u1().d().getCustom(26);
        LinkedList list = ak2Var != null ? ak2Var.getList(1) : null;
        if (list == null || !list.contains(4)) {
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.L6).getValue()).p()).intValue() == 1) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean aa(boolean r14) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rj2.p.aa(boolean):boolean");
    }

    public void cb(String moduleName, String str, String str2, int i16) {
        kotlin.jvm.internal.o.g(moduleName, "moduleName");
        k2.v(k2.f230402a, moduleName, str, str2, i16, 0L, 16, null);
    }

    public boolean da(long j16) {
        a20 a20Var = a20.f118939a;
        long jLongValue = ((Number) ((o32.g) ((oh5.n) a20.I6).getValue()).p()).longValue();
        boolean z16 = j16 >= jLongValue;
        m2.j("FinderPublishFeatureService", "checkVideoEnableFinderPost: enableShowFinderPost=" + z16 + ", durationMs=" + j16 + ", durationLimit=" + jLongValue, null);
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fa(android.content.Context r17, wq4.vt2 r18, long r19, int r21, android.content.Intent r22, org.json.JSONObject r23, int r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rj2.p.fa(android.content.Context, wq4.vt2, long, int, android.content.Intent, org.json.JSONObject, int, boolean):void");
    }

    public final void ga(Context context, Intent intent, int i16, long j16, bb2 bb2Var, gm6 gm6Var, String str, String str2) throws JSONException {
        vt2 vt2Var = new vt2();
        vt2Var.f412819d = gm6Var.f400051d;
        vt2Var.f412820e = gm6Var.f400052e;
        vt2Var.f412821f = gm6Var.f400053f;
        vt2Var.f412825m = str;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("source_feedid", ah0.v.t(j16));
        jSONObject.put("source_songid", bb2Var != null ? bb2Var.getString(12) : null);
        jSONObject.put("source_audioid", str2);
        jSONObject.put("source_templateid", gm6Var.f400051d);
        jSONObject.put("source_template_type", gm6Var.f400052e);
        ((p) ((w00.e) n0.c(w00.e.class))).fa(context, vt2Var, j16, i16, intent, jSONObject, 0, false);
    }

    public final void hb(Context context, int i16, int i17, String str, String str2, Intent intent, boolean z16) {
        m2.j("FinderPublishFeatureService", "[openCameraOrAlbum] enterScene:" + i16 + " routerFrom:" + i17 + " isOpenCamera:" + z16, null);
        if (intent == null) {
            intent = new Intent();
        }
        if (z16) {
            intent.putExtra("key_finder_post_router", 2);
            if (((m0) ((h0) n0.c(h0.class))).Ca(false)) {
                ((m7) ((l0) n0.c(l0.class))).ya("FinderPersonalProfilePagePostingButton", i16, 0, ((p) ((w00.e) n0.c(w00.e.class))).Ka(), true);
                intent.putExtra("KEY_FINDER_MJ_PUBLISHER_SHOW_MOVIE_COMPOSING_ENTRANCE", true);
            }
        } else {
            intent.putExtra("key_finder_post_router", 3);
        }
        intent.putExtra("key_finder_post_from", i17);
        intent.putExtra("key_finder_post_id", str2);
        intent.putExtra("KEY_FINDER_USERNAME_SELF", str);
        ((j0) n0.c(j0.class)).ae(context, intent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x0066, code lost:
    
        if ((r8 != null ? (wq4.gq0) r8.getCustom(1) : null) == null) goto L85;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[LOOP:1: B:99:0x00ab->B:123:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void lb(wq4.hw0 r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rj2.p.lb(wq4.hw0, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:247:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0350  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ma(android.content.Context r18, rj2.e r19, android.content.Intent r20) {
        /*
            Method dump skipped, instructions count: 910
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rj2.p.ma(android.content.Context, rj2.e, android.content.Intent):void");
    }

    public boolean ob() {
        a20 a20Var = a20.f118939a;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) a20.E6).getValue()).p()).intValue() == 1;
        ((ps0.i) ((fs0.g) n0.c(fs0.g.class))).getClass();
        boolean zA = as0.b.f8844a.a();
        m2.j("FinderPublishFeatureService", "photoToVideo: ret " + z16 + ", deviceSupport " + zA, null);
        return z16 && zA;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        e0 e0Var = e0.f270956a;
        k2 k2Var = k2.f230402a;
        e0Var.a(k2.f230411j);
        ah0.v.V(new im2.r(y.f230691c));
        e0Var.a((vi2.v) ((oh5.n) this.f346591d).getValue());
        e0Var.a(vi2.t.f382381d);
        ((ib0.m) ((jb0.u) n0.c(jb0.u.class))).getClass();
        b0 b0Var = b0.f165476a;
        if (vs4.c.a()) {
            m2.j("MicroMsg.FinderVideoShell", "setup", null);
            b0.f165495t.alive();
        }
        k2.s(k2Var, null, null, new a2(null), 3, null);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        e0 e0Var = e0.f270956a;
        e0Var.r(k2.f230411j);
        ah0.v.V(new im2.a0(y.f230691c));
        e0Var.r((vi2.v) ((oh5.n) this.f346591d).getValue());
        e0Var.r(vi2.t.f382381d);
        ((ib0.m) ((jb0.u) n0.c(jb0.u.class))).getClass();
        b0 b0Var = b0.f165476a;
        m2.j("MicroMsg.FinderVideoShell", "destroy", null);
        b0.f165495t.dead();
    }

    public final void sa(Intent intent, a72 a72Var) {
        intent.putExtra("saveLocation", true);
        intent.putExtra("get_poi_name", a72Var.getString(3));
        intent.putExtra("get_city", a72Var.getString(2));
        intent.putExtra("get_lat", a72Var.getFloat(1));
        intent.putExtra("get_lng", a72Var.getFloat(0));
        intent.putExtra("get_poi_address", a72Var.getString(4));
        intent.putExtra("get_poi_classify_id", a72Var.getString(5));
    }

    public void sb(Context context, String videoPath, String desc, int i16, a72 a72Var, long j16, long j17, vt2 vt2Var, Intent intent, boolean z16) throws JSONException {
        String string;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(intent, "intent");
        if (x8.K0(videoPath)) {
            m2.e("FinderPublishFeatureService", "postSnsOriginVideoDirectly: video path is null", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("postSnsOriginVideoDirectly: videoPath=");
        sb6.append(videoPath);
        sb6.append(", desc=");
        sb6.append(desc);
        sb6.append(" videoSource=");
        sb6.append(i16);
        sb6.append(" location=");
        if (a72Var == null || (string = a72Var.getString(3)) == null) {
            string = "";
        }
        sb6.append(string);
        sb6.append(" videoTemplateInfo=(");
        sb6.append(vt2Var != null ? vt2Var.f412819d : null);
        sb6.append(',');
        sb6.append(vt2Var != null ? vt2Var.f412825m : null);
        sb6.append(')');
        m2.j("FinderPublishFeatureService", sb6.toString(), null);
        ((w6) ((f5) n0.c(f5.class))).Rb(4, 29, 74, intent);
        intent.putExtra("key_finder_post_router", 6);
        intent.putExtra("key_finder_post_from", 20);
        String str = j1.b().j() + '_' + System.currentTimeMillis();
        intent.putExtra("edit_id", str);
        intent.putExtra("post_id", str);
        intent.putExtra("postType", 4);
        intent.putExtra("postMediaList", ph5.c0.d(videoPath));
        intent.putExtra("postTypeList", ph5.c0.d(4));
        intent.putExtra("isLongVideoPost", false);
        intent.putExtra("saveDesc", desc);
        intent.putExtra("KEY_SHOW_FINDER_ACTION_BAR_TITLE", true);
        intent.putExtra("KEY_SNS_SERVER_FEED_ID", j16);
        intent.putExtra("KEY_SNS_LOCAL_FEED_ID", j17);
        if (vt2Var != null) {
            intent.putExtra("KEY_POST_VIDEO_TEMPLATE", vt2Var.toByteArray());
        }
        if (a72Var != null) {
            sa(intent, a72Var);
        }
        if (z16) {
            k2 k2Var = k2.f230402a;
            k2Var.V(k2Var.i(context, 27, false));
        } else {
            k2 k2Var2 = k2.f230402a;
            k2Var2.V(k2Var2.i(context, 16, false));
        }
        k2 k2Var3 = k2.f230402a;
        k2Var3.A(4);
        if (vt2Var != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("template_id", vt2Var.f412819d);
            jSONObject.put("music_id", vt2Var.f412825m);
            String string2 = jSONObject.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            k2Var3.U(i0.r(string2, ",", ";", false));
        }
        ((j0) n0.c(j0.class)).de(context, intent);
        String strYa = ((by1.g) ((f0) n0.c(f0.class))).ya();
        vb(true, j16, strYa == null ? "" : strYa, j17, false, z16);
    }

    public void vb(boolean z16, long j16, String sessionId, long j17, boolean z17, boolean z18) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        m2.j("FinderPublishFeatureService", "reportSnsPostEntrance: isClick=" + z16 + ", snsFeedId=" + ah0.v.t(j16) + ", snsLocalId=" + j17, null);
        if (j16 != 0) {
            SnsPostSyncFinderPostStruct snsPostSyncFinderPostStruct = new SnsPostSyncFinderPostStruct();
            snsPostSyncFinderPostStruct.f57771d = z16 ? 2L : 1L;
            snsPostSyncFinderPostStruct.f57772e = snsPostSyncFinderPostStruct.b("snsfeedid", ah0.v.t(j16), true);
            snsPostSyncFinderPostStruct.f57773f = snsPostSyncFinderPostStruct.b("FinderPublishSessionId", sessionId, true);
            snsPostSyncFinderPostStruct.f57775h = z17 ? 1L : 15L;
            snsPostSyncFinderPostStruct.f57776i = z18 ? 2L : 1L;
            snsPostSyncFinderPostStruct.k();
            ((f3) n0.c(f3.class)).Dg(snsPostSyncFinderPostStruct);
            return;
        }
        com.tencent.mm.sdk.event.d dVar = com.tencent.mm.sdk.event.d.f181880d;
        oh5.g gVar = this.f346593f;
        if (!dVar.b((FinderPublishFeatureService$snsPostListener$2$1) ((oh5.n) gVar).getValue())) {
            ((FinderPublishFeatureService$snsPostListener$2$1) ((oh5.n) gVar).getValue()).alive();
        }
        SnsPostSyncFinderPostStruct snsPostSyncFinderPostStruct2 = new SnsPostSyncFinderPostStruct();
        snsPostSyncFinderPostStruct2.f57771d = z16 ? 2L : 1L;
        snsPostSyncFinderPostStruct2.f57776i = z18 ? 2L : 1L;
        snsPostSyncFinderPostStruct2.f57773f = snsPostSyncFinderPostStruct2.b("FinderPublishSessionId", sessionId, true);
        snsPostSyncFinderPostStruct2.f57775h = z17 ? 1L : 15L;
        ((ArrayList) ((oh5.n) this.f346592e).getValue()).add(new oh5.l(Long.valueOf(j17), snsPostSyncFinderPostStruct2));
    }

    public v04 ya() {
        v04 v04Var = new v04();
        v04Var.set(0, "FinderLocal_" + System.nanoTime());
        return v04Var;
    }
}
