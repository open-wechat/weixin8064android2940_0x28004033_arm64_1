package vu2;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes6.dex */
public class a implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f386193d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f386194e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f386195f;

    public a(c cVar, String str, b bVar) {
        this.f386195f = cVar;
        this.f386193d = str;
        this.f386194e = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00e1  */
    @Override // com.tencent.mm.sdk.platformtools.d4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTimerExpired() {
        /*
            r6 = this;
            vu2.c r0 = r6.f386195f
            java.util.Map r1 = r0.f386197a
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.lang.String r2 = r6.f386193d
            r1.remove(r2)
            r0.getClass()
            java.lang.String r0 = "game_mmkv"
            com.tencent.mm.sdk.platformtools.r4 r0 = com.tencent.mm.sdk.platformtools.r4.H(r0)
            java.lang.String r1 = ""
            if (r0 == 0) goto L1e
            java.lang.String r3 = "auto_run_switch"
            java.lang.String r1 = r0.t(r3, r1)
        L1e:
            java.lang.Object[] r0 = new java.lang.Object[]{r1}
            java.lang.String r3 = "autoRunSwitch:%s"
            java.lang.String r4 = "MicroMsg.GameAutoRunController"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r3, r0)
            r0 = 1
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: org.json.JSONException -> L40
            r3.<init>(r1)     // Catch: org.json.JSONException -> L40
            boolean r1 = r3.has(r2)     // Catch: org.json.JSONException -> L40
            if (r1 == 0) goto L40
            int r1 = r3.getInt(r2)     // Catch: org.json.JSONException -> L40
            if (r1 == 0) goto L3d
            goto Le1
        L3d:
            r1 = 0
            goto Le2
        L40:
            com.tencent.mm.plugin.game.commlib.i.e()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse r3 = com.tencent.mm.plugin.game.commlib.i.f130976a
            if (r3 != 0) goto L4f
            com.tencent.mm.plugin.game.commlib.i.s()
        L4f:
            com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse r3 = com.tencent.mm.plugin.game.commlib.i.f130976a
            if (r3 == 0) goto Lcf
            vv2.n r3 = r3.AutoRunTaskSetting
            if (r3 != 0) goto L58
            goto Lcf
        L58:
            boolean r3 = r3.f386626d
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.String r5 = "md5_check"
            r1.put(r5, r3)
            com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse r3 = com.tencent.mm.plugin.game.commlib.i.f130976a
            vv2.n r3 = r3.AutoRunTaskSetting
            boolean r3 = r3.f386627e
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.String r5 = "download_resume"
            r1.put(r5, r3)
            com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse r3 = com.tencent.mm.plugin.game.commlib.i.f130976a
            vv2.n r3 = r3.AutoRunTaskSetting
            boolean r3 = r3.f386628f
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.String r5 = "preload_commlib"
            r1.put(r5, r3)
            com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse r3 = com.tencent.mm.plugin.game.commlib.i.f130976a
            vv2.n r3 = r3.AutoRunTaskSetting
            boolean r3 = r3.f386629g
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.String r5 = "game_silent_download"
            r1.put(r5, r3)
            com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse r3 = com.tencent.mm.plugin.game.commlib.i.f130976a
            vv2.n r3 = r3.AutoRunTaskSetting
            boolean r3 = r3.f386630h
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.String r5 = "wepkg_download_retry"
            r1.put(r5, r3)
            com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse r3 = com.tencent.mm.plugin.game.commlib.i.f130976a
            vv2.n r3 = r3.AutoRunTaskSetting
            boolean r3 = r3.f386631i
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.String r5 = "wepkg_expired_clean"
            r1.put(r5, r3)
            com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse r3 = com.tencent.mm.plugin.game.commlib.i.f130976a
            vv2.n r3 = r3.AutoRunTaskSetting
            boolean r3 = r3.f386632m
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.String r5 = "game_cache_clean"
            r1.put(r5, r3)
            com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse r3 = com.tencent.mm.plugin.game.commlib.i.f130976a
            vv2.n r3 = r3.AutoRunTaskSetting
            boolean r3 = r3.f386633n
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.String r5 = "game_resource_check"
            r1.put(r5, r3)
        Lcf:
            boolean r3 = r1.containsKey(r2)
            if (r3 == 0) goto Le1
            java.lang.Object r1 = r1.get(r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r1 = r1 ^ r0
            goto Le2
        Le1:
            r1 = r0
        Le2:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            java.lang.String r3 = "taskId:%s, allowInvoke:%b"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r3, r2)
            vu2.b r2 = r6.f386194e
            if (r2 == 0) goto Lf9
            if (r1 == 0) goto Lf9
            r2.a()
        Lf9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vu2.a.onTimerExpired():boolean");
    }
}
