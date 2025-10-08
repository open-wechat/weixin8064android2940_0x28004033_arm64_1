package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class rh extends oh {

    /* renamed from: d, reason: collision with root package name */
    public TextView f192301d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f192302e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f192303f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f192304g;

    @Override // com.tencent.mm.ui.chatting.viewitems.oh
    public void a(View view) {
        ViewStub viewStub;
        if (this.f191989a == null && (viewStub = (ViewStub) view.findViewById(R.id.p38)) != null) {
            viewStub.inflate();
            View viewFindViewById = view.findViewById(R.id.bmd);
            this.f191989a = viewFindViewById;
            this.f192302e = (ImageView) viewFindViewById.findViewById(R.id.cki);
            this.f191990b = (TextView) this.f191989a.findViewById(R.id.obc);
            this.f192301d = (TextView) this.f191989a.findViewById(R.id.kxo);
            this.f192303f = (ImageView) this.f191989a.findViewById(R.id.kwm);
            this.f192304g = (ImageView) this.f191989a.findViewById(R.id.f43813pg1);
            this.f191991c = (ImageView) this.f191989a.findViewById(R.id.cl9);
        }
    }
}
