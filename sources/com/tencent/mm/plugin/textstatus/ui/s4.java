package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class s4 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDetailActivity f164310d;

    public s4(TextStatusDetailActivity textStatusDetailActivity) {
        this.f164310d = textStatusDetailActivity;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        TextStatusDetailActivity textStatusDetailActivity = this.f164310d;
        g4Var.d(R.id.jgi, textStatusDetailActivity.getResources().getColor(R.color.f35373ac), textStatusDetailActivity.getString(R.string.guu));
    }
}
