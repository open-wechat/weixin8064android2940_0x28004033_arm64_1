package com.tencent.mm.plugin.downloader.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import androidx.appcompat.app.b;
import bv4.n0;
import com.tencent.mm.ipcinvoker.wx_extension.h0;
import com.tencent.mm.plugin.downloader.event.c;
import com.tencent.mm.plugin.downloader.model.CloudGameAppInfo;
import com.tencent.mm.plugin.downloader.model.CloudGameAppInfoWrapper;
import com.tencent.mm.plugin.downloader.model.j1;
import com.tencent.mm.plugin.game.commlib.util.i;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import gx.c2;
import hx.a2;
import hx.i1;
import java.util.concurrent.CopyOnWriteArraySet;
import js1.w;
import js1.x;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import oq4.l;
import p55.d;
import qs1.a0;
import qs1.b0;
import qs1.c0;
import qs1.e;
import tw4.a;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-downloader_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes9.dex */
public final class GameCloudAppDownloadUI extends MMActivity {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f91857n = 0;

    /* renamed from: e, reason: collision with root package name */
    public boolean f91858e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f91859f;

    /* renamed from: g, reason: collision with root package name */
    public long f91860g;

    /* renamed from: h, reason: collision with root package name */
    public CloudGameAppInfoWrapper f91861h;

    /* renamed from: i, reason: collision with root package name */
    public final g f91862i = h.a(new qs1.d(this));

    /* renamed from: m, reason: collision with root package name */
    public final i1 f91863m = new a0(this);

    public static final void K6(GameCloudAppDownloadUI gameCloudAppDownloadUI, CloudGameAppInfo cloudGameAppInfo) {
        gameCloudAppDownloadUI.getClass();
        com.tencent.mm.plugin.downloader_app.model.a aVar = new com.tencent.mm.plugin.downloader_app.model.a();
        aVar.f91871a = cloudGameAppInfo.f91565r;
        aVar.f91872b = cloudGameAppInfo.f91566s;
        aVar.f91877g = cloudGameAppInfo.f91564q;
        aVar.f91873c = cloudGameAppInfo.f91554d;
        aVar.f91878h = cloudGameAppInfo.f91567t;
        aVar.f91874d = cloudGameAppInfo.f91556f;
        aVar.f91876f = cloudGameAppInfo.f91557g;
        aVar.f91884n = 1;
        aVar.f91885o = cloudGameAppInfo.f91568u;
        a2 a2Var = (a2) n0.c(a2.class);
        Context context = a3.f181960a;
        e eVar = new e(gameCloudAppDownloadUI);
        ((c2) a2Var).getClass();
        j1.c(context, aVar, false, eVar);
    }

    public static final void L6(GameCloudAppDownloadUI gameCloudAppDownloadUI, Context context, String str) {
        gameCloudAppDownloadUI.getClass();
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("neverGetA8Key", false);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        intent.putExtra("convertActivityFromTranslucent", true);
        l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public static final void M6(GameCloudAppDownloadUI gameCloudAppDownloadUI, int i16, String str, String str2, boolean z16) {
        if (gameCloudAppDownloadUI.f91858e) {
            return;
        }
        gameCloudAppDownloadUI.f91858e = true;
        w wVar = new w();
        wVar.f283892d = i16;
        if (i16 == 1) {
            wVar.f283893e = str;
        } else {
            wVar.f283894f = str2;
        }
        wVar.f283896h = z16 ? 1 : 2;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = wVar;
        lVar.f66575b = new x();
        lVar.f66576c = "/cgi-bin/mmgame-bin/setretainrecord";
        lVar.f66577d = 4904;
        h0.a(lVar.a(), c0.f339464a);
    }

    public final is1.a N6() {
        return (is1.a) ((n) this.f91862i).getValue();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        if (this.f91859f) {
            setResult(-1);
        } else {
            setResult(0);
        }
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        setTransparentTheme(true);
        customfixStatusbar(true);
        super.onCreate(bundle);
        b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        Parcelable parcelableExtra = getIntent().getParcelableExtra("appInfoWrapper");
        h0Var.f292782d = parcelableExtra;
        if (parcelableExtra == null) {
            m2.e("GameDetainManager.GameCloudAppDownloadUI", "gamelog.download, download, detain ,appInfoWrapper is null ", null);
            finish();
            return;
        }
        this.f91861h = (CloudGameAppInfoWrapper) parcelableExtra;
        i.a(this);
        getWindow().getDecorView().post(new b0(this, h0Var));
        i1 i1Var = this.f91863m;
        if (i1Var != null) {
            ((CopyOnWriteArraySet) c.f91548f).add(i1Var);
        } else {
            c cVar = c.f91546d;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        i1 i1Var = this.f91863m;
        if (i1Var != null) {
            ((CopyOnWriteArraySet) c.f91548f).remove(i1Var);
        } else {
            c cVar = c.f91546d;
        }
        i.f(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent event) {
        o.g(event, "event");
        return false;
    }
}
