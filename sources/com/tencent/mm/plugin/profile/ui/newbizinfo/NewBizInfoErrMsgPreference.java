package com.tencent.mm.plugin.profile.ui.newbizinfo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.widget.MMNeat7extView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import w90.e;
import x90.x;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/newbizinfo/NewBizInfoErrMsgPreference;", "Lcom/tencent/mm/ui/base/preference/Preference;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class NewBizInfoErrMsgPreference extends Preference {
    public final String K;

    public NewBizInfoErrMsgPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K = "";
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) throws Exception {
        o.g(view, "view");
        super.F(view);
        View viewFindViewById = view.findViewById(R.id.akk);
        MMNeat7extView mMNeat7extView = (MMNeat7extView) viewFindViewById;
        mMNeat7extView.l(1, 16.0f);
        mMNeat7extView.setTextColor(mMNeat7extView.getResources().getColor(R.color.f36050t8));
        o.f(viewFindViewById, "apply(...)");
        MMNeat7extView mMNeat7extView2 = (MMNeat7extView) viewFindViewById;
        x xVar = (x) n0.c(x.class);
        mMNeat7extView2.b(((e) xVar).Sa(mMNeat7extView2.getContext(), this.K, (int) mMNeat7extView2.getTextSize()));
    }

    public NewBizInfoErrMsgPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = "";
    }
}
