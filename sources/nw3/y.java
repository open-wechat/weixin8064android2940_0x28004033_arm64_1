package nw3;

import com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.s1;
import com.tencent.mm.plugin.sns.storage.v1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import oh5.f0;

/* loaded from: classes4.dex */
public final class y extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsVideoBackPreview f314913d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(SnsVideoBackPreview snsVideoBackPreview) {
        super(2);
        this.f314913d = snsVideoBackPreview;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$play$1");
        String str = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$play$1");
        StringBuilder sb6 = new StringBuilder("media id:");
        sb6.append(str);
        sb6.append(" localid:");
        SnsVideoBackPreview snsVideoBackPreview = this.f314913d;
        sb6.append(SnsVideoBackPreview.access$getLocalMediaId$p(snsVideoBackPreview));
        sb6.append(" objid:");
        iw3.g gVarAccess$getCoverInfo$p = SnsVideoBackPreview.access$getCoverInfo$p(snsVideoBackPreview);
        sb6.append(gVarAccess$getCoverInfo$p != null ? ((s1) gVarAccess$getCoverInfo$p).D0() : null);
        sb6.append(" download finish ret:");
        sb6.append(iIntValue);
        m2.j("Finder.SnsVideoBackPreview", sb6.toString(), null);
        if (iIntValue == 0 && kotlin.jvm.internal.o.b(SnsVideoBackPreview.access$getLocalMediaId$p(snsVideoBackPreview), str) && w6.k(SnsVideoBackPreview.access$getLocalVideoPath$p(snsVideoBackPreview))) {
            m2.j("Finder.SnsVideoBackPreview", "file local path:" + SnsVideoBackPreview.access$getLocalVideoPath$p(snsVideoBackPreview) + " length:" + w6.l(SnsVideoBackPreview.access$getLocalVideoPath$p(snsVideoBackPreview)), null);
            v1 v1VarRb = l4.Rb();
            iw3.g gVarAccess$getCoverInfo$p2 = SnsVideoBackPreview.access$getCoverInfo$p(snsVideoBackPreview);
            String userName = gVarAccess$getCoverInfo$p2 != null ? ((s1) gVarAccess$getCoverInfo$p2).getUserName() : null;
            iw3.g gVarAccess$getCoverInfo$p3 = SnsVideoBackPreview.access$getCoverInfo$p(snsVideoBackPreview);
            Long lD0 = gVarAccess$getCoverInfo$p3 != null ? ((s1) gVarAccess$getCoverInfo$p3).D0() : null;
            String strAccess$getLocalVideoPath$p = SnsVideoBackPreview.access$getLocalVideoPath$p(snsVideoBackPreview);
            v1VarRb.getClass();
            SnsMethodCalculate.markStartTimeMs("downloadVideo", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
            m2.j("MicroMsg.SnsCoverStorage", "downloadVideo user:" + userName + " id:" + lD0 + " path:" + strAccess$getLocalVideoPath$p + " size:" + w6.l(strAccess$getLocalVideoPath$p), null);
            if (userName == null || lD0 == null) {
                SnsMethodCalculate.markEndTimeMs("downloadVideo", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
            } else {
                s1 s1VarS0 = v1VarRb.S0(userName);
                if (kotlin.jvm.internal.o.b(s1VarS0.D0(), lD0) && s1VarS0.field_success) {
                    s1VarS0.field_localVideo = strAccess$getLocalVideoPath$p;
                    s1VarS0.field_size = w6.l(strAccess$getLocalVideoPath$p);
                    v1VarRb.e1(s1VarS0, false);
                    SnsMethodCalculate.markEndTimeMs("downloadVideo", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
                } else {
                    SnsMethodCalculate.markEndTimeMs("downloadVideo", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$play$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$play$1");
        return f0Var;
    }
}
