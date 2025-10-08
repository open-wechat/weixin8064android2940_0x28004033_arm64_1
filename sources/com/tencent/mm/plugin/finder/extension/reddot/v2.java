package com.tencent.mm.plugin.finder.extension.reddot;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.newtips.NormalIconNewTipPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class v2 {

    /* renamed from: a, reason: collision with root package name */
    public final pp2.z8 f100171a;

    public v2(pp2.z8 redDotManager) {
        kotlin.jvm.internal.o.g(redDotManager, "redDotManager");
        this.f100171a = redDotManager;
    }

    public final boolean a() {
        boolean z16;
        boolean z17;
        View viewH;
        Activity activity;
        ListView listView;
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        ListAdapter adapter = (weakReferenceK == null || (activity = (Activity) weakReferenceK.get()) == null || (listView = (ListView) activity.findViewById(R.id.list)) == null) ? null : listView.getAdapter();
        com.tencent.mm.ui.base.preference.h0 h0Var = adapter instanceof com.tencent.mm.ui.base.preference.h0 ? (com.tencent.mm.ui.base.preference.h0) adapter : null;
        Preference preferenceH = h0Var != null ? h0Var.h("find_friends_by_finder") : null;
        NormalIconNewTipPreference normalIconNewTipPreference = preferenceH instanceof NormalIconNewTipPreference ? (NormalIconNewTipPreference) preferenceH : null;
        View viewFindViewById = (normalIconNewTipPreference == null || (viewH = normalIconNewTipPreference.h()) == null) ? null : viewH.findViewById(R.id.widget_frame);
        Rect rect = new Rect();
        if (viewFindViewById != null && viewFindViewById.isShown()) {
            if (viewFindViewById != null && viewFindViewById.getGlobalVisibleRect(rect)) {
                if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                    z16 = true;
                } else {
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                    z16 = false;
                }
                if (z16 || vs4.c.a()) {
                    z17 = true;
                } else {
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    z17 = false;
                }
                if (z17) {
                    com.tencent.mm.sdk.platformtools.m2.j("findEntranceVisible", "visibleRect=" + rect, null);
                }
                if (rect.width() > 0 && rect.height() > 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
