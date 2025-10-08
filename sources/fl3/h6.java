package fl3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes.dex */
public final class h6 extends ob3.n {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // ob3.n
    public ft4.a I3() {
        g6 g6Var = new g6();
        String stringExtra = getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        if (stringExtra == null) {
            stringExtra = "RepairerSvgDemoUI";
        }
        g6Var.f231372e = stringExtra;
        return g6Var;
    }
}
