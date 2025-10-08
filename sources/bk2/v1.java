package bk2;

import android.widget.SeekBar;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class v1 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f16802d;

    public v1(y1 y1Var) {
        this.f16802d = y1Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(seekBar, "seekBar");
        y1 y1Var = this.f16802d;
        m2.j(y1Var.f16813p, "onProgressChanged progress:" + i16 + " fromUser:" + z16, null);
        if (!z16 || ((dk2.j) y1Var.P0(dk2.j.class)).F3() <= 0) {
            return;
        }
        y1Var.t1(i16 / seekBar.getMax());
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        ek2.a0 a0Var;
        kotlin.jvm.internal.o.g(seekBar, "seekBar");
        y1 y1Var = this.f16802d;
        m2.j(y1Var.f16813p, "onStartTrackingTouch", null);
        y1Var.f16818u = (int) ((seekBar.getProgress() / seekBar.getMax()) * ((dk2.j) y1Var.P0(dk2.j.class)).F3());
        u1 u1Var = (u1) y1Var.W0(u1.class);
        if (u1Var == null || (a0Var = u1Var.f16795q) == null) {
            return;
        }
        a0Var.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onStopTrackingTouch(android.widget.SeekBar r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bk2.v1.onStopTrackingTouch(android.widget.SeekBar):void");
    }
}
