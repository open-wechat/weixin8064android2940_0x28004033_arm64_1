package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes.dex */
public class RoomGrantPreference extends Preference {
    public TextView K;
    public final String L;

    public RoomGrantPreference(Context context) {
        super(context);
        this.K = null;
        this.L = "";
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        if (this.K == null) {
            this.K = (TextView) view.findViewById(R.id.f40569ci2);
        }
        this.K.setText(this.L + "");
        super.F(view);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        View.inflate(this.f186180d, R.layout.bzy, viewGroup2);
        return viewG;
    }

    public RoomGrantPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K = null;
        this.L = "";
    }

    public RoomGrantPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = null;
        this.L = "";
        this.G = R.layout.byv;
        this.H = R.layout.f45315c10;
    }
}
