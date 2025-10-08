package fh1;

import com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLitePackageListUI;

/* loaded from: classes12.dex */
public final class w extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoamLitePackageListUI f229307d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f229308e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(RoamLitePackageListUI roamLitePackageListUI, int i16) {
        super(2);
        this.f229307d = roamLitePackageListUI;
        this.f229308e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f229308e | 1;
        RoamLitePackageListUI.M6(this.f229307d, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
