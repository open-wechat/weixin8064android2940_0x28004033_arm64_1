package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes3.dex */
public final class vi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f108707d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f108708e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f108709f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi(rk rkVar, int i16, boolean z16) {
        super(0);
        this.f108707d = rkVar;
        this.f108708e = i16;
        this.f108709f = z16;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        rk rkVar = this.f108707d;
        String str = rkVar.f108129r;
        StringBuilder sb6 = new StringBuilder("getGiftListFromCgi resule,:");
        int i16 = this.f108708e;
        sb6.append(i16);
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.s(str, sb6.toString(), null);
        View view = rkVar.f108147z;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin$getGiftListFromCgi$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin$getGiftListFromCgi$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (this.f108709f) {
            oh5.l lVarW1 = rkVar.w1();
            rkVar.J1((List) lVarW1.f319907d, (LinkedHashMap) lVarW1.f319908e);
        } else {
            rkVar.f108141x.setVisibility(0);
            com.tencent.mm.sdk.platformtools.m2.s(rkVar.f108129r, "getGiftListFromCgi fail,:" + i16 + '!', null);
        }
        return oh5.f0.f319900a;
    }
}
