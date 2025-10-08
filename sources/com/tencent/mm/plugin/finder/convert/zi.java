package com.tencent.mm.plugin.finder.convert;

/* loaded from: classes2.dex */
public class zi extends mj {

    /* renamed from: r, reason: collision with root package name */
    public final String f99404r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi(String query, ql2.b itemViewConfig) {
        super(0, itemViewConfig, null, null, 13, null);
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(itemViewConfig, "itemViewConfig");
        this.f99404r = query;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // com.tencent.mm.plugin.finder.convert.mj, c75.r
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r7, com.tencent.mm.plugin.finder.model.BaseFinderFeed r8, int r9, int r10, boolean r11, java.util.List r12) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.o.g(r7, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.o.g(r8, r0)
            super.h(r7, r8, r9, r10, r11, r12)
            java.lang.String r9 = r6.f99404r
            boolean r9 = com.tencent.mm.sdk.platformtools.x8.K0(r9)
            java.lang.String r10 = ""
            if (r9 == 0) goto L21
            com.tencent.mm.plugin.finder.storage.FinderItem r9 = r8.getFeedObject()
            java.lang.String r9 = r9.getDescription()
        L1f:
            r1 = r9
            goto L36
        L21:
            com.tencent.mm.plugin.finder.storage.FinderItem r9 = r8.getFeedObject()
            com.tencent.mm.protocal.protobuf.FinderObject r9 = r9.getFeedObject()
            com.tencent.mm.protocal.protobuf.FinderObjectDesc r9 = r9.getObjectDesc()
            if (r9 == 0) goto L35
            java.lang.String r9 = r9.getDescription()
            if (r9 != 0) goto L1f
        L35:
            r1 = r10
        L36:
            r9 = 2131307174(0x7f092aa6, float:1.8232568E38)
            android.view.View r9 = r7.n(r9)
            android.widget.TextView r9 = (android.widget.TextView) r9
            java.lang.Class<x90.x> r11 = x90.x.class
            bv4.m r12 = bv4.n0.c(r11)
            x90.x r12 = (x90.x) r12
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            com.tencent.mm.plugin.finder.search.k4 r2 = com.tencent.mm.plugin.finder.search.k4.f118307a
            b32.s1 r8 = r8.getContact()
            if (r8 == 0) goto L56
            java.lang.String r8 = r8.G0()
            goto L57
        L56:
            r8 = r10
        L57:
            android.text.Spanned r8 = r2.c(r8, r10)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            float r10 = r9.getTextSize()
            w90.e r12 = (w90.e) r12
            r12.getClass()
            android.text.SpannableString r8 = com.tencent.mm.pluginsdk.ui.span.a0.n(r0, r8, r10)
            r9.setText(r8)
            r8 = 2131304610(0x7f0920a2, float:1.8227367E38)
            android.view.View r7 = r7.n(r8)
            android.widget.TextView r7 = (android.widget.TextView) r7
            int r3 = com.tencent.mm.plugin.finder.search.k4.f118308b
            if (r7 != 0) goto L7b
            goto La4
        L7b:
            bv4.m r8 = bv4.n0.c(r11)
            x90.x r8 = (x90.x) r8
            android.content.Context r9 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.text.TextPaint r10 = r7.getPaint()
            java.lang.String r11 = "getPaint(...)"
            kotlin.jvm.internal.o.f(r10, r11)
            java.lang.String r4 = ""
            r5 = 0
            r0 = r2
            r2 = r10
            android.text.Spanned r10 = r0.b(r1, r2, r3, r4, r5)
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            w90.e r8 = (w90.e) r8
            r8.getClass()
            r8 = 0
            android.text.SpannableString r8 = com.tencent.mm.pluginsdk.ui.span.a0.n(r9, r10, r8)
            r7.setText(r8)
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.zi.h(c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed, int, int, boolean, java.util.List):void");
    }
}
