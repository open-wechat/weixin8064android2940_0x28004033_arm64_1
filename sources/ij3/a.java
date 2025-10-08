package ij3;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.RoundCornerAudioWaveView;

/* loaded from: classes9.dex */
public final class a extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.d3f;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00f8  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r5, c75.c r6, int r7, int r8, boolean r9, java.util.List r10) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ij3.a.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        int i17 = recyclerView.getContext().getResources().getDisplayMetrics().widthPixels;
        View view = holder.itemView;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i17 / 3;
        view.setLayoutParams(layoutParams);
    }

    public final void n(s0 s0Var, b bVar) {
        if (bVar.f270504f) {
            s0Var.s(R.id.kda, 8);
            s0Var.s(R.id.d07, 0);
            s0Var.s(R.id.mjg, 8);
            s0Var.s(R.id.a7t, 8);
            s0Var.s(R.id.a6p, 8);
            s0Var.s(R.id.jz2, 8);
            s0Var.s(R.id.g4t, 8);
            return;
        }
        if (!bVar.f270503e) {
            s0Var.s(R.id.kda, 0);
            s0Var.s(R.id.d07, 8);
            s0Var.s(R.id.mjg, 8);
            s0Var.s(R.id.a7t, 8);
            s0Var.s(R.id.jz2, 0);
            s0Var.s(R.id.a6p, 8);
            s0Var.s(R.id.g4t, 0);
            return;
        }
        s0Var.s(R.id.kda, 8);
        s0Var.s(R.id.d07, 8);
        s0Var.s(R.id.mjg, 0);
        s0Var.s(R.id.a7t, 0);
        s0Var.s(R.id.jz2, 8);
        s0Var.s(R.id.a6p, 0);
        s0Var.s(R.id.g4t, 8);
        RoundCornerAudioWaveView roundCornerAudioWaveView = (RoundCornerAudioWaveView) s0Var.n(R.id.a7t);
        roundCornerAudioWaveView.setColor(is4.a.d(s0Var.f20431e, R.color.BW_BG_100));
        roundCornerAudioWaveView.setShow(true);
    }
}
