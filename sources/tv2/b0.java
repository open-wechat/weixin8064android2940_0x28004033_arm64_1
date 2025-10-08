package tv2;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.media.preview.GameVideoView;

/* loaded from: classes13.dex */
public class b0 extends h3 {

    /* renamed from: d */
    public final View f367223d;

    /* renamed from: e */
    public final GameVideoView f367224e;

    /* renamed from: f */
    public final ImageView f367225f;

    /* renamed from: g */
    public final ImageView f367226g;

    /* renamed from: h */
    public final ProgressBar f367227h;

    public b0(c0 c0Var, View view) {
        super(view);
        this.f367223d = view;
        GameVideoView gameVideoView = (GameVideoView) view.findViewById(R.id.p0x);
        this.f367224e = gameVideoView;
        gameVideoView.setVideoFooterView(new k0(c0Var.f367233e.f131685e));
        this.f367225f = (ImageView) view.findViewById(R.id.o6z);
        this.f367226g = (ImageView) view.findViewById(R.id.oyi);
        this.f367227h = (ProgressBar) view.findViewById(R.id.ozc);
    }
}
