package p62;

import android.widget.SeekBar;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p1 f324977d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i8 f324978e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(p1 p1Var, com.tencent.mm.plugin.finder.live.plugin.i8 i8Var) {
        super(0);
        this.f324977d = p1Var;
        this.f324978e = i8Var;
    }

    @Override // di5.a
    public Object invoke() {
        k0 k0Var = this.f324977d.f325035h;
        if (k0Var != null) {
            int i16 = this.f324978e.f106975c;
            com.tencent.mm.plugin.finder.live.widget.u5 u5Var = ((q1) k0Var).f325072i;
            if (u5Var != null) {
                SeekBar seekBar = u5Var.Z;
                if (seekBar != null) {
                    seekBar.setProgress(i16);
                }
                TextView textView = u5Var.f113278p0;
                if (textView != null) {
                    textView.setText(String.valueOf(i16));
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
