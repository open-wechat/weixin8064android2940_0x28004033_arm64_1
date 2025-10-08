package com.tencent.mm.plugin.appbrand.jsapi.contact;

/* loaded from: classes8.dex */
public final class v extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 195;
    public static final String NAME = "chooseWeChatContact";

    /* renamed from: g, reason: collision with root package name */
    public final int f75893g = je.a.a(this);

    /* JADX WARN: Removed duplicated region for block: B:21:0x009a  */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l r10, org.json.JSONObject r11, int r12) {
        /*
            r9 = this;
            com.tencent.mm.plugin.appbrand.t8 r10 = (com.tencent.mm.plugin.appbrand.t8) r10
            android.app.Activity r0 = r10.p0()
            java.lang.String r1 = "MicroMsg.JsApiChooseWeChatContact"
            if (r0 != 0) goto L22
            java.lang.String r11 = r10.getAppId()
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            java.lang.String r0 = "ChooseWeChatContact context is null, appId is %s"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r11)
            java.lang.String r11 = "fail:internal error invalid android context"
            java.lang.String r11 = r9.o(r11)
            r10.a(r12, r11)
            goto Le6
        L22:
            java.lang.String r2 = r10.getAppId()
            java.lang.String r3 = "ChooseWeChatContact appId:%s"
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r2)
            android.content.Intent r2 = new android.content.Intent
            r2.<init>()
            r3 = 2131756594(0x7f100632, float:1.91441E38)
            java.lang.String r3 = r0.getString(r3)
            r4 = 131072(0x20000, float:1.83671E-40)
            r5 = 131075(0x20003, float:1.83675E-40)
            int[] r6 = new int[]{r4, r5}
            java.lang.String r7 = "ChooseWeChatContact data %s:"
            java.lang.Object[] r8 = new java.lang.Object[]{r11}
            com.tencent.mm.sdk.platformtools.m2.j(r1, r7, r8)
            if (r11 == 0) goto L9a
            java.lang.String r1 = "contactMode"
            org.json.JSONArray r7 = r11.optJSONArray(r1)
            if (r7 == 0) goto L9a
            org.json.JSONArray r7 = r11.optJSONArray(r1)
            int r7 = r7.length()
            if (r7 <= 0) goto L9a
            org.json.JSONArray r11 = r11.optJSONArray(r1)
            java.lang.String r11 = r11.toString()
            java.lang.String r1 = "singleContact"
            boolean r7 = r11.contains(r1)
            java.lang.String r8 = "chatroom"
            if (r7 == 0) goto L87
            boolean r7 = r11.contains(r8)
            if (r7 != 0) goto L87
            r11 = 2131756593(0x7f100631, float:1.9144098E38)
            java.lang.String r3 = r0.getString(r11)
            int[] r6 = new int[]{r4}
            r11 = 263(0x107, float:3.69E-43)
            goto L9c
        L87:
            boolean r4 = r11.contains(r8)
            if (r4 == 0) goto L9a
            boolean r11 = r11.contains(r1)
            if (r11 != 0) goto L9a
            int[] r6 = new int[]{r5}
            r11 = 275(0x113, float:3.85E-43)
            goto L9c
        L9a:
            r11 = 259(0x103, float:3.63E-43)
        L9c:
            java.lang.String r1 = "Select_Conv_Type"
            r2.putExtra(r1, r11)
            java.lang.String r11 = "jsapi_select_mode"
            r1 = 1
            r2.putExtra(r11, r1)
            java.lang.String r11 = "select_is_ret"
            r2.putExtra(r11, r1)
            java.lang.String r11 = "scene_from"
            r4 = 9
            r2.putExtra(r11, r4)
            java.lang.String r11 = "Select_Conv_ui_title"
            r2.putExtra(r11, r3)
            java.lang.String r11 = "search_range"
            r2.putExtra(r11, r6)
            java.lang.String r11 = "selectionconversationui_forbid_send_to_wework"
            r2.putExtra(r11, r1)
            com.tencent.mm.plugin.appbrand.jsapi.contact.JsApiChooseWeChatContact$GetUserDataTask r11 = new com.tencent.mm.plugin.appbrand.jsapi.contact.JsApiChooseWeChatContact$GetUserDataTask
            java.lang.String r1 = ""
            r11.<init>(r1)
            r11.e()
            java.lang.String r1 = "Select_block_List"
            java.lang.String r11 = r11.f75767f
            r2.putExtra(r1, r11)
            com.tencent.mm.plugin.appbrand.jsapi.contact.t r11 = new com.tencent.mm.plugin.appbrand.jsapi.contact.t
            r11.<init>(r9, r10, r12)
            ue.h r10 = ue.h.a(r0)
            r10.f(r11)
            java.lang.String r10 = ".ui.transmit.SelectConversationUI"
            int r11 = r9.f75893g
            oq4.l.v(r0, r10, r2, r11)
        Le6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.contact.v.A(com.tencent.mm.plugin.appbrand.jsapi.l, org.json.JSONObject, int):void");
    }
}
