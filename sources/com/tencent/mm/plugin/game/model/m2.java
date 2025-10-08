package com.tencent.mm.plugin.game.model;

import android.content.Context;
import android.graphics.Color;
import com.tencent.mm.plugin.game.ui.LiteAppGameTabUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class m2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f131933d;

    /* renamed from: e */
    public final /* synthetic */ String f131934e;

    /* renamed from: f */
    public final /* synthetic */ float f131935f;

    /* renamed from: g */
    public final /* synthetic */ int f131936g;

    public m2(q2 q2Var, Context context, String str, float f16, int i16) {
        this.f131933d = context;
        this.f131934e = str;
        this.f131935f = f16;
        this.f131936g = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        xv2.e eVar = ((LiteAppGameTabUI) this.f131933d).f132555f;
        eVar.getClass();
        String str = this.f131934e;
        if (!x8.K0(str)) {
            try {
                eVar.setActionBarColorValue(Color.parseColor(str) | (-16777216));
            } catch (Exception unused) {
            }
        }
        eVar.setIconDark(this.f131936g);
        float f16 = this.f131935f;
        if (f16 < 0.0f || f16 > 1.0f) {
            return;
        }
        eVar.setAlpha(f16);
    }
}
