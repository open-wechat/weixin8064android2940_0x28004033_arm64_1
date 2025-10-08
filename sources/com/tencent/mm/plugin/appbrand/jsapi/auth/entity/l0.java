package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import tw4.t4;
import tw4.u7;
import wd1.h1;

/* loaded from: classes8.dex */
public final class l0 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ m0 f75047d;

    /* renamed from: e */
    public final /* synthetic */ int f75048e;

    public l0(m0 m0Var, int i16) {
        this.f75047d = m0Var;
        this.f75048e = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        int i17 = this.f75048e;
        m0 m0Var = this.f75047d;
        if (itemId != 0) {
            if (itemId != 1) {
                return;
            }
            m0Var.getClass();
            Intent intent = new Intent();
            intent.putExtra("0", m0Var.f75057d.getAppId());
            Context context = m0Var.f75054a;
            intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, context.getResources().getString(R.string.d4w));
            intent.putExtra("extra_call_by_appbrand", true);
            intent.putExtra("extra_is_edit_page", true);
            ArrayList arrayList = m0Var.f75058e;
            intent.putExtra("extra_edit_avatar_id", ((h1) arrayList.get(i17)).f390668h);
            intent.putExtra("extra_edit_frefill_avatar_name", ((h1) arrayList.get(i17)).f390662b);
            intent.putExtra("extra_edit_frefill_avatar_icon", ((h1) arrayList.get(i17)).f390667g);
            boolean z16 = context instanceof MMActivity;
            int i18 = m0Var.f75060g;
            if (z16) {
                oq4.l.w((MMActivity) context, ".plugin.webview.ui.tools.CreateAvatarUI", intent, i18, new h0(m0Var, i17));
                return;
            } else {
                ue.h.a(context).f(new i0(m0Var, i17));
                oq4.l.v(context, ".plugin.webview.ui.tools.CreateAvatarUI", intent, i18);
                return;
            }
        }
        l lVar = m0Var.f75061h;
        m0Var.getClass();
        m2.j("WxaUserInfoListOperationController", "[deleteUser] index=" + i17, null);
        if (!w4.s(a3.f181960a)) {
            Context context2 = m0Var.f75054a;
            u7.makeText(context2, context2.getResources().getString(R.string.wu), 1).show();
            if (lVar != null) {
                lVar.onStart();
            }
            if (lVar != null) {
                lVar.a(false);
                return;
            }
            return;
        }
        ArrayList arrayList2 = m0Var.f75058e;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList3.remove(i17);
        Object obj = arrayList2.get(i17);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        h1 h1Var = (h1) obj;
        if (h1Var.f390668h == m0Var.f75059f.get()) {
            ((h1) arrayList3.get(0)).f390666f = true;
        }
        h1Var.f390666f = false;
        m0Var.e(arrayList3);
        x3.h(new c0(lVar));
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new IPCInteger(h1Var.f390668h), b0.class, new e0(m0Var, i17, arrayList3, lVar));
    }
}
