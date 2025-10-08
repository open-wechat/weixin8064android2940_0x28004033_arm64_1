package pl3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;

/* loaded from: classes.dex */
public final class w1 extends ob3.n {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // ob3.n
    public ft4.a I3() {
        v1 v1Var = new v1();
        String stringExtra = getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        if (stringExtra == null) {
            stringExtra = "";
        }
        v1Var.f328321e = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("dirPath");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        v1Var.f328322f = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra(DownloadInfo.FILENAME);
        v1Var.f328323g = stringExtra3 != null ? stringExtra3 : "";
        return v1Var;
    }
}
