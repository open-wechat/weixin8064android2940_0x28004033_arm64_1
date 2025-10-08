package com.tencent.mm.plugin.game.luggage.liteapp.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.luggage.DownloadProgressImageView;
import com.tencent.mm.plugin.webview.luggage.RedDotView;
import com.tencent.mm.plugin.webview.luggage.menu.y;
import com.tencent.mm.ui.ad;
import ts1.u;

/* loaded from: classes6.dex */
public abstract class d extends e {
    public View A;
    public DownloadProgressImageView B;
    public RedDotView C;
    public u D;
    public View E;
    public View F;

    /* renamed from: z */
    public final Context f131402z;

    public d(Context context, Bundle bundle) {
        super(context);
        this.f131402z = context;
        if (!(bundle.getInt("share_report_from_scene", -1) >= 0)) {
            setBackBtn(R.raw.actionbar_icon_light_back);
        }
        View viewInflate = ad.b(getContext()).inflate(R.layout.bgv, (ViewGroup) this.f131405f, false);
        this.E = viewInflate;
        this.F = viewInflate.findViewById(R.id.piw);
    }

    @Override // com.tencent.mm.plugin.game.luggage.liteapp.ui.e
    public y getMenuHelp() {
        if (this.f131413q == null) {
            this.f131413q = new jv2.a();
        }
        return this.f131413q;
    }

    @Override // com.tencent.mm.plugin.game.luggage.liteapp.ui.e, android.view.View
    public void setAlpha(float f16) {
        super.setAlpha(f16);
        if (f16 == 0.0f) {
            f16 = 1.0f;
        }
        if (f16 < 0.0f || f16 > 1.0f) {
            return;
        }
        int i16 = (int) (f16 * 255.0f);
        DownloadProgressImageView downloadProgressImageView = this.B;
        if (downloadProgressImageView != null) {
            downloadProgressImageView.setImageAlpha(i16);
        }
    }
}
