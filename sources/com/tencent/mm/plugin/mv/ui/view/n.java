package com.tencent.mm.plugin.mv.ui.view;

import android.graphics.Bitmap;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class n extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FrameListView2 f143086d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cc4.a f143087e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(FrameListView2 frameListView2, cc4.a aVar) {
        super(2);
        this.f143086d = frameListView2;
        this.f143087e = aVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        Bitmap bitmap = (Bitmap) obj2;
        FrameListView2 frameListView2 = this.f143086d;
        String str = frameListView2.f142782d;
        StringBuilder sb6 = new StringBuilder("setTrackInfo: ");
        sb6.append(jLongValue);
        sb6.append(", ");
        l65.k kVar = frameListView2.f142795t;
        int i16 = 0;
        sb6.append(kVar != null ? kVar.hashCode() : 0);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        for (Object obj3 : this.f143087e.f22833g) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            if (((cc4.m) obj3).f22880a == jLongValue && i16 >= 0) {
                LinkedList linkedList = frameListView2.f142785g;
                if (i16 < linkedList.size()) {
                    linkedList.set(i16, bitmap);
                    frameListView2.postInvalidate();
                }
            }
            i16 = i17;
        }
        return oh5.f0.f319900a;
    }
}
