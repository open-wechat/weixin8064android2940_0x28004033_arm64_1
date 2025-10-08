package wk0;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.LocaleList;
import bv4.w;
import com.google.android.gms.common.internal.Constants;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import j23.k0;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import ph5.c1;
import ph5.n0;

@cv4.b
/* loaded from: classes8.dex */
public final class m extends w implements i {

    /* renamed from: d */
    public final k f392727d = new k(this);

    /* renamed from: e */
    public final xk0.a f392728e = new xk0.a();

    /* renamed from: f */
    public final ConcurrentHashMap f392729f = new ConcurrentHashMap();

    /* renamed from: g */
    public final r4 f392730g = r4.H("sclStartUpCover");

    public String aa(String bizName, String frameSetId) {
        r6 r6VarR;
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f392728e.f424352a);
        sb6.append('/');
        Resources resources = a3.f181960a.getResources();
        Configuration configuration = resources.getConfiguration();
        oh5.l lVar = new oh5.l("uiMode", Integer.valueOf(resources.getConfiguration().uiMode));
        oh5.l lVar2 = new oh5.l("fontScale", Float.valueOf(configuration.fontScale));
        oh5.l lVar3 = new oh5.l(Constants.PARAM_DENSITY, Float.valueOf(resources.getDisplayMetrics().density));
        oh5.l lVar4 = new oh5.l("windowWidth", Integer.valueOf(resources.getDisplayMetrics().widthPixels));
        LocaleList locales = configuration.getLocales();
        boolean z16 = false;
        Set setEntrySet = c1.h(lVar, lVar2, lVar3, lVar4, new oh5.l(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, locales.get(0).getLanguage())).entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        String strE0 = n0.e0(setEntrySet, "-", null, null, 0, null, l.f392726d, 30, null);
        StringBuilder sb7 = new StringBuilder();
        sb7.append(bl0.b.c(bizName));
        sb7.append('/');
        String strB = bl0.a.b(frameSetId);
        String strM0 = wk5.n0.m0(frameSetId, "-", frameSetId);
        sb7.append(wk5.n0.o0(strM0, "_", strM0) + '_' + strB);
        sb7.append('/');
        sb7.append(strE0);
        sb7.append(".png");
        sb6.append(sb7.toString());
        String string = sb6.toString();
        m2.j("MagicSclStartupCoverService", "coverLocalPath " + string, null);
        r6 r6Var = new r6(string);
        r6 r6VarR2 = r6Var.r();
        if (r6VarR2 != null && !r6VarR2.m()) {
            z16 = true;
        }
        if (z16 && (r6VarR = r6Var.r()) != null) {
            r6VarR.H();
        }
        return string;
    }

    public boolean da(String bizName, String frameSetId) {
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
        z7 z7VarA = z7.a(aa(bizName, frameSetId));
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (z2VarO.a()) {
            return z2VarO.f199952a.B(z2VarO.f199953b);
        }
        return false;
    }

    public boolean fa(String bizName) {
        kotlin.jvm.internal.o.g(bizName, "bizName");
        Set set = k0.f276226a;
        return k0.f276234i.contains(bl0.b.c(bizName));
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        AppExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(this.f392727d);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        AppExplicitBackgroundOwner.INSTANCE.removeLifecycleCallback(this.f392727d);
    }
}
