package com.tencent.mm.wallet_core.ui;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.k2;

/* loaded from: classes.dex */
public class e1 implements tw4.d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f200774a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f200775b;

    public e1(Context context, String str) {
        this.f200774a = context;
        this.f200775b = str;
    }

    @Override // tw4.d1
    public void a(int i16, int i17) {
        Intent intent = new Intent();
        Context context = this.f200774a;
        if (i16 != 0) {
            String str = this.f200775b;
            if (i16 != 1) {
                if (i16 != 2) {
                    if (i16 == 3 && str != null) {
                        intent.putExtra("rawUrl", context.getString(R.string.f49228ke4, k2.d(), str));
                    }
                } else if (str != null) {
                    intent.putExtra("rawUrl", context.getString(R.string.f49227ke3, k2.d(), str));
                }
            } else if (str != null) {
                intent.putExtra("rawUrl", context.getString(R.string.f49225ke1, k2.d(), str));
            }
        } else {
            intent.putExtra("rawUrl", context.getString(R.string.f49226ke2, k2.d()));
        }
        intent.putExtra("showShare", false);
        intent.putExtra("allow_mix_content_mode", false);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
