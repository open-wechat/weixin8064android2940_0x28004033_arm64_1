package com.tencent.mm.plugin.subapp.ui.openapi;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.ui.base.MMGridView;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.List;
import w24.l;
import w24.q;
import w24.r;
import yi.t;

/* loaded from: classes7.dex */
public class ServicePreference extends Preference {
    public final Context K;
    public l L;
    public List M;
    public AdapterView.OnItemClickListener N;
    public final int P;
    public final boolean Q;
    public final int R;

    public ServicePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        MMGridView mMGridView = (MMGridView) view.findViewById(R.id.gts);
        if (mMGridView == null) {
            return;
        }
        this.L = new l(this.K, this.M);
        l5.ga().remove(this.L);
        l5.ga().add(this.L);
        mMGridView.setAdapter((ListAdapter) this.L);
        mMGridView.setOnItemClickListener(new q(this));
        if (this.Q) {
            mMGridView.setOnItemLongClickListener(new r(this));
        }
        TextView textView = (TextView) view.findViewById(R.id.f40818dg2);
        if (this.L.getCount() == 0) {
            textView.setVisibility(0);
            textView.setText(this.R);
            mMGridView.setVisibility(8);
        } else {
            textView.setVisibility(8);
            mMGridView.setVisibility(0);
        }
        Button button = (Button) view.findViewById(R.id.azj);
        button.setVisibility(this.P);
        button.setOnClickListener(null);
    }

    public ServicePreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.N = null;
        this.Q = false;
        this.R = 0;
        this.K = context;
        this.G = R.layout.f44225hz;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f437016b);
        this.P = typedArrayObtainStyledAttributes.getInt(0, 8);
        this.Q = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.R = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
