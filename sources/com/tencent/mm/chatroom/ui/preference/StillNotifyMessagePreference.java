package com.tencent.mm.chatroom.ui.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.widget.MMTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wk5.n0;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u0004\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/chatroom/ui/preference/StillNotifyMessagePreference;", "Lcom/tencent/mm/ui/base/preference/Preference;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ui-chatroom_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class StillNotifyMessagePreference extends Preference {
    public View K;
    public String L;
    public MMTextView M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StillNotifyMessagePreference(Context context) {
        super(context);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        this.M = (MMTextView) view.findViewById(R.id.tyc);
        T();
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        if (this.K == null) {
            View viewG = super.G(viewGroup);
            View viewFindViewById = viewG.findViewById(R.id.cgi);
            o.e(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
            viewGroup2.removeAllViews();
            View.inflate(this.f186180d, R.layout.e_n, viewGroup2);
            this.K = viewG;
        }
        return this.K;
    }

    public final void T() {
        String str = this.L;
        if (str == null || n0.K(str)) {
            MMTextView mMTextView = this.M;
            if (mMTextView == null) {
                return;
            }
            mMTextView.setVisibility(8);
            return;
        }
        MMTextView mMTextView2 = this.M;
        if (mMTextView2 != null) {
            mMTextView2.setVisibility(0);
        }
        MMTextView mMTextView3 = this.M;
        if (mMTextView3 == null) {
            return;
        }
        mMTextView3.setText(this.L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StillNotifyMessagePreference(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StillNotifyMessagePreference(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.G = R.layout.byv;
    }
}
