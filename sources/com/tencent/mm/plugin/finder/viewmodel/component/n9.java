package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.component.UIComponent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.q04;
import wq4.w26;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class n9 extends UIComponent implements pp2.l5 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public static final void B3(n9 n9Var, c75.s0 s0Var, BaseFinderFeed baseFinderFeed, int i16, int i17, int i18, int i19, String str) {
        Object next;
        n9Var.getClass();
        if (baseFinderFeed.getFeedObject().getFeedObject().getAdFlag() == 0) {
            baseFinderFeed.getFeedObject().getFeedObject().setAdFlag(100000);
            Activity context = n9Var.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(t42.j7.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            t42.a7.R3((t42.a7) c1VarA, baseFinderFeed, s0Var, null, false, null, 28, null);
        }
        FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
        finderJumpInfo.setWording(str);
        finderJumpInfo.setIcon_url("http:");
        finderJumpInfo.setBusiness_type(i19);
        LinkedList<w26> style = finderJumpInfo.getStyle();
        w26 w26Var = new w26();
        w26Var.set(1, Integer.valueOf(i17));
        w26Var.set(2, Integer.valueOf(i18));
        style.add(w26Var);
        y42.i0 i0Var = (y42.i0) d05.u.f207372a.e(pp2.f5.class).a(y42.i0.class);
        long itemId = baseFinderFeed.getItemId();
        i0Var.getClass();
        androidx.lifecycle.j0 j0VarI3 = i0Var.I3(itemId, i16);
        Object value = j0VarI3.getValue();
        HashSet hashSet = value instanceof HashSet ? (HashSet) value : null;
        if (hashSet == null) {
            hashSet = new HashSet();
        }
        Iterator it = hashSet.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((y42.t) next).f429707c == i17) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        y42.t tVar = (y42.t) next;
        if (tVar == null) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(finderJumpInfo);
            hashSet.add(new y42.t(i16, itemId, i17, linkedList, false, null, 48, null));
            j0VarI3.postValue(hashSet);
            return;
        }
        ArrayList arrayList = new ArrayList();
        List list = tVar.f429708d;
        for (Object obj : list) {
            FinderJumpInfo finderJumpInfo2 = (FinderJumpInfo) obj;
            if (finderJumpInfo2.getBusiness_type() == finderJumpInfo.getBusiness_type() && wk5.i0.o(finderJumpInfo2.getWording(), finderJumpInfo.getWording(), false, 2, null)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            return;
        }
        ((LinkedList) list).add(finderJumpInfo);
        j0VarI3.postValue(hashSet);
    }

    public static final String D3(c75.s0 s0Var) {
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.itemView.findViewById(R.id.e_k);
        if (!((finderVideoLayout != null ? finderVideoLayout.getVideoView() : null) instanceof FinderThumbPlayerProxy)) {
            return "\u6863\u4f4d\u9009\u62e9";
        }
        xm2.o9 videoView = finderVideoLayout.getVideoView();
        kotlin.jvm.internal.o.e(videoView, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy");
        return "\u76ee\u524d\u64ad\u653e\u6863\u4f4d: " + ((FinderThumbPlayerProxy) videoView).M.f425296h;
    }

    public final void C3(Context context, BaseFinderFeed item, oe2.p4 p4Var, c75.s0 holder) throws JSONException, IOException {
        String nickname;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 0, false);
        long itemId = item.getItemId();
        q04 q04Var = (q04) ph5.n0.X(FeedData.Companion.a(item).getMediaList());
        boolean z16 = q04Var != null && q04Var.getInteger(2) == 4;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectPut = jSONObject.put("tag", "ClickMoreDebug");
        FinderContact contact = item.getFeedObject().getFeedObject().getContact();
        if (contact == null || (nickname = contact.getNickname()) == null) {
            nickname = "";
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("nickname", nickname).put("feedId", ah0.v.t(item.getFeedObject().getId())).put("signedFeedId", item.getFeedObject().getId()).put("feedTime", com.tencent.mm.sdk.platformtools.x8.v(item.getFeedObject().getCreateTime() * 1)).put("isVideo", z16).put("file_format", p4Var != null ? p4Var.g() : null).put(gl.d4.COL_USERNAME, item.getFeedObject().field_username);
        b32.g gVar = b32.h.f11556a;
        String str = item.getFeedObject().field_username;
        wq4.mj bizInfo = item.getFeedObject().getBizInfo();
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("isFollow", b32.g.h(gVar, str, bizInfo != null ? bizInfo.getString(0) : null, false, false, 12, null)).put("mediaType", item.getFeedObject().getMediaType());
        String debugMessage = item.getFeedObject().getFeedObject().getDebugMessage();
        if (debugMessage == null) {
            debugMessage = "";
        }
        JSONObject jSONObjectPut4 = jSONObjectPut3.put("debugMessage", debugMessage);
        zd2 object_extend = item.getFeedObject().getFeedObject().getObject_extend();
        jSONObjectPut4.put("attr_func_flag", object_extend != null ? Integer.valueOf(object_extend.getInteger(13)) : "").put("description", item.getFeedObject().getDescription());
        if (q04Var != null) {
            JSONObject jSONObjectPut5 = jSONObject.put("videoDuration", q04Var.getInteger(3));
            StringBuilder sb6 = new StringBuilder();
            sb6.append(q04Var.getFloat(4));
            sb6.append(':');
            sb6.append(q04Var.getFloat(5));
            JSONObject jSONObjectPut6 = jSONObjectPut5.put("mediaWH", sb6.toString());
            float f16 = q04Var.getFloat(5);
            float f17 = q04Var.getFloat(4);
            if (1.0f >= f17) {
                f17 = 1.0f;
            }
            JSONObject jSONObjectPut7 = jSONObjectPut6.put("mediaRadio", String.valueOf(f16 / f17));
            String string = q04Var.getString(0);
            if (string == null) {
                string = "";
            }
            char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
            JSONObject jSONObjectPut8 = jSONObjectPut7.put("mediaId", com.tencent.mm.sdk.platformtools.z2.b(string.getBytes())).put("url", q04Var.getString(0)).put("thumbUrl", q04Var.getString(1)).put("thumbUrlToken", q04Var.getString(19)).put("fullThumbUrl", q04Var.getString(25)).put("fullThumbUrlToken", q04Var.getString(26)).put("coverUrl", q04Var.getString(16)).put("coverUrlToken", q04Var.getString(20));
            StringBuilder sb7 = new StringBuilder();
            sb7.append(q04Var.getString(0));
            String string2 = q04Var.getString(18);
            if (string2 == null) {
                string2 = "";
            }
            sb7.append(string2);
            JSONObject jSONObjectPut9 = jSONObjectPut8.put("longUrl", sb7.toString());
            StringBuilder sb8 = new StringBuilder();
            sb8.append(q04Var.getString(1));
            String string3 = q04Var.getString(19);
            sb8.append(string3 != null ? string3 : "");
            jSONObjectPut9.put("longThumbUrl", sb8.toString());
        }
        String strB = wk5.b0.b("content=" + ah0.b0.g(item.getFeedObject().getFeedObject()));
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderDebugUIC", "START####################################################START", null);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderDebugUIC", "long click more button! " + jSONObject, null);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderDebugUIC", "long click more button allInfo! ".concat(strB), null);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderDebugUIC", "END  ####################################################  END", null);
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            i1Var.f198461i = new h9(z16);
            i1Var.f198469q = new j9(context, jSONObject, item, q04Var, this, holder, strB, itemId);
            i1Var.u();
        }
    }
}
