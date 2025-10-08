package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes7.dex */
public class wh extends oh {

    /* renamed from: d, reason: collision with root package name */
    public MMNeat7extView f192968d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f192969e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f192970f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f192971g;

    /* renamed from: h, reason: collision with root package name */
    public View f192972h;

    @Override // com.tencent.mm.ui.chatting.viewitems.oh
    public void a(View view) {
        ViewStub viewStub;
        if (this.f191989a == null && (viewStub = (ViewStub) view.findViewById(R.id.p3d)) != null) {
            viewStub.inflate();
            View viewFindViewById = view.findViewById(R.id.bmx);
            this.f191989a = viewFindViewById;
            this.f192970f = (ImageView) viewFindViewById.findViewById(R.id.cki);
            this.f191991c = (ImageView) this.f191989a.findViewById(R.id.cl9);
            this.f192971g = (ImageView) this.f191989a.findViewById(R.id.l3k);
            this.f192968d = (MMNeat7extView) this.f191989a.findViewById(R.id.odf);
            this.f192969e = (TextView) this.f191989a.findViewById(R.id.o7z);
            this.f192972h = this.f191989a.findViewById(R.id.bre);
        }
    }
}
