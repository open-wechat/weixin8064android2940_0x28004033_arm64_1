package ml3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes.dex */
public final class s extends ob3.n {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // ob3.n
    public ft4.a I3() {
        r rVar = new r();
        String stringExtra = getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        if (stringExtra == null) {
            stringExtra = "RepairerMonitorUI";
        }
        rVar.f305807e = stringExtra;
        return rVar;
    }
}
