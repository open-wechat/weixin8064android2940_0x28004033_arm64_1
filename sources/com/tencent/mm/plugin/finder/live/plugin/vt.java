package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import wq4.m21;

/* loaded from: classes3.dex */
public final class vt extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu f108769d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f108770e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f108771f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m21 f108772g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt(bu buVar, int i16, int i17, m21 m21Var) {
        super(0);
        this.f108769d = buVar;
        this.f108770e = i16;
        this.f108771f = i17;
        this.f108772g = m21Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        bu buVar = this.f108769d;
        if (buVar.u0() == 0) {
            if (this.f108770e == 0 && this.f108771f == 0) {
                buVar.z1(this.f108772g, false);
            } else {
                buVar.I.setVisibility(0);
                buVar.P.setVisibility(8);
                buVar.Y.setVisibility(8);
                buVar.M.setVisibility(8);
                View view = buVar.L;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveKTVMemberListPlugin", "onGetLiveOnlineMemberFail", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveKTVMemberListPlugin", "onGetLiveOnlineMemberFail", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                com.tencent.mm.sdk.platformtools.m2.j(buVar.f106153r, "onGetLiveOnlineByRoomFail", null);
            }
        }
        return oh5.f0.f319900a;
    }
}
