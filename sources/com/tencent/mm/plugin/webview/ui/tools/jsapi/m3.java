package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import com.tencent.mm.pluginsdk.permission.AbsRequestFloatWindowPermissionDialog;
import java.util.Map;

/* loaded from: classes.dex */
public class m3 implements pp4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f175151a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175152b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y0 f175153c;

    public m3(y0 y0Var, Map map, gj4.y2 y2Var) {
        this.f175153c = y0Var;
        this.f175151a = map;
        this.f175152b = y2Var;
    }

    @Override // pp4.a
    public void a(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "float window permission granted", null);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        Map map = this.f175151a;
        map.put("ret", 0);
        this.f175153c.j5(this.f175152b, "requestOverlayPermission:ok", map);
    }

    @Override // pp4.a
    public void b(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "onResultCancel ok:%b", Boolean.valueOf(((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(com.tencent.mm.sdk.platformtools.a3.f181960a)));
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        Map map = this.f175151a;
        map.put("ret", -1);
        this.f175153c.j5(this.f175152b, "requestOverlayPermission:ok", map);
    }

    @Override // pp4.a
    public void c(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "float window permission refused", null);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        Map map = this.f175151a;
        map.put("ret", -1);
        this.f175153c.j5(this.f175152b, "requestOverlayPermission:ok", map);
    }
}
