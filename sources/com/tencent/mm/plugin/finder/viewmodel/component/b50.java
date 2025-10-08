package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class b50 {
    public b50(kotlin.jvm.internal.i iVar) {
    }

    public final String a(Context context, float f16) {
        kotlin.jvm.internal.o.g(context, "context");
        if (f16 == 0.5f) {
            String string = context.getString(R.string.gua);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        if (f16 == 1.0f) {
            String string2 = context.getString(R.string.gue);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            return string2;
        }
        if (f16 == 1.25f) {
            String string3 = context.getString(R.string.m1x);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            return string3;
        }
        if (f16 == 1.5f) {
            String string4 = context.getString(R.string.guc);
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            return string4;
        }
        if (f16 == 2.0f) {
            String string5 = context.getString(R.string.gud);
            kotlin.jvm.internal.o.f(string5, "getString(...)");
            return string5;
        }
        if (f16 == 3.0f) {
            String string6 = context.getString(R.string.f48351mc1);
            kotlin.jvm.internal.o.f(string6, "getString(...)");
            return string6;
        }
        String string7 = context.getString(R.string.gue);
        kotlin.jvm.internal.o.f(string7, "getString(...)");
        return string7;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String b(androidx.recyclerview.widget.RecyclerView r5) {
        /*
            r4 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.o.g(r5, r0)
            android.content.Context r0 = r5.getContext()
            kotlin.jvm.internal.o.d(r0)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r5.getLayoutManager()
            boolean r2 = r1 instanceof com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager
            r3 = 0
            if (r2 == 0) goto L18
            com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager r1 = (com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager) r1
            goto L19
        L18:
            r1 = r3
        L19:
            if (r1 == 0) goto L4d
            int r1 = r1.w()
            r2 = 0
            androidx.recyclerview.widget.h3 r5 = r5.p0(r1, r2)
            boolean r1 = r5 instanceof c75.s0
            if (r1 == 0) goto L2b
            c75.s0 r5 = (c75.s0) r5
            goto L2c
        L2b:
            r5 = r3
        L2c:
            if (r5 == 0) goto L4d
            r1 = 2131304498(0x7f092032, float:1.822714E38)
            android.view.View r5 = r5.n(r1)
            com.tencent.mm.plugin.finder.video.FinderVideoLayout r5 = (com.tencent.mm.plugin.finder.video.FinderVideoLayout) r5
            if (r5 == 0) goto L3e
            xm2.o9 r5 = r5.getVideoView()
            goto L3f
        L3e:
            r5 = r3
        L3f:
            boolean r1 = r5 instanceof com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy
            if (r1 == 0) goto L46
            r3 = r5
            com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy r3 = (com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy) r3
        L46:
            if (r3 == 0) goto L4d
            float r5 = r3.getPlaySpeedRatio()
            goto L4f
        L4d:
            r5 = 1065353216(0x3f800000, float:1.0)
        L4f:
            java.lang.String r5 = r4.a(r0, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.b50.b(androidx.recyclerview.widget.RecyclerView):java.lang.String");
    }

    public final int c(float f16) {
        if (f16 == 0.5f) {
            return R.raw.icons_outlined_channels_play_quickly_0_5;
        }
        if (!(f16 == 1.0f)) {
            if (f16 == 1.5f) {
                return R.raw.icons_outlined_channels_play_quickly_1_5;
            }
            if (f16 == 2.0f) {
                return R.raw.icons_outlined_channels_play_quickly_2;
            }
        }
        return R.raw.icons_outlined_channels_play_quickly_1;
    }
}
