package com.tencent.mm.plugin.game.luggage.liteapp.ui;

import android.graphics.Bitmap;
import android.widget.LinearLayout;
import com.tencent.mm.sdk.platformtools.x8;
import rd5.t0;

/* loaded from: classes6.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f131429d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f131430e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f131431f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f131432g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f131433h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e f131434i;

    public k(e eVar, boolean z16, Bitmap bitmap, String str, int i16, boolean z17) {
        this.f131434i = eVar;
        this.f131429d = z16;
        this.f131430e = bitmap;
        this.f131431f = str;
        this.f131432g = i16;
        this.f131433h = z17;
    }

    @Override // java.lang.Runnable
    public void run() {
        final e eVar = this.f131434i;
        if (eVar == null) {
            return;
        }
        final boolean z16 = true;
        if (this.f131429d) {
            ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.game.luggage.liteapp.ui.e$$a
                @Override // java.lang.Runnable
                public final void run() {
                    LinearLayout linearLayout = eVar.f131410n;
                    if (linearLayout == null) {
                        return;
                    }
                    if (z16) {
                        linearLayout.setVisibility(8);
                    } else {
                        linearLayout.setVisibility(0);
                    }
                }
            });
            return;
        }
        final boolean z17 = false;
        ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.game.luggage.liteapp.ui.e$$a
            @Override // java.lang.Runnable
            public final void run() {
                LinearLayout linearLayout = eVar.f131410n;
                if (linearLayout == null) {
                    return;
                }
                if (z17) {
                    linearLayout.setVisibility(8);
                } else {
                    linearLayout.setVisibility(0);
                }
            }
        });
        if (eVar.f131411o == null || eVar.f131412p == null) {
            return;
        }
        eVar.f131415s = false;
        Bitmap bitmap = this.f131430e;
        if (bitmap == null || bitmap.isRecycled()) {
            String str = this.f131431f;
            if (!x8.K0(str)) {
                eVar.f131411o.setVisibility(8);
                eVar.f131412p.setVisibility(0);
                eVar.f131412p.setText(str);
                int i16 = this.f131432g;
                if (i16 != -1) {
                    eVar.f131412p.setTextColor(i16);
                }
            }
        } else {
            eVar.f131411o.setVisibility(0);
            eVar.f131411o.setImageBitmap(bitmap);
            eVar.f131412p.setVisibility(8);
            eVar.f131415s = true;
        }
        if (this.f131433h) {
            eVar.f131411o.setOnClickListener(eVar.f131421y);
            eVar.f131412p.setOnClickListener(eVar.f131421y);
        }
    }
}
