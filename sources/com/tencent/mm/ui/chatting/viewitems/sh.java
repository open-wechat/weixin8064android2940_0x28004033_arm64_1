package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes7.dex */
public class sh extends oh {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f192397d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f192398e;

    /* renamed from: f, reason: collision with root package name */
    public View f192399f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f192400g;

    /* renamed from: h, reason: collision with root package name */
    public MMNeat7extView f192401h;

    /* renamed from: i, reason: collision with root package name */
    public MMNeat7extView f192402i;

    /* renamed from: j, reason: collision with root package name */
    public View f192403j;

    @Override // com.tencent.mm.ui.chatting.viewitems.oh
    public void a(View view) {
        ViewStub viewStub;
        if (this.f191989a == null && (viewStub = (ViewStub) view.findViewById(R.id.p39)) != null) {
            viewStub.inflate();
            View viewFindViewById = view.findViewById(R.id.bmf);
            this.f191989a = viewFindViewById;
            this.f192397d = (ImageView) viewFindViewById.findViewById(R.id.cki);
            this.f192398e = (ImageView) this.f191989a.findViewById(R.id.l3k);
            this.f192399f = this.f191989a.findViewById(R.id.bqb);
            this.f192400g = (TextView) this.f191989a.findViewById(R.id.kvn);
            this.f192401h = (MMNeat7extView) this.f191989a.findViewById(R.id.mzp);
            this.f192402i = (MMNeat7extView) this.f191989a.findViewById(R.id.mz_);
            this.f192403j = this.f191989a.findViewById(R.id.mzn);
        }
    }
}
