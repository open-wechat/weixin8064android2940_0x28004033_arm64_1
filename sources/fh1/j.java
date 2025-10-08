package fh1;

import android.widget.Button;
import com.tencent.mm.plugin.backup.roambackup.roamlite.CreateRoamLitePkgUI;
import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.mm.plugin.backup.roambackup.x1;
import com.tencent.mm.plugin.backup.roambackup.z1;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.concurrent.CancellationException;

/* loaded from: classes7.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ih1.d f229259d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CreateRoamLitePkgUI f229260e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r3 f229261f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ih1.d dVar, CreateRoamLitePkgUI createRoamLitePkgUI, r3 r3Var) {
        super(1);
        this.f229259d = dVar;
        this.f229260e = createRoamLitePkgUI;
        this.f229261f = r3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Throwable th6 = (Throwable) obj;
        z1 z1Var = z1.f87555a;
        x1 x1Var = x1.f87511p;
        ih1.d dVar = this.f229259d;
        CreateRoamLitePkgUI createRoamLitePkgUI = this.f229260e;
        BackupRangeInfo backupRangeInfo = createRoamLitePkgUI.f87278o;
        if (backupRangeInfo == null) {
            kotlin.jvm.internal.o.o("rangeInfo");
            throw null;
        }
        z1.a(z1Var, x1Var, null, null, dVar, backupRangeInfo, new i(createRoamLitePkgUI), 6, null);
        if (!createRoamLitePkgUI.f87281r && (th6 instanceof CancellationException)) {
            createRoamLitePkgUI.f87282s = 1;
        }
        this.f229261f.dismiss();
        Button button = createRoamLitePkgUI.f87277n;
        if (button != null) {
            button.setEnabled(true);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("createBtn");
        throw null;
    }
}
