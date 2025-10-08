package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class qa extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public ImageView f192155b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f192156c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f192157d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f192158e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f192159f;

    public qa a(View view, boolean z16) {
        super.create(view);
        this.f192155b = (ImageView) view.findViewById(R.id.gns);
        this.f192156c = (TextView) view.findViewById(R.id.gnv);
        this.f192157d = (TextView) view.findViewById(R.id.gnu);
        this.f192158e = (TextView) view.findViewById(R.id.gnw);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        if (z16) {
            this.uploadingPB = (ProgressBar) view.findViewById(R.id.ott);
            this.f192159f = (ImageView) view.findViewById(R.id.bqz);
        }
        return this;
    }
}
