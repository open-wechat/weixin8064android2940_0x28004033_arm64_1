package cc2;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class q extends dc2.c {

    /* renamed from: h */
    public final String f22566h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22566h = k() ? "anchorlive.more.commentmanage.assistant" : "startlive.more.commentmanage.assistant";
    }

    @Override // dc2.e
    public String g() {
        return this.f22566h;
    }

    @Override // dc2.c, dc2.e
    public boolean l() {
        return true;
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 moreCommentSettingBottomSheet, Integer num) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(moreCommentSettingBottomSheet, "moreCommentSettingBottomSheet");
        View viewFindViewById = moreCommentSettingBottomSheet.f125216f.findViewById(R.id.hw4);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new p(p8Var, moreCommentSettingBottomSheet, this));
        }
    }

    @Override // dc2.c
    public Integer r() {
        return Integer.valueOf(R.id.c7l);
    }
}
