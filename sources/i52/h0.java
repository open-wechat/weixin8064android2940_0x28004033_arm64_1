package i52;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderProfileCardFragment;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileCardFragment f267070d;

    /* renamed from: e */
    public final /* synthetic */ Context f267071e;

    public h0(FinderProfileCardFragment finderProfileCardFragment, Context context) {
        this.f267070d = finderProfileCardFragment;
        this.f267071e = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderProfileCardFragment finderProfileCardFragment = this.f267070d;
        y32.a0 a0Var = finderProfileCardFragment.f104299q;
        if (a0Var == null) {
            kotlin.jvm.internal.o.o("binding");
            throw null;
        }
        WeImageView finderSelfNicknameArrow = a0Var.f429082j;
        kotlin.jvm.internal.o.f(finderSelfNicknameArrow, "finderSelfNicknameArrow");
        y32.a0 a0Var2 = finderProfileCardFragment.f104299q;
        if (a0Var2 == null) {
            kotlin.jvm.internal.o.o("binding");
            throw null;
        }
        TextView finderNickTv = a0Var2.f429081i;
        kotlin.jvm.internal.o.f(finderNickTv, "finderNickTv");
        int i16 = ah0.v.s(finderSelfNicknameArrow)[0] - ah0.v.s(finderNickTv)[0];
        if (finderProfileCardFragment.f104299q == null) {
            kotlin.jvm.internal.o.o("binding");
            throw null;
        }
        float measuredWidth = (i16 - r4.f429074b.getMeasuredWidth()) - this.f267071e.getResources().getDimension(R.dimen.bl);
        if (finderProfileCardFragment.f104299q == null) {
            kotlin.jvm.internal.o.o("binding");
            throw null;
        }
        if (r4.f429081i.getMeasuredWidth() > measuredWidth) {
            y32.a0 a0Var3 = finderProfileCardFragment.f104299q;
            if (a0Var3 == null) {
                kotlin.jvm.internal.o.o("binding");
                throw null;
            }
            if (a0Var3 == null) {
                kotlin.jvm.internal.o.o("binding");
                throw null;
            }
            TextView textView = a0Var3.f429081i;
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.width = (int) measuredWidth;
            textView.setLayoutParams(layoutParams);
        }
    }
}
