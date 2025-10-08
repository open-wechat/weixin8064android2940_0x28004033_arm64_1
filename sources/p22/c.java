package p22;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import g32.a6;
import g32.b6;
import kotlin.jvm.internal.o;
import rg0.j1;
import wq4.kw5;
import wq4.ng2;
import wq4.pg2;

/* loaded from: classes2.dex */
public final class c implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final AppCompatActivity f323754d;

    /* renamed from: e, reason: collision with root package name */
    public final kw5 f323755e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f323756f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f323757g;

    /* renamed from: h, reason: collision with root package name */
    public ng2 f323758h;

    /* renamed from: i, reason: collision with root package name */
    public pg2 f323759i;

    public c(AppCompatActivity context, kw5 kw5Var) {
        o.g(context, "context");
        this.f323754d = context;
        this.f323755e = kw5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0278  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(wq4.pg2 r26) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 794
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p22.c.a(wq4.pg2):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:233:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x088f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(wq4.ng2 r38) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2648
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p22.c.b(wq4.ng2):void");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws Resources.NotFoundException {
        if (n1Var instanceof a6) {
            j1.n().f345592b.s(19576, this);
            if (i16 == 0 && i17 == 0) {
                com.tencent.mm.protobuf.f fVar = ((a6) n1Var).f235366g.f66621b.f66604a;
                o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderPoiBasicInfoResponse");
                this.f323758h = (ng2) fVar;
            } else {
                m2.e("FinderPoiGroupBuyHandler", "errCode=" + i17 + ", errMsg=" + str, null);
                this.f323756f = false;
            }
        } else if (n1Var instanceof b6) {
            j1.n().f345592b.s(12900, this);
            if (i16 == 0 && i17 == 0) {
                com.tencent.mm.protobuf.f fVar2 = ((b6) n1Var).f235380g.f66621b.f66604a;
                o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderPoiGroupBuyResponse");
                this.f323759i = (pg2) fVar2;
            } else {
                m2.e("FinderPoiGroupBuyHandler", "errCode=" + i17 + ", errMsg=" + str, null);
                this.f323757g = false;
            }
        }
        if (this.f323756f && this.f323757g) {
            ng2 ng2Var = this.f323758h;
            pg2 pg2Var = this.f323759i;
            if (ng2Var == null || pg2Var == null) {
                return;
            }
            b(ng2Var);
            a(pg2Var);
            return;
        }
        ng2 ng2Var2 = this.f323758h;
        if (ng2Var2 != null) {
            b(ng2Var2);
        }
        pg2 pg2Var2 = this.f323759i;
        if (pg2Var2 != null) {
            a(pg2Var2);
        }
    }
}
