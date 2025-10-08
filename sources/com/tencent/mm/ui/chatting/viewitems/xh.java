package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class xh extends oh {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f193045d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f193046e;

    @Override // com.tencent.mm.ui.chatting.viewitems.oh
    public void a(View view) {
        ViewStub viewStub;
        if (this.f191989a == null && (viewStub = (ViewStub) view.findViewById(R.id.p3e)) != null) {
            viewStub.inflate();
            View viewFindViewById = view.findViewById(R.id.bmz);
            this.f191989a = viewFindViewById;
            this.f191990b = (TextView) viewFindViewById.findViewById(R.id.obc);
            this.f193046e = (TextView) this.f191989a.findViewById(R.id.o7z);
            this.f193045d = (ImageView) this.f191989a.findViewById(R.id.kwm);
        }
    }
}
