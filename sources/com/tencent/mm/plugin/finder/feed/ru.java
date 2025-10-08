package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class ru {
    public ru(kotlin.jvm.internal.i iVar) {
    }

    public final String a(int i16) {
        return i16 > 99 ? "99+" : String.valueOf(i16);
    }

    public final CharSequence b(Context context, int i16, int i17, int i18, int i19) throws Resources.NotFoundException {
        if (i16 == 1 && i17 == 0 && i18 == 0) {
            String string = context.getResources().getString(R.string.eo8);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        if (i16 > 1 && i17 == 0 && i18 == 0) {
            String string2 = context.getResources().getString(R.string.eo1, a(i16));
            kotlin.jvm.internal.o.d(string2);
            return string2;
        }
        if (i16 >= 1 && i17 == 0 && i18 > 0) {
            String string3 = context.getResources().getString(R.string.eno, a(i19));
            kotlin.jvm.internal.o.d(string3);
            return string3;
        }
        if ((i16 < 1 && i18 <= 0) || i17 <= 0) {
            return "";
        }
        int dimension = (int) context.getResources().getDimension(R.dimen.cn);
        String string4 = context.getResources().getString(R.string.er1, a(i17));
        kotlin.jvm.internal.o.f(string4, "getString(...)");
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        return j42.q0.i(string4, context2, '#', R.raw.icons_filled_channels_like_bold, R.color.BW_100_Alpha_0_8, dimension, dimension);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int c() throws android.content.res.Resources.NotFoundException {
        /*
            r9 = this;
            rg0.b0 r0 = rg0.j1.u()
            com.tencent.mm.storage.r2 r0 = r0.d()
            com.tencent.mm.storage.y2 r1 = com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_COMMENT_INT_SYNC
            r2 = 0
            int r7 = r0.r(r1, r2)
            rg0.b0 r0 = rg0.j1.u()
            com.tencent.mm.storage.r2 r0 = r0.d()
            com.tencent.mm.storage.y2 r1 = com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_LIKE_INT_SYNC
            int r0 = r0.r(r1, r2)
            rg0.b0 r1 = rg0.j1.u()
            com.tencent.mm.storage.r2 r1 = r1.d()
            com.tencent.mm.storage.y2 r3 = com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_OBJECT_LIEK_LIKE_INT_SYNC
            int r1 = r1.r(r3, r2)
            rg0.b0 r3 = rg0.j1.u()
            com.tencent.mm.storage.r2 r3 = r3.d()
            com.tencent.mm.storage.y2 r4 = com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_OBJECT_RECOMMEND_LIKE_INT_SYNC
            int r3 = r3.r(r4, r2)
            rg0.b0 r4 = rg0.j1.u()
            com.tencent.mm.storage.r2 r4 = r4.d()
            com.tencent.mm.storage.y2 r5 = com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_FRIEND_RECOMMEND_INT_SYNC
            int r5 = r4.r(r5, r2)
            int r0 = r0 + r1
            int r6 = r0 + r3
            int r0 = r7 + r6
            int r8 = r0 + r5
            android.text.TextPaint r0 = new android.text.TextPaint
            r0.<init>()
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r3 = 14
            int r1 = is4.a.b(r1, r3)
            float r1 = (float) r1
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
            float r3 = is4.a.q(r3)
            float r1 = r1 * r3
            r0.setTextSize(r1)
            r1 = 1061997773(0x3f4ccccd, float:0.8)
            com.tencent.mm.ui.oj.o0(r0, r1)
            if (r8 <= 0) goto L84
            android.content.Context r4 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.o.f(r4, r1)
            r3 = r9
            java.lang.CharSequence r1 = r3.d(r4, r5, r6, r7, r8)
            java.lang.String r1 = r1.toString()
            float r1 = r0.measureText(r1)
            int r1 = (int) r1
            goto L85
        L84:
            r1 = r2
        L85:
            com.tencent.mm.plugin.finder.extension.reddot.k9 r3 = com.tencent.mm.plugin.finder.extension.reddot.k9.f99846a
            androidx.lifecycle.j0 r3 = com.tencent.mm.plugin.finder.extension.reddot.k9.A
            java.lang.Object r3 = r3.getValue()
            com.tencent.mm.plugin.finder.extension.reddot.j9 r3 = (com.tencent.mm.plugin.finder.extension.reddot.j9) r3
            if (r3 == 0) goto L97
            r4 = 1
            boolean r3 = r3.f99557a
            if (r3 != r4) goto L97
            goto L98
        L97:
            r4 = r2
        L98:
            if (r4 == 0) goto Lb1
            android.content.Context r2 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131767475(0x7f1030b3, float:1.916617E38)
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "getString(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            float r0 = r0.measureText(r2)
            int r2 = (int) r0
        Lb1:
            if (r1 <= r2) goto Lb5
            r0 = r1
            goto Lb6
        Lb5:
            r0 = r2
        Lb6:
            com.tencent.mm.plugin.finder.feed.ru r3 = com.tencent.mm.plugin.finder.feed.yx.E1
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "bubbleWidth :"
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r1 = " privateMsgWidth:"
            r3.append(r1)
            r3.append(r2)
            java.lang.String r1 = " width:"
            r3.append(r1)
            r3.append(r0)
            java.lang.String r1 = r3.toString()
            r2 = 0
            java.lang.String r3 = "FinderTimelinePresenter"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r2)
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165395(0x7f0700d3, float:1.7945006E38)
            float r1 = r1.getDimension(r2)
            int r1 = (int) r1
            android.content.Context r2 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131166957(0x7f0706ed, float:1.7948174E38)
            float r2 = r2.getDimension(r3)
            int r2 = (int) r2
            if (r0 <= r1) goto Lfc
            int r2 = r2 + r0
            int r2 = r2 - r1
        Lfc:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ru.c():int");
    }

    public final CharSequence d(Context context, int i16, int i17, int i18, int i19) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        if (i17 == 0) {
            if (i16 > 0) {
                return b(context, i16, i17, i18, i19);
            }
            String string = context.getResources().getString(R.string.eno, a(i18));
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        if (i18 == 0) {
            if (i16 > 0) {
                return b(context, i16, i17, i18, i19);
            }
            int dimension = (int) context.getResources().getDimension(R.dimen.cn);
            String string2 = context.getResources().getString(R.string.eny, a(i17));
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            return j42.q0.i(string2, context2, '#', R.raw.icons_filled_channels_like_bold, R.color.BW_100_Alpha_0_8, dimension, dimension);
        }
        if (i16 > 0) {
            return b(context, i16, i17, i18, i19);
        }
        int dimension2 = (int) context.getResources().getDimension(R.dimen.cn);
        String string3 = context.getResources().getString(R.string.er1, a(i19));
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        return j42.q0.i(string3, context3, '#', R.raw.icons_filled_channels_like_bold, R.color.BW_100_Alpha_0_8, dimension2, dimension2);
    }
}
