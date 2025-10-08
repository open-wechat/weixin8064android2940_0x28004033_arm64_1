package pp2;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.ed2;
import wq4.f94;
import wq4.vi2;
import wq4.z05;

/* loaded from: classes9.dex */
public interface f5 extends bv4.m {
    static Object Dd(f5 f5Var, Context context, vi2 vi2Var, di5.l lVar, String str, boolean z16, boolean z17, Continuation continuation, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shareProductToConversation");
        }
        di5.l lVar2 = (i16 & 4) != 0 ? null : lVar;
        String str2 = (i16 & 8) != 0 ? "" : str;
        boolean z18 = (i16 & 16) != 0 ? true : z16;
        boolean z19 = (i16 & 32) != 0 ? true : z17;
        ((dz0.w6) f5Var).getClass();
        Object objA = com.tencent.mm.plugin.finder.assist.r7.f97042a.A(context, vi2Var, lVar2, str2, z18, z19, continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }

    static void Ne(f5 f5Var, String source, gl.s4 s4Var, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delAliasInfo");
        }
        if ((i16 & 2) != 0) {
            s4Var = null;
        }
        dz0.w6 w6Var = (dz0.w6) f5Var;
        w6Var.getClass();
        kotlin.jvm.internal.o.g(source, "source");
        if (s4Var == null || (s4Var instanceof sf2.f4)) {
            ((rd5.t0) rd5.t0.f344539d).p(new dz0.u3(s4Var, source, w6Var));
        }
    }

    static /* synthetic */ com.tencent.mm.modelbase.n1 V4(f5 f5Var, String str, long j16, com.tencent.mm.protobuf.g gVar, int i16, al2 al2Var, int i17, long j17, boolean z16, Integer num, Long l16, int i18, Object obj) {
        if (obj == null) {
            return ((dz0.w6) f5Var).Ba(str, (i18 & 2) != 0 ? 0L : j16, (i18 & 4) != 0 ? null : gVar, (i18 & 8) != 0 ? 0 : i16, al2Var, (i18 & 32) != 0 ? 0 : i17, (i18 & 64) != 0 ? 0L : j17, (i18 & 128) != 0 ? false : z16, (i18 & 256) != 0 ? 0 : num, (i18 & 512) != 0 ? 0L : l16);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cgiNetSceneFinderUserPage");
    }

    static void Y4(f5 f5Var, Activity activity, long j16, String str, String coverUrl, String nickName, String headUrl, long j17, int i16, long j18, String str2, int i17, Object obj) throws JSONException, Resources.NotFoundException {
        boolean z16;
        Window window;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addFinderFeedToMultiTask");
        }
        int i18 = (i17 & 128) != 0 ? 22 : i16;
        long jC = (i17 & 256) != 0 ? 0L : j18;
        ((dz0.w6) f5Var).getClass();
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
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        com.tencent.mm.plugin.finder.megavideo.multitask.h hVar = new com.tencent.mm.plugin.finder.megavideo.multitask.h(context, new com.tencent.mm.plugin.finder.megavideo.multitask.i(activity, null, (activity == null || (window = activity.getWindow()) == null) ? null : window.getDecorView()));
        hVar.y(i18, ((fk2.f3) bv4.n0.c(fk2.f3.class)).je());
        if (jC == 0) {
            jC = kc.c();
        }
        MultiTaskInfo multiTaskInfo = hVar.f13397a;
        if (multiTaskInfo != null) {
            multiTaskInfo.field_id = str2 == null || str2.length() == 0 ? ah0.v.t(j16) : str2;
            multiTaskInfo.E0().set(1, title);
            multiTaskInfo.E0().set(5, headUrl);
            multiTaskInfo.field_data = f94Var.toByteArray();
            z16 = false;
            multiTaskInfo.E0().set(0, nickName);
            multiTaskInfo.E0().set(3, Integer.valueOf((int) j17));
            multiTaskInfo.field_createTime = jC;
        } else {
            z16 = false;
        }
        hVar.l(null, z16);
        int iGa = ((com.tencent.mm.plugin.multitask.p1) ((com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class))).ga(ah0.v.t(j16), 22);
        fk2.p5 p5Var = fk2.p5.f230556a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("feedid", ah0.v.t(j16));
        jSONObject.put("feed_index", iGa + 1);
        jSONObject.put("import_time", jC);
        fk2.p5.e(p5Var, null, "float_feed_import", 1, jSONObject, false, 16, null);
    }

    static boolean ca(f5 f5Var, Activity activity, String str, String str2, m4 m4Var, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkHasRealName");
        }
        if ((i16 & 4) != 0) {
            str2 = null;
        }
        if ((i16 & 8) != 0) {
            m4Var = null;
        }
        ((dz0.w6) f5Var).getClass();
        kotlin.jvm.internal.o.g(activity, "activity");
        int integer = k12.b.f285577e.u1().e().getInteger(17);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "check has realname userFlag %d", Integer.valueOf(integer));
        if ((integer & 1) == 0) {
            return true;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1279L, 35L, 1L);
        String string = activity.getString(R.string.f3k);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            string = String.valueOf(str);
        }
        String str3 = string;
        String string2 = activity.getString(R.string.cno);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            string2 = String.valueOf(str2);
        }
        com.tencent.mm.plugin.finder.assist.q1.f97009a.a(activity, string2, str3, activity.getString(R.string.f3l), activity.getString(R.string.sg), new dz0.s2(activity, m4Var), new dz0.t2(m4Var), null);
        return false;
    }

    static /* synthetic */ Object d5(f5 f5Var, String str, long j16, int i16, Continuation continuation, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cgiFinderUserPage");
        }
        if ((i17 & 2) != 0) {
            j16 = 0;
        }
        long j17 = j16;
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        return ((dz0.w6) f5Var).ya(str, j17, i16, continuation);
    }

    static /* synthetic */ Object f5(f5 f5Var, Context context, z05 z05Var, long j16, long j17, com.tencent.mm.protobuf.g gVar, String str, Continuation continuation, int i16, Object obj) {
        if (obj == null) {
            return ((dz0.w6) f5Var).hc(context, z05Var, (i16 & 4) != 0 ? 0L : j16, (i16 & 8) != 0 ? 0L : j17, (i16 & 16) != 0 ? null : gVar, (i16 & 32) != 0 ? null : str, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: finderPayFullWholeProcess");
    }
}
