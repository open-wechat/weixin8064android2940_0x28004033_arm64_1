package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import wq4.m21;

/* loaded from: classes3.dex */
public final class tw extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yw f108466d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f108467e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f108468f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m21 f108469g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tw(yw ywVar, int i16, int i17, m21 m21Var) {
        super(0);
        this.f108466d = ywVar;
        this.f108467e = i16;
        this.f108468f = i17;
        this.f108469g = m21Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        yw ywVar = this.f108466d;
        if (ywVar.u0() == 0) {
            if (this.f108467e == 0 && this.f108468f == 0) {
                ywVar.u1(this.f108469g, false);
            } else {
                ywVar.D.setVisibility(0);
                ywVar.I.setVisibility(8);
                ywVar.S.setVisibility(8);
                ywVar.G.setVisibility(8);
                View view = ywVar.F;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMemberListPlugin", "onGetLiveOnlineMemberFail", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMemberListPlugin", "onGetLiveOnlineMemberFail", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                com.tencent.mm.sdk.platformtools.m2.j(ywVar.f109176q, "onGetLiveOnlineByRoomFail", null);
            }
        }
        return oh5.f0.f319900a;
    }
}
