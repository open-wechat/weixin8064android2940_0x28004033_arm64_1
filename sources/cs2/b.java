package cs2;

import android.content.Context;
import android.content.Intent;
import as2.h;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyAcceptUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import e10.n;
import fb0.e;
import g70.f;
import h70.j;
import kotlin.jvm.internal.o;
import oh5.l;
import rg0.j1;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a */
    public static final b f205719a = new b();

    public final void a(Context context, int i16, boolean z16, n callback) {
        o.g(context, "context");
        o.g(callback, "callback");
        if (((f) ((j) n0.c(j.class))).ya(context)) {
            m2.s("MicroMsg.ForceNotifyPermissionUtil", "checkPermission already granted", null);
            callback.a(true);
            return;
        }
        y2 y2Var = i16 == 2 ? y2.USERINFO_FORCE_NOTIFY_PERMISSION_LIVE_POP_COUNT_INT_SYNC : null;
        if (y2Var != null) {
            int iR = j1.u().d().r(y2Var, 0);
            if (iR >= 1) {
                callback.a(false);
                return;
            }
            j1.u().d().x(y2Var, Integer.valueOf(iR + 1));
        }
        a aVar = new a(callback, context);
        l lVar = i16 != 1 ? i16 != 2 ? i16 != 3 ? new l(context.getString(R.string.ff4), context.getString(R.string.ff1)) : new l(context.getString(R.string.ff4), context.getString(R.string.ff3)) : new l(context.getString(R.string.ff5), context.getString(R.string.ff2)) : new l(context.getString(R.string.ff4), context.getString(R.string.ff1));
        String title = (String) lVar.f319907d;
        String warningContent = (String) lVar.f319908e;
        h hVar = ForceNotifyAcceptUI.f129133g;
        String strA = po4.a.a();
        o.f(strA, "getMessageChannelIdUse(...)");
        o.g(title, "title");
        o.g(warningContent, "warningContent");
        ForceNotifyAcceptUI.f129133g = aVar;
        Intent intent = new Intent(context, (Class<?>) ForceNotifyAcceptUI.class);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, title);
        intent.putExtra("warning_content", warningContent);
        if (z16) {
            intent.addFlags(805306368);
        }
        e eVar = (e) n0.c(e.class);
        String canonicalName = ForceNotifyAcceptUI.class.getCanonicalName();
        o.d(canonicalName);
        ((eb0.a) eVar).getClass();
        v55.e.a(context, intent, warningContent, canonicalName, false, strA, false);
    }
}
