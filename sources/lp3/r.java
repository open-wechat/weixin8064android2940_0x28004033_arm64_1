package lp3;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class r implements wv4.i {

    /* renamed from: a */
    public final /* synthetic */ Continuation f299142a;

    public r(Continuation continuation) {
        this.f299142a = continuation;
    }

    @Override // wv4.i
    public void a(int i16, int i17, String projectId, String str, int i18) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        m2.e("MicroMsg.SettingsHearingAidInitUI", "downloadResources remote fail, errNo: " + i16 + ", errCode: " + i17 + ", projectId: " + projectId + ", name: " + str + ", version: " + i18, null);
        t.f299152d.set(false);
        Result.Companion companion = Result.INSTANCE;
        this.f299142a.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
    }

    @Override // wv4.i
    public void c(String projectId, String name, int i16) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        if (((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma(projectId, name) != null) {
            m2.j("MicroMsg.SettingsHearingAidInitUI", "downloadResources remote success", null);
            t.f299151c.set(true);
        } else {
            m2.e("MicroMsg.SettingsHearingAidInitUI", "downloadResources remote fail", null);
        }
        t.f299152d.set(false);
        Result.Companion companion = Result.INSTANCE;
        this.f299142a.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
    }
}
