package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes7.dex */
public class ii implements xp4.k0 {

    /* renamed from: a */
    public final /* synthetic */ ph f191496a;

    /* renamed from: b */
    public final /* synthetic */ int f191497b;

    /* renamed from: c */
    public final /* synthetic */ yh f191498c;

    public ii(yh yhVar, ph phVar, int i16) {
        this.f191498c = yhVar;
        this.f191496a = phVar;
        this.f191497b = i16;
    }

    @Override // xp4.p3
    public void onFinish() {
        ph phVar = this.f191496a;
        phVar.f192076f.f191991c.setVisibility(0);
        MMNeat7extView mMNeat7extView = phVar.f192076f.f192968d;
        yh yhVar = this.f191498c;
        mMNeat7extView.setTextColor(yhVar.f193126s.g().getResources().getColor(R.color.ab0));
        phVar.f192076f.f192969e.setTextColor(yhVar.f193126s.g().getResources().getColor(R.color.ab0));
        phVar.f192076f.f191991c.setBackgroundResource(this.f191497b > 1 ? R.drawable.i8 : R.drawable.i9);
    }

    @Override // xp4.p3
    public void onStart() {
    }
}
