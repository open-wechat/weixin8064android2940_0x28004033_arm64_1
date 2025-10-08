package com.tencent.mm.plugin.webview.model;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ul4;
import wq4.vl4;
import wq4.yl4;
import wq4.zl4;

/* loaded from: classes6.dex */
public class t1 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f173045a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.stub.v0 f173046b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h2 f173047c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f173048d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f173049e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f173050f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Dialog f173051g;

    public t1(WeakReference weakReference, com.tencent.mm.plugin.webview.stub.v0 v0Var, h2 h2Var, q1 q1Var, String str, int i16, Dialog dialog) {
        this.f173045a = weakReference;
        this.f173046b = v0Var;
        this.f173047c = h2Var;
        this.f173048d = q1Var;
        this.f173049e = str;
        this.f173050f = i16;
        this.f173051g = dialog;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.protobuf.f fVar;
        Context context = (Context) this.f173045a.get();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthAuthorizeLogic", "onSceneEnd doOauthAuthorize errType = %d, errCode = %d ,errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (context == null || this.f173046b == null || this.f173047c == null || this.f173048d == null) {
            return;
        }
        Bundle bundle = new Bundle();
        if (i16 != 0 || i17 != 0 || oVar == null || (fVar = oVar.f66621b.f66604a) == null || !(fVar instanceof ul4)) {
            g2.c(false, str, bundle, context, this.f173046b, this.f173047c, this.f173048d, this.f173050f, i17, this.f173051g);
            return;
        }
        ul4 ul4Var = (ul4) fVar;
        bundle.putString("oauth_url", this.f173049e);
        LinkedList linkedList = ul4Var.f411735d;
        ArrayList arrayList = new ArrayList();
        if (linkedList != null && !linkedList.isEmpty()) {
            for (int i18 = 0; i18 < linkedList.size(); i18++) {
                try {
                    arrayList.add(((yl4) linkedList.get(i18)).toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OauthAuthorizeLogic", "oauthScopeInfoListToBytesList index:%d, exp:%s ", Integer.valueOf(i18), e16.getLocalizedMessage());
                    arrayList.clear();
                }
            }
        }
        bundle.putSerializable("scope_list", arrayList);
        bundle.putString("appname", ul4Var.f411736e);
        bundle.putString("appicon_url", ul4Var.f411737f);
        bundle.putString("redirect_url", ul4Var.f411738g);
        bundle.putBoolean("is_recent_has_auth", ul4Var.f411739h);
        bundle.putBoolean("is_silence_auth", ul4Var.f411740i);
        bundle.putBoolean("is_call_server_when_confirm", ul4Var.f411741m);
        LinkedList linkedList2 = ul4Var.f411742n;
        ArrayList arrayList2 = new ArrayList();
        if (!x8.L0(linkedList2) && linkedList2 != null) {
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                try {
                    arrayList2.add(((vl4) it.next()).toByteArray());
                } catch (IOException unused) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OauthMultiAccountMgr", "oauthAvatarListToBytesList exception", null);
                    arrayList2.clear();
                }
            }
        }
        bundle.putSerializable("avatar_list", arrayList2);
        bundle.putBoolean("is_use_new_page", ul4Var.f411743o);
        bundle.putBoolean("is_ban_modify_avatar", ul4Var.f411744p);
        zl4 zl4Var = ul4Var.f411750v;
        if (zl4Var != null) {
            bundle.putString("create_avatar_title", zl4Var.f416169e);
        }
        bundle.putInt("avatar_limit", ul4Var.f411745q);
        bundle.putInt("default_avatar_id", ul4Var.f411746r);
        bundle.putString("default_headimg_url", ul4Var.f411747s);
        bundle.putString("default_headimg_fileid", ul4Var.f411748t);
        bundle.putBoolean("is_tourist_oauth", ul4Var.f411749u);
        bundle.putString("tourist_banner_wording", ul4Var.f411750v.f416170f);
        g2.c(true, str, bundle, context, this.f173046b, this.f173047c, this.f173048d, this.f173050f, i17, this.f173051g);
    }
}
