package fh1;

import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.roamlite.CreateRoamLitePkgUI;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CreateRoamLitePkgUI f229257d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(CreateRoamLitePkgUI createRoamLitePkgUI) {
        super(1);
        this.f229257d = createRoamLitePkgUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        RoamBackupRecoverReport28098Struct it = (RoamBackupRecoverReport28098Struct) obj;
        kotlin.jvm.internal.o.g(it, "it");
        WeakReference weakReference = CreateRoamLitePkgUI.f87270t;
        this.f229257d.getClass();
        it.f57147i = 0;
        return oh5.f0.f319900a;
    }
}
