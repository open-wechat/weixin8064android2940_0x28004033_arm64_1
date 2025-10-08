package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes7.dex */
public class th extends oh {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f192712d;

    /* renamed from: e, reason: collision with root package name */
    public View f192713e;

    /* renamed from: f, reason: collision with root package name */
    public View f192714f;

    /* renamed from: g, reason: collision with root package name */
    public MMNeat7extView f192715g;

    /* renamed from: h, reason: collision with root package name */
    public MMNeat7extView f192716h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f192717i;

    /* renamed from: j, reason: collision with root package name */
    public ImageView f192718j;

    /* renamed from: k, reason: collision with root package name */
    public ImageView f192719k;

    @Override // com.tencent.mm.ui.chatting.viewitems.oh
    public void a(View view) {
        ViewStub viewStub;
        if (this.f191989a == null && (viewStub = (ViewStub) view.findViewById(R.id.p3b)) != null) {
            viewStub.inflate();
            View viewFindViewById = view.findViewById(R.id.f43540of5);
            this.f191989a = viewFindViewById;
            this.f192716h = (MMNeat7extView) viewFindViewById.findViewById(R.id.obc);
            this.f192712d = (ImageView) this.f191989a.findViewById(R.id.cki);
            this.f192713e = this.f191989a.findViewById(R.id.cks);
            this.f192714f = this.f191989a.findViewById(R.id.f40146au4);
            this.f192715g = (MMNeat7extView) this.f191989a.findViewById(R.id.odc);
            this.f192717i = (TextView) this.f191989a.findViewById(R.id.f40708d02);
            this.f192718j = (ImageView) this.f191989a.findViewById(R.id.l3k);
            this.f192719k = (ImageView) this.f191989a.findViewById(R.id.cle);
        }
    }
}
