package com.tencent.mm.ui.widget.picker;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;
import java.util.ArrayList;
import tw4.g4;
import tw4.t4;

/* loaded from: classes10.dex */
public class o0 {

    /* renamed from: a */
    public o9.i f198902a;

    /* renamed from: b */
    public View f198903b;

    /* renamed from: c */
    public final Context f198904c;

    /* renamed from: d */
    public ListView f198905d;

    /* renamed from: e */
    public View f198906e;

    /* renamed from: f */
    public TextView f198907f;

    /* renamed from: g */
    public Button f198908g;

    /* renamed from: h */
    public Button f198909h;

    /* renamed from: i */
    public int f198910i;

    /* renamed from: j */
    public BottomSheetBehavior f198911j;

    /* renamed from: k */
    public t4 f198912k;

    /* renamed from: l */
    public g4 f198913l;

    /* renamed from: m */
    public ArrayList f198914m;

    /* renamed from: n */
    public m0 f198915n;

    /* renamed from: o */
    public n0 f198916o;

    public o0(Context context) {
        this.f198904c = context;
        this.f198913l = new g4(context);
        this.f198902a = new o9.i(context, 0);
        View viewInflate = View.inflate(context, R.layout.bys, null);
        this.f198903b = viewInflate;
        this.f198905d = (ListView) viewInflate.findViewById(R.id.juv);
        this.f198908g = (Button) this.f198903b.findViewById(R.id.khs);
        this.f198909h = (Button) this.f198903b.findViewById(R.id.b5i);
        this.f198906e = this.f198903b.findViewById(R.id.gyr);
        this.f198907f = (TextView) this.f198903b.findViewById(R.id.gzd);
        this.f198902a.setContentView(this.f198903b);
        this.f198910i = lk.e(context, R.dimen.u) + lk.e(context, R.dimen.v);
        BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y((View) this.f198903b.getParent());
        this.f198911j = bottomSheetBehaviorY;
        if (bottomSheetBehaviorY != null) {
            bottomSheetBehaviorY.A(this.f198910i);
            this.f198911j.f26074p = false;
        }
        this.f198902a.setOnDismissListener(new h0(this));
    }
}
