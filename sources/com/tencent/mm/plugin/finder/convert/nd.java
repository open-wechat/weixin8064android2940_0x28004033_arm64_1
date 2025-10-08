package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class nd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f98403d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f98404e;

    public nd(TextView textView, Context context) {
        this.f98403d = textView;
        this.f98404e = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        this.f98403d.setText(this.f98404e.getResources().getString(R.string.nrg));
    }
}
