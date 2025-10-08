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
import com.tencent.mm.pluginsdk.model.app.m;
import com.tencent.mm.ui.base.MMGridView;
import com.tencent.mm.ui.base.preference.Preference;
import w24.e;
import w24.g;
import w24.h;
import yi.t;

/* loaded from: classes9.dex */
public class AppPreference extends Preference {
    public final Context K;
    public e L;
    public AdapterView.OnItemClickListener M;
    public AdapterView.OnItemClickListener N;
    public int P;
    public final int Q;
    public final boolean R;
    public final int S;

    public AppPreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        MMGridView mMGridView = (MMGridView) view.findViewById(R.id.gts);
        e eVar = new e(this.K, this.P);
        this.L = eVar;
        mMGridView.setAdapter((ListAdapter) eVar);
        mMGridView.setOnItemClickListener(new g(this));
        if (this.R) {
            mMGridView.setOnItemLongClickListener(new h(this));
        }
        TextView textView = (TextView) view.findViewById(R.id.f40818dg2);
        if (this.L.getCount() == 0) {
            textView.setVisibility(0);
            textView.setText(this.S);
            mMGridView.setVisibility(8);
        } else {
            textView.setVisibility(8);
            mMGridView.setVisibility(0);
        }
        Button button = (Button) view.findViewById(R.id.azj);
        button.setVisibility(this.Q);
        button.setOnClickListener(null);
    }

    public m T(int i16) {
        if (i16 < 0 || i16 >= this.L.getCount()) {
            return null;
        }
        return (m) this.L.getItem(i16);
    }

    public AppPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.M = null;
        this.N = null;
        this.P = 0;
        this.R = false;
        this.S = 0;
        this.K = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f437016b);
        this.Q = typedArrayObtainStyledAttributes.getInt(0, 8);
        this.R = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.S = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
