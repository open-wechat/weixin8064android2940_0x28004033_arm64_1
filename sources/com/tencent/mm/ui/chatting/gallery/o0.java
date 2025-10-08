package com.tencent.mm.ui.chatting.gallery;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.platformtools.ExportFileUtil;

/* loaded from: classes3.dex */
public class o0 implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f189206a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f189207b;

    public o0(boolean z16, Context context) {
        this.f189206a = z16;
        this.f189207b = context;
    }

    @Override // f4.a
    public void accept(Object obj) {
        String str = (String) obj;
        if (this.f189206a && str == null) {
            Context context = this.f189207b;
            ExportFileUtil.i(context, context.getString(R.string.i87));
        }
    }
}
