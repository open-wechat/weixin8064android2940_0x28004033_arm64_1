package vn2;

import android.view.View;
import android.widget.SeekBar;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritDoingView;

/* loaded from: classes.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ LivePkCritDoingView f385042d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(LivePkCritDoingView livePkCritDoingView) {
        super(0);
        this.f385042d = livePkCritDoingView;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f385042d.f123982e;
        if (view == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        SeekBar seekBar = (SeekBar) view.findViewById(R.id.cmp);
        seekBar.setEnabled(false);
        return seekBar;
    }
}
