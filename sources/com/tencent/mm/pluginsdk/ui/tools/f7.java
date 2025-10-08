package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class f7 implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f181178a;

    public f7(Context context) {
        this.f181178a = context;
    }

    @Override // n70.a0
    public void a(String str, String str2) {
        Context context = this.f181178a;
        co.a.makeText(context, context.getString(R.string.f48145g00, str2), 1).show();
    }

    @Override // n70.a0
    public void b(String str, String str2) {
        Context context = this.f181178a;
        co.a.makeText(context, context.getString(R.string.i87), 1).show();
    }
}
