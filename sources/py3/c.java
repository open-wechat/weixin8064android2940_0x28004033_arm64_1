package py3;

import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlinx.coroutines.l;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f331866d;

    /* renamed from: e */
    public final /* synthetic */ ImageView f331867e;

    /* renamed from: f */
    public final /* synthetic */ d f331868f;

    public c(String str, ImageView imageView, d dVar) {
        this.f331866d = str;
        this.f331867e = imageView;
        this.f331868f = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader$loadImage$1");
        String str = this.f331866d;
        if (str == null || str.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader$loadImage$1");
            return;
        }
        ImageView imageView = this.f331867e;
        int width = imageView.getWidth();
        int height = imageView.getHeight();
        SnsMethodCalculate.markStartTimeMs("access$getScope$p", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader");
        d dVar = this.f331868f;
        x0 x0Var = dVar.f331870b;
        SnsMethodCalculate.markEndTimeMs("access$getScope$p", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader");
        q2 q2VarD = l.d(x0Var, null, null, new b(this.f331866d, width, height, this.f331867e, null), 3, null);
        SnsMethodCalculate.markStartTimeMs("access$setLoadJob$p", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader");
        dVar.f331869a = q2VarD;
        SnsMethodCalculate.markEndTimeMs("access$setLoadJob$p", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader$loadImage$1");
    }
}
