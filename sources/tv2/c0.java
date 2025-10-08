package tv2;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.media.preview.GameVideoPreviewUI;
import com.tencent.mm.plugin.game.media.preview.GameVideoView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import rv2.h4;

/* loaded from: classes13.dex */
public class c0 extends c2 {

    /* renamed from: d */
    public final ArrayList f367232d = new ArrayList();

    /* renamed from: e */
    public final /* synthetic */ GameVideoPreviewUI f367233e;

    public c0(GameVideoPreviewUI gameVideoPreviewUI) {
        this.f367233e = gameVideoPreviewUI;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f367232d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        b0 b0Var = (b0) h3Var;
        m2.j("MicroMsg.Haowan.GameVideoPreviewUI", "onBindViewHolder scroll position:%d", Integer.valueOf(i16));
        yt2.l lVar = (yt2.l) this.f367232d.get(i16);
        b0Var.f367223d.setTag(lVar);
        if (lVar != null) {
            if (lVar.f439440d) {
                aw2.f.l().postToWorker(new v(this, lVar, b0Var));
                return;
            }
            wu0.f fVar = new wu0.f();
            fVar.f417286g = h4.f349834a;
            fVar.f417281b = true;
            wu0.g gVarA = fVar.a();
            vu0.a.b().i(lVar.f439444h, b0Var.f367225f, gVarA, new x(this, b0Var));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new b0(this, LayoutInflater.from(this.f367233e.f131685e).inflate(R.layout.bi3, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewAttachedToWindow(h3 h3Var) {
        yt2.l lVar;
        b0 b0Var = (b0) h3Var;
        super.onViewAttachedToWindow(b0Var);
        m2.j("MicroMsg.Haowan.GameVideoPreviewUI", "onViewAttachedToWindow", null);
        if (b0Var == null || (lVar = (yt2.l) b0Var.f367223d.getTag()) == null) {
            return;
        }
        b0Var.f367227h.setVisibility(0);
        String str = lVar.f439445i;
        int i16 = (int) (lVar.f439450q / 1000);
        GameVideoView gameVideoView = b0Var.f367224e;
        gameVideoView.i(false, str, i16);
        lVar.f439455v = gameVideoView.getLocalPath();
        gameVideoView.setVideoPreparedListener(new z(this, b0Var));
        gameVideoView.start();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewDetachedFromWindow(h3 h3Var) {
        b0 b0Var = (b0) h3Var;
        super.onViewDetachedFromWindow(b0Var);
        m2.j("MicroMsg.Haowan.GameVideoPreviewUI", "onViewDetachedFromWindow", null);
        if (b0Var != null) {
            b0Var.f367224e.stop();
            b0Var.f367225f.post(new a0(this, b0Var));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewRecycled(h3 h3Var) {
        b0 b0Var = (b0) h3Var;
        super.onViewRecycled(b0Var);
        if (b0Var != null) {
            m2.j("MicroMsg.Haowan.GameVideoPreviewUI", "onViewRecycled", null);
            b0Var.f367224e.stop();
        }
    }

    public yt2.l v(int i16) {
        if (i16 >= getItemCount() || i16 < 0) {
            return null;
        }
        return (yt2.l) this.f367232d.get(i16);
    }
}
