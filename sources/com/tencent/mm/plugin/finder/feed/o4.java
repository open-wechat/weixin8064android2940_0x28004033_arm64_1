package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.view.FinderCommentEditText;
import java.util.Map;

/* loaded from: classes2.dex */
public final class o4 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f102758a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b7 f102759b;

    public o4(long j16, b7 b7Var) {
        this.f102758a = j16;
        this.f102759b = b7Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[2];
        lVarArr[0] = new oh5.l("comment_id", ah0.v.t(this.f102758a));
        FinderCommentEditText finderCommentEditTextD0 = this.f102759b.d0();
        lVarArr[1] = new oh5.l("comment_action_type", Integer.valueOf((finderCommentEditTextD0 != null ? finderCommentEditTextD0.getTag() : null) != null ? 1 : 0));
        return ph5.c1.j(lVarArr);
    }
}
