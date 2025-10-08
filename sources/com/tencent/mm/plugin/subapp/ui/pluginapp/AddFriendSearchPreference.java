package com.tencent.mm.plugin.subapp.ui.pluginapp;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;
import x24.a;
import x24.b;

/* loaded from: classes.dex */
public class AddFriendSearchPreference extends Preference {
    public final Context K;
    public String L;
    public View.OnClickListener M;
    public TextView N;
    public View P;

    public AddFriendSearchPreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        view.setOnTouchListener(new a(this));
        TextView textView = (TextView) view.findViewById(R.id.mmz);
        this.N = textView;
        textView.setText(this.L);
        this.N.setContentDescription(this.L);
        View viewFindViewById = view.findViewById(R.id.mes);
        this.P = viewFindViewById;
        if (this.M != null) {
            viewFindViewById.setOnClickListener(new b(this));
        }
        M(8);
    }

    public AddFriendSearchPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AddFriendSearchPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.L = "";
        this.M = null;
        this.N = null;
        this.P = null;
        this.K = context;
        this.G = R.layout.bz9;
    }
}
