package com.tencent.mm.plugin.newtips;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.newtips.model.a;
import com.tencent.mm.plugin.newtips.model.i;
import com.tencent.mm.plugin.newtips.model.q;
import com.tencent.mm.plugin.preference.PluginPreference;
import com.tencent.mm.ui.tools.tb;
import wq4.f96;

/* loaded from: classes7.dex */
public final class NormalPluginNewTipPreference extends PluginPreference implements a {
    public final Context V;
    public View W;

    public NormalPluginNewTipPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.plugin.preference.PluginPreference, com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        if (this.W == null) {
            this.W = viewG;
        }
        return viewG;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return null;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        if (this.W == null) {
            this.W = new View(this.V);
        }
        return this.W;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean i(boolean z16) {
        if (z16) {
            this.Q = true;
        } else {
            this.Q = false;
            this.P = 8;
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean j(boolean z16) {
        return i.l(z16, this);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean k(boolean z16, f96 f96Var) {
        if (!z16) {
            this.Q = false;
            this.P = 8;
            return true;
        }
        this.P = 0;
        String string = f96Var.f398894d + "";
        if (f96Var.f398894d > 99) {
            string = this.V.getString(R.string.f49068jo3);
        }
        int iB = tb.b(this.f186180d, f96Var.f398894d);
        this.M = string;
        this.N = iB;
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void l(boolean z16, q qVar) {
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean m(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean n(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean o(boolean z16) {
        if (!z16) {
            this.Q = false;
            this.P = 8;
            return true;
        }
        this.Q = false;
        this.P = 0;
        this.M = this.V.getString(R.string.f46472wv);
        this.N = R.drawable.asx;
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void p(q qVar, boolean z16) {
        i.b(this, qVar, z16);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean q(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean r() {
        return false;
    }

    public NormalPluginNewTipPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.V = context;
    }
}
