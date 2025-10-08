package nz4;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.report.l;
import ft4.f;
import jy4.n;
import kotlin.jvm.internal.o;
import nt0.kc;
import nz4.p1;

/* loaded from: classes13.dex */
public final class p1 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f315732d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f315733e;

    /* renamed from: k6, reason: collision with root package name */
    public final oh5.g f315734k6;

    /* renamed from: l6, reason: collision with root package name */
    public final IListener f315735l6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f315734k6 = oh5.h.a(t.c.C);
        this.f315732d = oh5.h.a(new o1(this));
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f315735l6 = new IListener<LiteAppLifeCycleEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.uic.file.FilePreviewUIC$liteAppDestroyListener$1
            {
                this.__eventId = 1907495603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                f fVarD3;
                LiteAppLifeCycleEvent event = (LiteAppLifeCycleEvent) iEvent;
                o.g(event, "event");
                if (event.f51815g.f214096a != 3) {
                    return false;
                }
                p1 p1Var = this.f190237p;
                if (p1Var.a().m().getVisibility() != 0 || (fVarD3 = p1Var.D3()) == null) {
                    return false;
                }
                n nVar = new n(l.f196542i);
                nVar.f284759c = true;
                fVarD3.v(nVar);
                return false;
            }
        };
    }

    public static final void I3(p1 p1Var) {
        p1Var.getClass();
        try {
            jy4.e eVarK3 = p1Var.K3();
            if ((eVarK3 != null ? eVarK3.f284737i : null) == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.FilePreviewUIC", "simpleMsgInfo is null", null);
                return;
            }
            String strJ3 = p1Var.J3();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FilePreviewUIC", "previewFile query: " + strJ3, null);
            p1Var.L3(strJ3);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.FilePreviewUIC", "Preview file error", e16);
        }
    }

    public final String J3() {
        String str;
        g73.f fVar;
        jy4.e eVarK3 = K3();
        if (eVarK3 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.FilePreviewUIC", "", null);
            return "";
        }
        String str2 = eVarK3.A;
        boolean z16 = false;
        if (str2 == null || str2.length() == 0) {
            str2 = null;
        }
        if (str2 == null) {
            str2 = eVarK3.B;
        }
        jy4.e eVarK32 = K3();
        int iFloor = (eVarK32 == null || (fVar = eVarK32.f284737i) == null) ? 0 : (int) Math.floor((1209600 - kc.f(fVar.getLong(fVar.f236587d + 2) / 1000)) / 86400.0d);
        if (!eVarK3.f284740o || (str = eVarK3.f284741p) == null) {
            str = "";
        }
        i8 i8Var = eVarK3.f284733e;
        if (i8Var != null && i8Var.J0() == 1) {
            z16 = true;
        }
        int i16 = z16 ? 1 : 2;
        StringBuilder sb6 = new StringBuilder("fileId=");
        sb6.append(str2);
        sb6.append("&aesKey=");
        sb6.append(eVarK3.C);
        sb6.append("&fileSize=");
        sb6.append(eVarK3.f284749x);
        sb6.append("&fileExt=");
        sb6.append(eVarK3.f284748w);
        sb6.append("&expiredIn=");
        sb6.append(iFloor);
        sb6.append("&fileName=");
        sb6.append(eVarK3.f284747v);
        sb6.append("&sendSource=");
        sb6.append(i16);
        sb6.append("&msgSvrId=");
        g73.f fVar2 = eVarK3.f284737i;
        sb6.append(fVar2 != null ? Long.valueOf(fVar2.getLong(fVar2.f236587d + 1)) : null);
        sb6.append("&chatName=");
        String str3 = eVarK3.f284736h;
        sb6.append(str3 != null ? str3 : "");
        sb6.append("&extInfo=");
        sb6.append(str);
        return sb6.toString();
    }

    public final jy4.e K3() {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            return (jy4.e) fVarD3.getState();
        }
        return null;
    }

    public final void L3(String str) {
        int iIntValue = ((Number) ((oh5.n) this.f315734k6).getValue()).intValue();
        float fIntValue = 1 <= iIntValue && iIntValue < 101 ? ((Number) ((oh5.n) r0).getValue()).intValue() / 100.0f : 0.85f;
        Bundle bundle = new Bundle();
        bundle.putString("appId", "wxalite1bb2f5d7cc00eda04a5fa173bf6643b8");
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, "pages/home");
        bundle.putString("query", str);
        bundle.putBoolean("isHalfScreen", true);
        bundle.putDouble("heightPercent", fIntValue);
        bundle.putBoolean("enableDragToCloseInHalfScreen", true);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(getContext(), bundle, true, false, new n1(this));
    }

    public final hl.v a() {
        return (hl.v) ((oh5.n) this.f315732d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f315735l6.alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f315735l6.dead();
    }
}
