package com.tencent.mm.plugin.profile.ui.newbizinfo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wk5.n0;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/newbizinfo/NewBizInfoNotFollowPreference;", "Lcom/tencent/mm/ui/base/preference/Preference;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class NewBizInfoNotFollowPreference extends Preference {
    public TextView K;
    public final String L;

    public NewBizInfoNotFollowPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L = "";
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        o.g(view, "view");
        super.F(view);
        View viewFindViewById = view.findViewById(R.id.akf);
        o.f(viewFindViewById, "findViewById(...)");
        this.K = (TextView) viewFindViewById;
        String str = this.L;
        if (!n0.K(str)) {
            TextView textView = this.K;
            if (textView != null) {
                textView.setText(str);
            } else {
                o.o("titleTv");
                throw null;
            }
        }
    }

    public NewBizInfoNotFollowPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.L = "";
    }
}
