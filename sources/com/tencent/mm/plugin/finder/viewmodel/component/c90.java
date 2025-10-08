package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;

/* loaded from: classes2.dex */
public final class c90 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f125960d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c90(Context context) {
        super(1);
        this.f125960d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xm2.o9 it = (xm2.o9) obj;
        kotlin.jvm.internal.o.g(it, "it");
        int f118012z = it.getF118012z();
        Context context = this.f125960d;
        if (f118012z == (context != null ? context.hashCode() : -1)) {
            if (it.getIsViewFocused()) {
                FinderThumbPlayerProxy finderThumbPlayerProxy = it instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) it : null;
                if ((finderThumbPlayerProxy == null || finderThumbPlayerProxy.getEnterSeekMode()) ? false : true) {
                    it.setIsShouldPlayResume(true);
                }
            }
            it.setVideoViewFocused(false);
            it.z();
        }
        return Boolean.FALSE;
    }
}
