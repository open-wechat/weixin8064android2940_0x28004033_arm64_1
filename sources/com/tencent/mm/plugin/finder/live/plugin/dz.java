package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class dz implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oz f106446d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f106447e;

    public dz(oz ozVar, ViewGroup viewGroup) {
        this.f106446d = ozVar;
        this.f106447e = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String string;
        ul2.t tVar;
        ul2.u uVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveNewVisitorPostPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        oz ozVar = this.f106446d;
        boolean z16 = true;
        if (!((zd2.e0) ozVar.P0(zd2.e0.class)).D3()) {
            boolean z17 = ((zd2.v0) ozVar.P0(zd2.v0.class)).f444214s;
            ViewGroup viewGroup = this.f106447e;
            if (!z17 || !((zd2.v0) ozVar.P0(zd2.v0.class)).f444226u) {
                String str = ((zd2.v0) ozVar.P0(zd2.v0.class)).f444220t;
                if (str == null || str.length() == 0) {
                    String str2 = ((zd2.v0) ozVar.P0(zd2.v0.class)).f444238w;
                    if (str2 != null && str2.length() != 0) {
                        z16 = false;
                    }
                    string = !z16 ? ((zd2.v0) ozVar.P0(zd2.v0.class)).f444238w : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eby);
                } else {
                    string = ((zd2.v0) ozVar.P0(zd2.v0.class)).f444220t;
                }
                tw4.u7.g(viewGroup.getContext(), string);
            } else if (kotlin.jvm.internal.o.b(ozVar.f107763s.getText(), ozVar.A)) {
                tw4.u7.f(viewGroup.getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d_h), mz.f107486a);
            } else {
                Bundle bundle = new Bundle();
                bundle.putBoolean("PARAM_IS_ENTERING_COMMENT", true);
                bundle.putString("PARAM_FINDER_LIVE_AUTO_INPUT_MSG", ozVar.f107766v);
                bundle.putInt("PARAM_FINDER_LIVE_INPUT_SOURCE", ozVar.x1() ? 2 : 1);
                ozVar.f107760p.statusChange(aj0.b.X, bundle);
                ozVar.D1();
                com.tencent.mm.sdk.platformtools.m2.j(ozVar.f107761q, "[input-auto-wording] loc2 text = " + ozVar.f107766v, null);
            }
        } else if (oz.s1(ozVar)) {
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("PARAM_IS_ENTERING_COMMENT", true);
            bundle2.putString("PARAM_FINDER_LIVE_AUTO_INPUT_MSG", ozVar.f107766v);
            bundle2.putInt("PARAM_FINDER_LIVE_INPUT_SOURCE", ozVar.x1() ? 2 : 1);
            ozVar.f107760p.statusChange(aj0.b.X, bundle2);
            ozVar.D1();
            com.tencent.mm.sdk.platformtools.m2.j(ozVar.f107761q, "[input-auto-wording] text = " + ozVar.f107766v, null);
        }
        if (((zd2.v0) ozVar.P0(zd2.v0.class)).C4() && (tVar = (ul2.t) ozVar.W0(ul2.t.class)) != null && (uVar = tVar.f374017r) != null) {
            uVar.a();
            uVar.c(TXLiveConstants.PLAY_EVT_VOD_LOADING_END);
        }
        ozVar.f107766v = "";
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveNewVisitorPostPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
