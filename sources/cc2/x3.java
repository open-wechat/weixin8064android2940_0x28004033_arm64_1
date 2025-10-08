package cc2;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class x3 extends dc2.c {

    /* renamed from: h */
    public final String f22781h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22781h = k() ? "anchorlive.more.commentmanage.sensitivity" : "startlive.more.commentmanage.sensitivity";
    }

    @Override // dc2.e
    public String g() {
        return this.f22781h;
    }

    @Override // dc2.c, dc2.e
    public boolean l() {
        return true;
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 moreCommentSettingBottomSheet, Integer num) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(moreCommentSettingBottomSheet, "moreCommentSettingBottomSheet");
        View viewFindViewById = moreCommentSettingBottomSheet.f125216f.findViewById(R.id.hy1);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new w3(p8Var, moreCommentSettingBottomSheet, this));
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.h4 h4Var = yc2.h0.f433913i;
        ((yc2.h0) mVarC).Nc("live_sensitive_word_button", "view_exp", null);
    }

    @Override // dc2.c
    public Integer r() {
        return Integer.valueOf(R.id.mmr);
    }
}
