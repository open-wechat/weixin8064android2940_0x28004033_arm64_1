package com.tencent.mm.pluginsdk.ui.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ToggleButton;
import com.tencent.mm.R;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.q3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.preference.Preference;
import dq4.f0;
import nt0.b2;
import nt0.n8;

/* loaded from: classes7.dex */
public class SpecialCheckBoxPreference extends Preference {
    public ToggleButton K;
    public ToggleButton L;
    public ToggleButton M;
    public d3 N;
    public final Context P;
    public String Q;
    public boolean R;
    public boolean S;
    public final CompoundButton.OnCheckedChangeListener T;
    public boolean U;

    public SpecialCheckBoxPreference(Context context) {
        super(context);
        this.T = new f0(this);
        this.U = false;
        this.P = context;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        this.K = (ToggleButton) view.findViewById(R.id.m78);
        this.L = (ToggleButton) view.findViewById(R.id.m77);
        this.M = (ToggleButton) view.findViewById(R.id.m79);
        Context context = this.P;
        this.Q = ((MMActivity) context).getIntent().getStringExtra("RoomInfo_Id");
        this.R = ((MMActivity) context).getIntent().getBooleanExtra("Is_Chatroom", true);
        this.S = ((MMActivity) context).getIntent().getBooleanExtra("Is_Lbsroom", false);
        d3 d3VarN = ((o3) n8.b().r()).n(this.Q, true);
        this.N = d3VarN;
        if (d3VarN != null) {
            this.K.setChecked(((q3) n8.b().s()).M(this.N.h1()));
            this.M.setChecked(this.N.u2());
            this.L.setChecked(T());
        }
        ToggleButton toggleButton = this.K;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.T;
        toggleButton.setOnCheckedChangeListener(onCheckedChangeListener);
        this.L.setOnCheckedChangeListener(onCheckedChangeListener);
        this.M.setOnCheckedChangeListener(onCheckedChangeListener);
    }

    public final boolean T() {
        if (this.R) {
            this.U = this.N.T == 0;
        } else if (!this.S) {
            this.U = b2.N(this.N);
        }
        Context context = this.P;
        if (context instanceof MMActivity) {
            if (this.U) {
                ((MMActivity) context).setTitleMuteIconVisibility(0);
                return true;
            }
            ((MMActivity) context).setTitleMuteIconVisibility(8);
        }
        return false;
    }

    public SpecialCheckBoxPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.T = new f0(this);
        this.U = false;
        this.P = context;
    }

    public SpecialCheckBoxPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.T = new f0(this);
        this.U = false;
        this.P = context;
    }
}
