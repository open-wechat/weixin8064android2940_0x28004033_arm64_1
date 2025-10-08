package ay3;

import androidx.lifecycle.j0;
import com.tencent.mm.plugin.sns.storage.s1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.w6;
import java.util.HashSet;

/* loaded from: classes4.dex */
public final class m extends d05.e {

    /* renamed from: d */
    public final String f10355d = "MicroMsg.SnsCoverViewModel";

    /* renamed from: e */
    public final j0 f10356e = new j0();

    /* renamed from: f */
    public final HashSet f10357f = new HashSet();

    public static final /* synthetic */ String A3(m mVar) {
        SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel");
        String str = mVar.f10355d;
        SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel");
        return str;
    }

    public final void B3(s1 s1Var, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("clearCoverData", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel");
        if (!z16) {
            w6.h(s1Var.field_localThumb);
            s1Var.field_localThumb = "";
        }
        w6.h(s1Var.field_localImage);
        w6.h(s1Var.field_cacheVideo);
        s1Var.field_cacheVideo = s1Var.field_localVideo;
        s1Var.field_localImage = "";
        s1Var.field_localVideo = "";
        SnsMethodCalculate.markEndTimeMs("clearCoverData", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel");
    }

    public final void C3(long j16) {
        SnsMethodCalculate.markStartTimeMs("updateUserCoverFromDetail", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel");
        d05.e.launch$default(this, null, null, new l(this, j16, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("updateUserCoverFromDetail", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel");
    }
}
