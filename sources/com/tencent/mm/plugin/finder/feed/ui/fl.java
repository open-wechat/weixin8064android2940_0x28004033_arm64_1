package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.c00;
import com.tencent.mm.plugin.finder.feed.i00;
import com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader;
import wq4.a72;

/* loaded from: classes2.dex */
public final class fl implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ FinderTopicFeedUI f104282d;

    public fl(FinderTopicFeedUI finderTopicFeedUI) {
        this.f104282d = finderTopicFeedUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        FinderTopicFeedUI finderTopicFeedUI = this.f104282d;
        c00 c00Var = finderTopicFeedUI.f103834r;
        if (c00Var == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        long j16 = c00Var.f100575r;
        if (j16 <= 0) {
            j16 = finderTopicFeedUI.B;
        } else if (c00Var == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        long j17 = j16;
        int itemId = menuItem.getItemId();
        com.tencent.mm.plugin.finder.assist.r7 r7Var = com.tencent.mm.plugin.finder.assist.r7.f97042a;
        if (itemId == 10002) {
            if (FinderTopicFeedUI.U6(finderTopicFeedUI)) {
                tw4.u7.makeText(finderTopicFeedUI, R.string.f3u, 0).show();
                return;
            }
            FinderTopicFeedUI finderTopicFeedUI2 = this.f104282d;
            c00 c00Var2 = finderTopicFeedUI2.f103834r;
            if (c00Var2 == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            int i17 = c00Var2.f100570m;
            if (i17 != 4) {
                if (c00Var2 == null) {
                    kotlin.jvm.internal.o.o("presenter");
                    throw null;
                }
                String str = c00Var2.f100572o;
                if (c00Var2 == null) {
                    kotlin.jvm.internal.o.o("presenter");
                    throw null;
                }
                if (c00Var2 == null) {
                    kotlin.jvm.internal.o.o("presenter");
                    throw null;
                }
                String strV = c00Var2.v();
                Object[] objArr = new Object[1];
                c00 c00Var3 = finderTopicFeedUI.f103834r;
                if (c00Var3 == null) {
                    kotlin.jvm.internal.o.o("presenter");
                    throw null;
                }
                objArr[0] = com.tencent.mm.plugin.finder.assist.w2.h(c00Var3.f100575r);
                String string = finderTopicFeedUI.getString(R.string.f8n, objArr);
                FinderTopicFeedLoader finderTopicFeedLoader = finderTopicFeedUI.f103836t;
                if (finderTopicFeedLoader != null) {
                    com.tencent.mm.plugin.finder.assist.r7.K(r7Var, finderTopicFeedUI2, str, i17, j17, strV, string, finderTopicFeedLoader.f101803m, 9, "", null, null, null, 3584, null);
                    return;
                } else {
                    kotlin.jvm.internal.o.o("feedLoader");
                    throw null;
                }
            }
            String strT6 = FinderTopicFeedUI.T6(finderTopicFeedUI2);
            c00 c00Var4 = finderTopicFeedUI.f103834r;
            if (c00Var4 == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            int i18 = c00Var4.f100570m;
            if (c00Var4 == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            String strV2 = c00Var4.v();
            Object[] objArr2 = new Object[1];
            c00 c00Var5 = finderTopicFeedUI.f103834r;
            if (c00Var5 == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            objArr2[0] = com.tencent.mm.plugin.finder.assist.w2.h(c00Var5.f100575r);
            String string2 = finderTopicFeedUI.getString(R.string.f8n, objArr2);
            FinderTopicFeedLoader finderTopicFeedLoader2 = finderTopicFeedUI.f103836t;
            if (finderTopicFeedLoader2 == null) {
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
            a72 a72Var = finderTopicFeedLoader2.f101803m;
            i00 i00Var = finderTopicFeedUI.f103835s;
            if (i00Var != null) {
                com.tencent.mm.plugin.finder.assist.r7.K(r7Var, finderTopicFeedUI2, strT6, i18, j17, strV2, string2, a72Var, 49, i00Var.H, null, null, null, 3584, null);
                return;
            } else {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
        }
        if (itemId != 10003) {
            return;
        }
        if (FinderTopicFeedUI.U6(finderTopicFeedUI)) {
            tw4.u7.makeText(finderTopicFeedUI, R.string.f3v, 0).show();
            return;
        }
        FinderTopicFeedUI finderTopicFeedUI3 = this.f104282d;
        c00 c00Var6 = finderTopicFeedUI3.f103834r;
        if (c00Var6 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        int i19 = c00Var6.f100570m;
        if (i19 != 4) {
            if (c00Var6 == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            String str2 = c00Var6.f100572o;
            if (c00Var6 == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            if (c00Var6 == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            String strV3 = c00Var6.v();
            Object[] objArr3 = new Object[1];
            c00 c00Var7 = finderTopicFeedUI.f103834r;
            if (c00Var7 == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            objArr3[0] = com.tencent.mm.plugin.finder.assist.w2.h(c00Var7.f100575r);
            String string3 = finderTopicFeedUI.getString(R.string.f8n, objArr3);
            FinderTopicFeedLoader finderTopicFeedLoader3 = finderTopicFeedUI.f103836t;
            if (finderTopicFeedLoader3 != null) {
                com.tencent.mm.plugin.finder.assist.r7.L(r7Var, finderTopicFeedUI3, str2, i19, j17, strV3, string3, finderTopicFeedLoader3.f101803m, 9, "", null, null, null, 3584, null);
                return;
            } else {
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
        }
        String strT62 = FinderTopicFeedUI.T6(finderTopicFeedUI3);
        c00 c00Var8 = finderTopicFeedUI.f103834r;
        if (c00Var8 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        int i26 = c00Var8.f100570m;
        if (c00Var8 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        String strV4 = c00Var8.v();
        Object[] objArr4 = new Object[1];
        c00 c00Var9 = finderTopicFeedUI.f103834r;
        if (c00Var9 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        objArr4[0] = com.tencent.mm.plugin.finder.assist.w2.h(c00Var9.f100575r);
        String string4 = finderTopicFeedUI.getString(R.string.f8n, objArr4);
        FinderTopicFeedLoader finderTopicFeedLoader4 = finderTopicFeedUI.f103836t;
        if (finderTopicFeedLoader4 == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        a72 a72Var2 = finderTopicFeedLoader4.f101803m;
        i00 i00Var2 = finderTopicFeedUI.f103835s;
        if (i00Var2 != null) {
            com.tencent.mm.plugin.finder.assist.r7.L(r7Var, finderTopicFeedUI3, strT62, i26, j17, strV4, string4, a72Var2, 49, i00Var2.H, null, null, null, 3584, null);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }
}
