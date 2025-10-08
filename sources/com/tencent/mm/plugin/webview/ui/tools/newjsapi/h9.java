package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.pigeon.biz.BizImagePreviewAction;
import com.tencent.pigeon.biz.BizImagePreviewActionIdentity;
import com.tencent.pigeon.biz.BizImagePreviewActionPraiseInfo;
import com.tencent.pigeon.biz.BizImagePreviewActionReplyInfo;
import com.tencent.pigeon.biz.BizImagePreviewActionResult;
import com.tencent.pigeon.biz.BizImagePreviewActionSrcCommentInfo;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class h9 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176091d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176092e;

    public h9(gj4.j jVar, gj4.y2 y2Var) {
        this.f176091d = jVar;
        this.f176092e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        BizImagePreviewActionReplyInfo replyInfo;
        BizImagePreviewActionPraiseInfo praiseInfo;
        BizImagePreviewActionSrcCommentInfo srcCommentInfo;
        BizImagePreviewActionIdentity identity;
        String resp;
        String action;
        List<? extends Object> list = (List) obj;
        gj4.j jVar = this.f176091d;
        gj4.y2 y2Var = this.f176092e;
        if (list == null) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
            return;
        }
        try {
            BizImagePreviewActionResult bizImagePreviewActionResultFromList = BizImagePreviewActionResult.INSTANCE.fromList(list);
            HashMap map = new HashMap();
            Long curIdentityType = bizImagePreviewActionResultFromList.getCurIdentityType();
            if (curIdentityType != null) {
                map.put("curIdentityType", Long.valueOf(curIdentityType.longValue()));
            }
            String curIdentityName = bizImagePreviewActionResultFromList.getCurIdentityName();
            if (curIdentityName != null) {
                map.put("curIdentityName", curIdentityName);
            }
            List<BizImagePreviewAction> actions = bizImagePreviewActionResultFromList.getActions();
            if (actions != null) {
                JSONArray jSONArray = new JSONArray();
                for (BizImagePreviewAction bizImagePreviewAction : actions) {
                    JSONObject jSONObject = new JSONObject();
                    if (bizImagePreviewAction != null && (action = bizImagePreviewAction.getAction()) != null) {
                        jSONObject.put("action", action);
                    }
                    if (bizImagePreviewAction != null && (resp = bizImagePreviewAction.getResp()) != null) {
                        jSONObject.put("resp", resp);
                    }
                    if (bizImagePreviewAction != null && (identity = bizImagePreviewAction.getIdentity()) != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("head_img", identity.getHeadImg());
                        jSONObject2.put("nickname", identity.getNickName());
                        jSONObject2.put("identity_type", identity.getIdentityType());
                        jSONObject2.put("identity_name", identity.getIdentityName());
                        jSONObject.put("identity", jSONObject2);
                    }
                    if (bizImagePreviewAction != null && (srcCommentInfo = bizImagePreviewAction.getSrcCommentInfo()) != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("type", srcCommentInfo.getType());
                        jSONObject3.put(TPReportKeys.LiveExKeys.LIVE_EX_CONTENT_ID, srcCommentInfo.getContentId());
                        jSONObject3.put("replyid", srcCommentInfo.getReplyId());
                        jSONObject.put("targetCmt", jSONObject3);
                    }
                    if (bizImagePreviewAction != null && (praiseInfo = bizImagePreviewAction.getPraiseInfo()) != null) {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("praise_status", praiseInfo.getPraiseStatus());
                        jSONObject.put("praiseInfo", jSONObject4);
                    }
                    if (bizImagePreviewAction != null && (replyInfo = bizImagePreviewAction.getReplyInfo()) != null) {
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("content", replyInfo.getContent());
                        jSONObject5.put("time", replyInfo.getTime());
                        jSONObject5.put("pictures", replyInfo.getReplyImgUrl());
                        jSONObject.put("replyInfo", jSONObject5);
                    }
                    jSONArray.put(jSONObject);
                }
                map.put("actions", jSONArray);
            }
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPreviewAppMsgCommentImage", "parse preview ret info error: " + com.tencent.mm.sdk.platformtools.x8.H(e16, true), null);
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
        }
    }
}
