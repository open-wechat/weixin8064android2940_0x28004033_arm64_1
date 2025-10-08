package com.tencent.mm.plugin.updater.xlabupdater;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.w6;
import dm.l;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import oh5.g;
import oh5.h;
import oh5.n;
import pa4.a;
import pa4.b;
import pa4.c;
import pa4.c0;
import wq4.c96;
import wv.f;
import xv.x;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/updater/xlabupdater/DialogDownloadUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "plugin-updater_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class DialogDownloadUI extends MMSecDataActivity {

    /* renamed from: h */
    public static final /* synthetic */ int f165437h = 0;

    /* renamed from: e */
    public int f165438e;

    /* renamed from: f */
    public final g f165439f = h.a(new a(this));

    /* renamed from: g */
    public final b f165440g = new b(this);

    public final boolean L6(String str) {
        return w6.k(str) && w6.l(str) > 0;
    }

    public final c96 M6() {
        return (c96) ((n) this.f165439f).getValue();
    }

    public abstract void N6(String str);

    public abstract void O6(double d16);

    public abstract void P6(c96 c96Var);

    public abstract void Q6();

    public abstract void R6(String str, c96 c96Var);

    public final void S6() throws IOException {
        m2.j("MicroMsg.XUpdate.DialogDownloadUI", "startDownload!", null);
        c0 c0Var = c0.f326176a;
        String cdnUrl = M6().f396253p;
        o.f(cdnUrl, "cdnUrl");
        String cdnUrl2 = M6().f396253p;
        o.f(cdnUrl2, "cdnUrl");
        String strG = c0Var.g(cdnUrl2);
        String cdnUrl3 = M6().f396253p;
        o.f(cdnUrl3, "cdnUrl");
        String strF = c0Var.f(cdnUrl3);
        String patchMd5 = M6().f396254q;
        o.f(patchMd5, "patchMd5");
        b callback = this.f165440g;
        o.g(callback, "callback");
        m2.j("MicroMsg.XUpdate.XUpdateHelper", "startDownloadCore() called with: cdnurl = " + cdnUrl + ", mediaId = " + strG + ", fullPath = " + strF + ", md5 = " + patchMd5, null);
        l lVar = new l();
        lVar.f214947d = "task_ApkPatchDownload";
        lVar.f214975z = cdnUrl;
        lVar.field_mediaId = strG;
        lVar.field_fullpath = strF;
        lVar.field_filemd5 = patchMd5;
        lVar.field_fileType = CdnLogic.PCDNAppID.kGame;
        lVar.A = 20;
        lVar.B = 3600;
        ((f) ((x) n0.c(x.class))).ma(lVar, new WeakReference(c0.f326183h));
        Map map = c0.f326177b;
        c0Var.b(strG, map);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object linkedHashSet = linkedHashMap.get(strG);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
            linkedHashMap.put(strG, linkedHashSet);
        }
        ((Set) linkedHashSet).add(new WeakReference(callback));
        StringBuilder sb6 = new StringBuilder("addCallback ");
        sb6.append(strG);
        sb6.append(' ');
        sb6.append(callback.hashCode());
        sb6.append(' ');
        Set set = (Set) linkedHashMap.get(strG);
        sb6.append(set != null ? Integer.valueOf(set.size()) : null);
        m2.j("MicroMsg.XUpdate.XUpdateHelper", sb6.toString(), null);
        r4 r4VarH = r4.H("MMKV_NAME_XUPDATE_DOWNLOAD_PROGRESS");
        String cdnUrl4 = M6().f396253p;
        o.f(cdnUrl4, "cdnUrl");
        this.f165438e = r4VarH.getInt(c0Var.g(cdnUrl4), 0);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        overridePendingTransition(-1, -1);
        super.onCreate(bundle);
        m2.j("MicroMsg.XUpdate.DialogDownloadUI", M6().toJSON().toString(), null);
        if (TextUtils.isEmpty(M6().f396253p)) {
            m2.e("MicroMsg.XUpdate.DialogDownloadUI", "cdnUrl empty, finish!", null);
            finish();
            return;
        }
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.w(new ColorDrawable(0));
            supportActionBar.o();
        }
        tw4.f.c(this, null);
        o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(y0.a(b0.f293133a), null, null, new c(this, null), 3, null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        c0 c0Var = c0.f326176a;
        c96 info = M6();
        o.g(info, "info");
        r4 r4VarH = r4.H("MMKV_NAME_XUPDATE_DIALOGINFO");
        String cdnUrl = info.f396253p;
        o.f(cdnUrl, "cdnUrl");
        r4VarH.putString(c0Var.g(cdnUrl), info.toJSON().toString());
    }
}
