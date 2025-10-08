package uk4;

import android.view.Display;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes13.dex */
public class w extends v {

    /* renamed from: d */
    public static final int f373940d = is4.a.b(a3.f181960a, 48);

    /* renamed from: e */
    public static final int f373941e = is4.a.b(a3.f181960a, 43);

    public w() {
        super(0);
    }

    public int a() {
        c0 c0Var = this.f373938b;
        if (c0Var.f373921f) {
            return 7;
        }
        if (c0Var.f373920e <= 1) {
            Display defaultDisplay = ((WindowManager) a3.f181960a.getSystemService("window")).getDefaultDisplay();
            c0Var.f373920e = new int[]{defaultDisplay.getWidth(), defaultDisplay.getHeight()}[0];
        }
        return c0Var.f373920e / f373941e;
    }

    public int b() {
        int i16 = this.f373938b.f373919d / f373940d;
        if (i16 > 3) {
            i16 = 3;
        }
        if (i16 < 1) {
            return 1;
        }
        return i16;
    }
}
