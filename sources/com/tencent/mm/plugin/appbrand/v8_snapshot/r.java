package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.vfs.r6;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes8.dex */
public final class r extends bv4.w implements e1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f85561d;

    public r() {
        k2.f85501a.getClass();
        this.f85561d = k2.f85512l ? f3.f85458d : w.f85586d;
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.e1
    public void Cg(WxaPkgV8SnapshotInfo snapshotInfo) {
        kotlin.jvm.internal.o.g(snapshotInfo, "snapshotInfo");
        this.f85561d.Cg(snapshotInfo);
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.e1
    public boolean E6(r6 file) {
        kotlin.jvm.internal.o.g(file, "file");
        return this.f85561d.E6(file);
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.e1
    public void R5(WxaPkgV8SnapshotInfo snapshotInfo) {
        kotlin.jvm.internal.o.g(snapshotInfo, "snapshotInfo");
        this.f85561d.R5(snapshotInfo);
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.e1
    public boolean W8(String wxaPkgPath) {
        kotlin.jvm.internal.o.g(wxaPkgPath, "wxaPkgPath");
        return this.f85561d.W8(wxaPkgPath);
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.e1
    public boolean ab(int i16) {
        return this.f85561d.ab(i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.e1
    public WxaPkgV8SnapshotInfo i5() {
        return this.f85561d.i5();
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.e1
    public WxaPkgV8SnapshotInfo o4(ICommLibReader reader, l3 category) {
        kotlin.jvm.internal.o.g(reader, "reader");
        kotlin.jvm.internal.o.g(category, "category");
        return this.f85561d.o4(reader, category);
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.e1
    public void p4(WxaPkgV8SnapshotInfo snapshotInfo) {
        kotlin.jvm.internal.o.g(snapshotInfo, "snapshotInfo");
        this.f85561d.p4(snapshotInfo);
    }
}
