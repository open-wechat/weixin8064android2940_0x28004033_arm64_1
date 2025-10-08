package bg1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.HashSet;

/* loaded from: classes14.dex */
public class z implements zf1.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f15483a;

    public z(d0 d0Var) {
        this.f15483a = d0Var;
    }

    @Override // zf1.c
    public void D(int i16) {
        x3.h(new y(this, new HashSet(this.f15483a.f15410l), i16));
    }

    @Override // zf1.c
    public void E(boolean z16) {
        this.f15483a.e(z16);
    }

    @Override // zf1.c
    public void F() {
        m2.j("MicroMsg.BackupMoveServer", "onBackupFinish", null);
        dg1.e.a();
        d.i();
        zf1.f.d().edit().putStringSet("BACKUP_SELECT_SESSION_LIST", null);
        hg1.i.c0(21);
    }
}
