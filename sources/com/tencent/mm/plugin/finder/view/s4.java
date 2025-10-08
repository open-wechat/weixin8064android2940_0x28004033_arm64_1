package com.tencent.mm.plugin.finder.view;

import android.content.Intent;
import com.tencent.mm.plugin.finder.feed.ui.FinderCommentUI;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class s4 {

    /* renamed from: i */
    public static final q4 f124977i = new q4(null);

    /* renamed from: j */
    public static final ConcurrentHashMap f124978j = new ConcurrentHashMap();

    /* renamed from: k */
    public static final ConcurrentHashMap f124979k = new ConcurrentHashMap();

    /* renamed from: a */
    public FinderCommentDrawer f124980a;

    /* renamed from: b */
    public MMFragmentActivity f124981b;

    /* renamed from: c */
    public final n4 f124982c;

    /* renamed from: d */
    public o4 f124983d;

    /* renamed from: e */
    public CommentDrawerContract.CloseDrawerCallback f124984e;

    /* renamed from: f */
    public boolean f124985f;

    /* renamed from: g */
    public long f124986g;

    /* renamed from: h */
    public int f124987h;

    public s4() {
        this.f124982c = null;
    }

    public static void c(s4 s4Var, FinderItem feedObj, boolean z16, long j16, boolean z17, boolean z18, ld0 ld0Var, boolean z19, int i16, CommentDrawerContract.CloseDrawerCallback closeDrawerCallback, boolean z26, long j17, int i17, int i18, String str, int i19, int i26, Object obj) {
        boolean z27 = (i26 & 2) != 0 ? false : z16;
        long j18 = (i26 & 4) != 0 ? 0L : j16;
        boolean z28 = (i26 & 8) != 0 ? false : z17;
        boolean z29 = (i26 & 16) != 0 ? true : z18;
        ld0 ld0Var2 = (i26 & 32) != 0 ? null : ld0Var;
        boolean z36 = (i26 & 64) != 0 ? false : z19;
        int i27 = (i26 & 128) != 0 ? 0 : i16;
        CommentDrawerContract.CloseDrawerCallback closeDrawerCallback2 = (i26 & 256) != 0 ? null : closeDrawerCallback;
        boolean z37 = (i26 & 512) != 0 ? false : z26;
        long j19 = (i26 & 1024) != 0 ? 1000L : j17;
        int i28 = (i26 & 2048) != 0 ? 0 : i17;
        int i29 = (i26 & 4096) != 0 ? 0 : i18;
        String str2 = (i26 & 8192) != 0 ? null : str;
        int i36 = (i26 & 16384) != 0 ? 0 : i19;
        s4Var.getClass();
        kotlin.jvm.internal.o.g(feedObj, "feedObj");
        s4Var.f124984e = closeDrawerCallback2;
        if (((Number) a20.f118939a.m().p()).intValue() != 1) {
            MMFragmentActivity mMFragmentActivity = s4Var.f124981b;
            if (mMFragmentActivity != null) {
                androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(mMFragmentActivity).a(mb3.b.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                d05.e.launchUI$default((d05.e) c1VarA, null, null, new r4(s4Var, feedObj, null), 3, null);
            }
            FinderCommentDrawer finderCommentDrawer = s4Var.f124980a;
            if (finderCommentDrawer != null) {
                finderCommentDrawer.setOnCloseDrawerCallback(closeDrawerCallback2);
            }
            FinderCommentDrawer finderCommentDrawer2 = s4Var.f124980a;
            if (finderCommentDrawer2 != null) {
                FinderCommentDrawer.v(finderCommentDrawer2, feedObj, z27, j18, z28, z29, ld0Var2, false, z36, i27, z37, j19, i28, i29, str2, i36, 64, null);
                return;
            }
            return;
        }
        MMFragmentActivity mMFragmentActivity2 = s4Var.f124981b;
        n4 n4Var = s4Var.f124982c;
        if (n4Var == null || mMFragmentActivity2 == null) {
            return;
        }
        s4Var.f124983d = new o4(feedObj, z27, j18, z28, z29, ld0Var2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConcurrentHashMap concurrentHashMap = f124978j;
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        o4 o4Var = s4Var.f124983d;
        if (o4Var == null) {
            kotlin.jvm.internal.o.o("drawerOpenData");
            throw null;
        }
        concurrentHashMap.put(lValueOf, new oh5.l(n4Var, o4Var));
        Long lValueOf2 = Long.valueOf(jCurrentTimeMillis);
        o4 o4Var2 = s4Var.f124983d;
        if (o4Var2 == null) {
            kotlin.jvm.internal.o.o("drawerOpenData");
            throw null;
        }
        concurrentHashMap.put(lValueOf2, new oh5.l(n4Var, o4Var2));
        Intent intent = new Intent();
        intent.putExtra("COMMENT_REQUEST_KEY", jCurrentTimeMillis);
        intent.putExtra("FROM_MSG", s4Var.f124985f);
        intent.putExtra("MENTION_ID", s4Var.f124986g);
        intent.putExtra("MENTION_CREATE_TIME", s4Var.f124987h);
        jz.f126821y1.c(mMFragmentActivity2, intent);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).getClass();
        intent.setClass(mMFragmentActivity2, FinderCommentUI.class);
        mMFragmentActivity2.startActivityForResult(intent, 500);
        mMFragmentActivity2.overridePendingTransition(0, 0);
    }

    public final void a() {
        FinderCommentDrawer finderCommentDrawer = this.f124980a;
        if (finderCommentDrawer != null) {
            finderCommentDrawer.u();
        }
    }

    public final boolean b() {
        FinderCommentDrawer finderCommentDrawer = this.f124980a;
        if (finderCommentDrawer != null) {
            return finderCommentDrawer.q();
        }
        return false;
    }

    public s4(int i16, boolean z16, CommentDrawerContract.CloseDrawerCallback closeDrawerCallback, int i17, kotlin.jvm.internal.i iVar) {
        this.f124982c = new n4(i16, (i17 & 2) != 0 ? false : z16);
    }
}
