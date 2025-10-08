package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.MMTextView;

/* loaded from: classes7.dex */
public class df extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public final MMNeat7extView f190808b;

    /* renamed from: c, reason: collision with root package name */
    public final MMTextView f190809c;

    /* renamed from: d, reason: collision with root package name */
    public final View f190810d;

    /* renamed from: e, reason: collision with root package name */
    public final View f190811e;

    public df(View view, Boolean bool) {
        super.create(view);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.f190808b = (MMNeat7extView) view.findViewById(R.id.f43137mt4);
        this.f190809c = (MMTextView) view.findViewById(R.id.mt5);
        this.f190810d = view.findViewById(R.id.mt6);
        this.f190811e = view.findViewById(R.id.mt7);
        bool.booleanValue();
    }
}
