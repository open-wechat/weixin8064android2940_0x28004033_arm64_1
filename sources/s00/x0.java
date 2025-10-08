package s00;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.feature.finder.live.s4;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.feature.finder.live.y3;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveConcertUI;
import com.tencent.mm.plugin.finder.service.l3;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import dz0.na;
import dz0.pa;
import dz0.w6;
import g32.v1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.b8;
import pp2.f5;
import pp2.k9;
import uk2.i3;
import wq4.a02;
import wq4.al2;
import wq4.b21;
import wq4.gx3;
import wq4.h40;
import wq4.rq0;
import wq4.s12;
import wq4.u61;
import wq4.x61;

/* loaded from: classes3.dex */
public interface x0 extends bv4.m {
    static void Ae(x0 x0Var, String source, kotlinx.coroutines.x0 scope, TextView text, List list, String str, boolean z16, boolean z17, boolean z18, boolean z19, int i16, int i17, di5.a aVar, Float f16, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: insertImageSpanToText");
        }
        boolean z26 = (i18 & 256) != 0 ? true : z19;
        int iB = (i18 & 512) != 0 ? is4.a.b(text.getContext(), 16) : i16;
        int iB2 = (i18 & 1024) != 0 ? is4.a.b(text.getContext(), 4) : i17;
        di5.a aVar2 = (i18 & 2048) != 0 ? null : aVar;
        Float fValueOf = (i18 & 4096) != 0 ? Float.valueOf(1.0f) : f16;
        ((v4) x0Var).getClass();
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(str, "str");
        i3.f373753a.z(source, scope, text, list, str, z16, z17, z18, z26, iB, iB2, fValueOf, aVar2);
    }

    static void Ib(x0 x0Var, Context context, h40 ticketInfo, al2 al2Var, String str, String str2, int i16, Object obj) {
        Context contextYa;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: jumpToGetConcertTicket");
        }
        al2 al2VarJ3 = (i16 & 4) != 0 ? null : al2Var;
        String str3 = (i16 & 8) != 0 ? null : str;
        String enterScene = (i16 & 16) != 0 ? "" : str2;
        ((v4) x0Var).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(ticketInfo, "ticketInfo");
        kotlin.jvm.internal.o.g(enterScene, "enterScene");
        if ((context instanceof Activity) || (contextYa = ((l3) ((b8) bv4.n0.c(b8.class))).ya()) == null) {
            contextYa = context;
        }
        if (al2VarJ3 == null) {
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2VarJ3 = ((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3();
        }
        String strValueOf = String.valueOf(al2VarJ3.getInteger(5));
        String string = al2VarJ3.getString(1);
        String str4 = string != null ? string : "";
        m2.j("MicroMsg.FinderLiveFeatureService", "jumpToTicket commentScene: " + strValueOf + ", contextId: " + str4, null);
        Intent intent = new Intent();
        intent.setClass(contextYa, FinderLiveConcertUI.class);
        intent.putExtra("concert_ticket_info_enter_scene", enterScene);
        intent.putExtra("concert_ticket_info_data", ticketInfo.toByteArray());
        intent.putExtra("concert_ticket_info_comment_scene", strValueOf);
        intent.putExtra("concert_ticket_info_context_id", str4);
        intent.putExtra("concert_ticket_info_anchor_name", str3);
        intent.putExtra("concert_ticket_info_enter_scene", enterScene);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        Context context2 = contextYa;
        ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/feature/finder/live/FinderLiveFeatureService", "jumpToGetConcertTicket", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/ConcertTicketInfo;Lcom/tencent/mm/protocal/protobuf/FinderReportContextObj;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextYa.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context2, "com/tencent/mm/feature/finder/live/FinderLiveFeatureService", "jumpToGetConcertTicket", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/ConcertTicketInfo;Lcom/tencent/mm/protocal/protobuf/FinderReportContextObj;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    static /* synthetic */ void V1(x0 x0Var, Context context, String str, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createFinderLive");
        }
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        ((v4) x0Var).Na(context, str, i16);
    }

    static /* synthetic */ void ee(x0 x0Var, ImageView imageView, String str, float f16, di5.l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillTailTagIcon");
        }
        if ((i16 & 4) != 0) {
            f16 = 1.0f;
        }
        if ((i16 & 8) != 0) {
            lVar = null;
        }
        ((v4) x0Var).Qb(imageView, str, f16, lVar);
    }

    static /* synthetic */ void fd(x0 x0Var, TextView textView, List list, List list2, String str, int i16, boolean z16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: preInsertImageSpanToText");
        }
        if ((i17 & 16) != 0) {
            i16 = is4.a.b(textView.getContext(), 16);
        }
        int i18 = i16;
        if ((i17 & 32) != 0) {
            z16 = false;
        }
        ((v4) x0Var).Qe(textView, list, list2, str, i18, z16);
    }

    static /* synthetic */ void g9(x0 x0Var, long j16, boolean z16, c65.b bVar, u0 u0Var, int i16, String str, gx3 gx3Var, b21 b21Var, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLiveInfo");
        }
        ((v4) x0Var).Ed(j16, (i17 & 2) != 0 ? false : z16, (i17 & 4) != 0 ? null : bVar, u0Var, (i17 & 16) != 0 ? 0 : i16, (i17 & 32) != 0 ? "" : str, (i17 & 64) != 0 ? null : gx3Var, (i17 & 128) != 0 ? null : b21Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void k5(s00.x0 r2, android.view.View r3, xb5.n r4, boolean r5, wq4.s12 r6, int r7, java.lang.Object r8) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s00.x0.k5(s00.x0, android.view.View, xb5.n, boolean, wq4.s12, int, java.lang.Object):void");
    }

    static com.tencent.mm.modelbase.i kf(x0 x0Var, long j16, String str, int i16, int i17, String feedUsername, boolean z16, com.tencent.mm.protobuf.g gVar, long j17, String str2, boolean z17, boolean z18, String str3, al2 al2Var, int i18, int i19, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cgiGetFinderFeedComment");
        }
        boolean z19 = (i19 & 32) != 0 ? false : z16;
        com.tencent.mm.protobuf.g gVar2 = (i19 & 64) != 0 ? null : gVar;
        long j18 = (i19 & 128) != 0 ? 0L : j17;
        String username = (i19 & 256) != 0 ? "" : str2;
        boolean z26 = (i19 & 512) != 0 ? true : z17;
        boolean z27 = (i19 & 1024) != 0 ? false : z18;
        String encryptedObjectId = (i19 & 2048) != 0 ? "" : str3;
        int i26 = (i19 & 8192) != 0 ? 6 : i18;
        ((v4) x0Var).getClass();
        kotlin.jvm.internal.o.g(feedUsername, "feedUsername");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(encryptedObjectId, "encryptedObjectId");
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        return pa.c3((pa) mVarC, j16, str, i16, i17, feedUsername, z19, gVar2, null, j18, username, z26, z27, encryptedObjectId, al2Var, i26, null, 32768, null);
    }

    static /* synthetic */ void od(x0 x0Var, View view, xb5.n nVar, boolean z16, s12 s12Var, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setFinderLiveTagText");
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        ((v4) x0Var).ef(view, nVar, z16, s12Var);
    }

    static void oh(x0 x0Var, long j16, long j17, String anchorUsername, String str, com.tencent.mm.protobuf.g gVar, LinkedList stockIds, String str2, Context context, boolean z16, di5.q qVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: runCgiFinderLiveReceiveCoupon");
        }
        String noticeId = (i16 & 64) != 0 ? "" : str2;
        boolean z17 = (i16 & 256) != 0 ? true : z16;
        di5.q qVar2 = (i16 & 512) != 0 ? null : qVar;
        ((v4) x0Var).getClass();
        kotlin.jvm.internal.o.g(anchorUsername, "anchorUsername");
        kotlin.jvm.internal.o.g(stockIds, "stockIds");
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        kotlin.jvm.internal.o.g(context, "context");
        new v1(j16, j17, anchorUsername, str, gVar, stockIds, new s4(qVar2, context, z17), noticeId).j().m((MMActivity) context);
    }

    static /* synthetic */ void tc(x0 x0Var, View view, boolean z16, int i16, s12 s12Var, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setFinderLiveTagNewText");
        }
        if ((i17 & 8) != 0) {
            s12Var = null;
        }
        ((v4) x0Var).df(view, z16, i16, s12Var);
    }

    static void vf(x0 x0Var, Context context, FinderObject finderObject, boolean z16, Intent intent, int i16, Object obj) throws JSONException {
        String objectNonceId;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: jumpLongFeed");
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        if ((i16 & 8) != 0) {
            intent = null;
        }
        ((v4) x0Var).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        intent.putExtra("KEY_CACHE_OBJECT_ID", finderObject != null ? finderObject.getId() : 0L);
        if (finderObject == null || (objectNonceId = finderObject.getObjectNonceId()) == null) {
            objectNonceId = "";
        }
        intent.putExtra("KEY_CACHE_OBJECT_NONCE_ID", objectNonceId);
        if (z16) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_page_type", "live_finish");
            intent.putExtra("key_extra_info", jSONObject.toString());
        }
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) ((na) bv4.n0.c(na.class));
        j0Var.getClass();
        if (!((w6) ((f5) bv4.n0.c(f5.class))).ef()) {
            j0Var.Mh(context, intent);
            return;
        }
        i90.u0 u0Var = (i90.u0) bv4.n0.c(i90.u0.class);
        com.tencent.mm.plugin.finder.assist.c0 c0Var = new com.tencent.mm.plugin.finder.assist.c0(j0Var, context, intent);
        ((h90.z0) u0Var).getClass();
        yp3.k0.h(context, 34359738368L, null, c0Var, 3);
    }

    static void y2(x0 x0Var, long j16, byte[] bArr, long j17, int i16, String str, String str2, String str3, int i17, al2 al2Var, int i18, x61 x61Var, String str4, String str5, int i19, String str6, a02 a02Var, long j18, int i26, String str7, com.tencent.mm.protobuf.g gVar, int i27, String str8, di5.l lVar, int i28, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinLiveRequest");
        }
        byte[] bArr2 = (i28 & 2) != 0 ? null : bArr;
        long j19 = (i28 & 4) != 0 ? 0L : j17;
        int i29 = (i28 & 8) != 0 ? 2 : i16;
        String str9 = (i28 & 16) != 0 ? "" : str;
        String str10 = (i28 & 32) != 0 ? "" : str2;
        String shareUserName = (i28 & 64) != 0 ? "" : str3;
        int i36 = (i28 & 128) != 0 ? 0 : i17;
        al2 al2Var2 = (i28 & 256) != 0 ? null : al2Var;
        int i37 = (i28 & 512) != 0 ? 0 : i18;
        x61 x61Var2 = (i28 & 1024) != 0 ? null : x61Var;
        String str11 = (i28 & 2048) != 0 ? null : str4;
        String str12 = (i28 & 4096) != 0 ? null : str5;
        int i38 = (i28 & 8192) != 0 ? 0 : i19;
        String str13 = (i28 & 16384) != 0 ? null : str6;
        a02 a02Var2 = (32768 & i28) != 0 ? null : a02Var;
        long j26 = (65536 & i28) != 0 ? 0L : j18;
        int i39 = (131072 & i28) != 0 ? 0 : i26;
        String sourceUrl = (262144 & i28) != 0 ? "" : str7;
        com.tencent.mm.protobuf.g gVar2 = (524288 & i28) != 0 ? null : gVar;
        int i46 = (1048576 & i28) != 0 ? 0 : i27;
        String legacyCommentScene = (2097152 & i28) != 0 ? "" : str8;
        di5.l lVar2 = (i28 & 4194304) == 0 ? lVar : null;
        ((v4) x0Var).getClass();
        kotlin.jvm.internal.o.g(shareUserName, "shareUserName");
        kotlin.jvm.internal.o.g(sourceUrl, "sourceUrl");
        kotlin.jvm.internal.o.g(legacyCommentScene, "legacyCommentScene");
        String str14 = legacyCommentScene;
        rb2.w wVar = new rb2.w(j16, bArr2, np2.c.f(al2Var2), j19, i29, str9, str10, shareUserName, i36, al2Var2, i37, x61Var2, str11, str12, i38, str13, a02Var2, j26, i39, sourceUrl, gVar2, null, false, 6291456, null);
        u61 u61Var = wVar.f344067w;
        rq0 rq0Var = (rq0) u61Var.getCustom(1);
        if (rq0Var != null) {
            rq0Var.set(1, Integer.valueOf(i46));
        }
        if (str14.length() > 0) {
            if (((a02) u61Var.getCustom(19)) == null) {
                u61Var.set(19, new a02());
            }
            a02 a02Var3 = (a02) u61Var.getCustom(19);
            if (a02Var3 != null) {
                a02Var3.set(19, str14);
            }
        }
        wVar.j().K(new y3(lVar2));
    }
}
