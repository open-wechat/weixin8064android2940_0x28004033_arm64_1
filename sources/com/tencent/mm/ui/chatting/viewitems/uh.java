package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes7.dex */
public class uh extends oh {

    /* renamed from: d, reason: collision with root package name */
    public MMNeat7extView f192798d;

    /* renamed from: e, reason: collision with root package name */
    public MMNeat7extView f192799e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f192800f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f192801g;

    @Override // com.tencent.mm.ui.chatting.viewitems.oh
    public void a(View view) {
        ViewStub viewStub;
        if (this.f191989a == null && (viewStub = (ViewStub) view.findViewById(R.id.p3c)) != null) {
            viewStub.inflate();
            View viewFindViewById = view.findViewById(R.id.bmv);
            this.f191989a = viewFindViewById;
            this.f192798d = (MMNeat7extView) viewFindViewById.findViewById(R.id.s8a);
            this.f192799e = (MMNeat7extView) this.f191989a.findViewById(R.id.obc);
            this.f192800f = (TextView) this.f191989a.findViewById(R.id.o4c);
            this.f192801g = (LinearLayout) this.f191989a.findViewById(R.id.o4u);
        }
    }
}
