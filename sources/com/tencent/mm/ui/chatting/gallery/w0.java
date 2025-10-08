package com.tencent.mm.ui.chatting.gallery;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.platformtools.ExportFileUtil;

/* loaded from: classes3.dex */
public class w0 implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f189461a;

    public w0(Context context) {
        this.f189461a = context;
    }

    @Override // f4.a
    public void accept(Object obj) {
        String str = (String) obj;
        Context context = this.f189461a;
        if (str == null) {
            ExportFileUtil.i(context, context.getString(R.string.i88));
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ExportFileUtil.i(context, context.getString(R.string.f47105c61, mt4.c.d()));
        }
    }
}
