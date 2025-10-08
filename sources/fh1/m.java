package fh1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.roamlite.CreateRoamLitePkgUI;
import com.tencent.mm.plugin.backup.roambackup.w1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r1;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f229267d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f229268e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CreateRoamLitePkgUI f229269f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(com.tencent.wechat.aff.affroam.g gVar, CreateRoamLitePkgUI createRoamLitePkgUI, Continuation continuation) {
        super(2, continuation);
        this.f229268e = gVar;
        this.f229269f = createRoamLitePkgUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f229268e, this.f229269f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f229267d;
        CreateRoamLitePkgUI createRoamLitePkgUI = this.f229269f;
        try {
        } catch (w1 unused) {
            com.tencent.mm.plugin.backup.roambackup.q0 q0Var = com.tencent.mm.plugin.backup.roambackup.q0.f87256a;
            this.f229267d = 3;
            obj = q0Var.f(false, this);
            if (obj == aVar) {
                return aVar;
            }
        }
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.plugin.backup.roambackup.q0 q0Var2 = com.tencent.mm.plugin.backup.roambackup.q0.f87256a;
            com.tencent.wechat.aff.affroam.g backupPackage = this.f229268e;
            kotlin.jvm.internal.o.f(backupPackage, "$backupPackage");
            this.f229267d = 1;
            th5.n nVar = new th5.n(uh5.f.b(this));
            com.tencent.mm.plugin.backup.roambackup.u.f87310a.e().a(ph5.c0.d(backupPackage), new com.tencent.mm.plugin.backup.roambackup.x(nVar));
            obj = nVar.a();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                    r1 r1Var = new r1(createRoamLitePkgUI);
                    r1Var.g(createRoamLitePkgUI.getString(R.string.o5d));
                    r1Var.m(R.string.f46425vi);
                    r1Var.l(new k(createRoamLitePkgUI));
                    r1Var.o();
                    return oh5.f0.f319900a;
                }
                if (i16 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ArrayList arrayList = (ArrayList) obj;
                m2.j("MM.Roam.CreateRoamLitePkgUI", "Create package failed, count of packages is " + arrayList.size(), null);
                int i17 = arrayList.size() >= 100 ? R.string.mx5 : R.string.f48651o52;
                r1 r1Var2 = new r1(createRoamLitePkgUI);
                r1Var2.g(createRoamLitePkgUI.getString(i17));
                r1Var2.m(R.string.f46425vi);
                r1Var2.l(l.f229265a);
                r1Var2.o();
                createRoamLitePkgUI.f87282s = 2;
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        long jLongValue = ((Number) obj).longValue();
        createRoamLitePkgUI.f87282s = 0;
        String str = createRoamLitePkgUI.f87280q;
        if (str == null) {
            kotlin.jvm.internal.o.o("sessionId");
            throw null;
        }
        createRoamLitePkgUI.M6(jLongValue, str, 0);
        createRoamLitePkgUI.f87281r = true;
        this.f229267d = 2;
        if (j1.b(15000L, this) == aVar) {
            return aVar;
        }
        r1 r1Var3 = new r1(createRoamLitePkgUI);
        r1Var3.g(createRoamLitePkgUI.getString(R.string.o5d));
        r1Var3.m(R.string.f46425vi);
        r1Var3.l(new k(createRoamLitePkgUI));
        r1Var3.o();
        return oh5.f0.f319900a;
    }
}
