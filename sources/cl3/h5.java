package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerUDRUI;

/* loaded from: classes.dex */
public final class h5 implements wv4.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RepairerUDRUI f24840a;

    public h5(RepairerUDRUI repairerUDRUI) {
        this.f24840a = repairerUDRUI;
    }

    @Override // wv4.i
    public void a(int i16, int i17, String projectId, String str, int i18) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Repairer.RepairerUDRUI", " [CheckResourceTask]: fail projectId=" + projectId + " name=" + str + " errNo=" + i16 + " errCode=" + i17, null);
        com.tencent.mm.sdk.platformtools.x3.h(new f5(this.f24840a, i16, i17));
    }

    @Override // wv4.i
    public void c(String projectId, String name, int i16) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Repairer.RepairerUDRUI", " [CheckResourceTask]: success projectId=" + projectId + " name=" + name + " version=" + i16, null);
        com.tencent.mm.sdk.platformtools.x3.h(new g5(this.f24840a));
    }
}
