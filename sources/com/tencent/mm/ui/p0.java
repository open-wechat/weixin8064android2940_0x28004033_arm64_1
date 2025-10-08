package com.tencent.mm.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class p0 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f196332d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f196333e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f196334f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f196335g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f196336h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ AllRemindMsgUI f196337i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(AllRemindMsgUI allRemindMsgUI, View view) {
        super(view);
        this.f196337i = allRemindMsgUI;
        this.f196332d = view;
        this.f196333e = (TextView) view.findViewById(R.id.obc);
        this.f196334f = (TextView) view.findViewById(R.id.o8y);
        this.f196335g = (TextView) view.findViewById(R.id.kbf);
        this.f196336h = (ImageView) view.findViewById(R.id.a9m);
        view.setOnClickListener(new k0(this, allRemindMsgUI));
        view.setOnTouchListener(new l0(this, allRemindMsgUI));
        view.setOnLongClickListener(new o0(this, allRemindMsgUI));
    }
}
