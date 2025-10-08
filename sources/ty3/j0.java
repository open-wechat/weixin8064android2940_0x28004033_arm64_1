package ty3;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.plugin.sns.model.d7;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import m04.l1;
import m04.q1;
import pw3.x0;
import rg0.j1;
import tw4.t4;
import tz3.t0;
import wq4.q84;

/* loaded from: classes4.dex */
public final class j0 extends UIComponent {

    /* renamed from: d */
    public final t4 f368172d;

    /* renamed from: e */
    public int f368173e;

    /* renamed from: f */
    public String f368174f;

    /* renamed from: g */
    public nz3.p f368175g;

    /* renamed from: h */
    public final tz3.e0 f368176h;

    /* renamed from: i */
    public l1 f368177i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f368172d = new g0(this);
        this.f368173e = -1;
        this.f368174f = "";
        this.f368176h = new tz3.e0();
    }

    public static final /* synthetic */ String B3(j0 j0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getLocalId$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
        String str = j0Var.f368174f;
        SnsMethodCalculate.markEndTimeMs("access$getLocalId$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
        return str;
    }

    public final String C3() {
        SnsMethodCalculate.markStartTimeMs("getCurrentMaterialPath", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
        nz3.p pVar = this.f368175g;
        if (pVar == null) {
            SnsMethodCalculate.markEndTimeMs("getCurrentMaterialPath", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
            return null;
        }
        q84 q84VarW0 = pVar.W0();
        if (q84VarW0 == null) {
            m2.j(d05.o.TAG, "getCurrentMaterialPath, media is null", null);
            SnsMethodCalculate.markEndTimeMs("getCurrentMaterialPath", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
            return null;
        }
        String strO = d7.o(pVar.c1(), pVar.W0());
        if (w6.k(strO)) {
            SnsMethodCalculate.markEndTimeMs("getCurrentMaterialPath", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
            return strO;
        }
        String str = f6.d(l4.ga(), q84VarW0.f408099d) + x0.T(q84VarW0);
        if (!TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("getCurrentMaterialPath", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
            return str;
        }
        m2.j(d05.o.TAG, "getCurrentMaterialPath, mediaPath is empty", null);
        SnsMethodCalculate.markEndTimeMs("getCurrentMaterialPath", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
        return null;
    }

    public final void D3() {
        m04.g gVar;
        SnsMethodCalculate.markStartTimeMs("showShareSheet", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
        m2.j(d05.o.TAG, "showShareSheet", null);
        nz3.p pVar = this.f368175g;
        if (pVar == null) {
            SnsMethodCalculate.markEndTimeMs("showShareSheet", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
            return;
        }
        q84 q84VarW0 = pVar.W0();
        if (q84VarW0 == null) {
            SnsMethodCalculate.markEndTimeMs("showShareSheet", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
            return;
        }
        l1 l1Var = new l1(getContext(), 4);
        l1Var.b(pVar.g1(), q84VarW0);
        SnsMethodCalculate.markStartTimeMs("initMenu", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
        ArrayList arrayList = new ArrayList();
        if (x8.D1(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("SIGHTCannotTransmitForFav"), 0) == 0) {
            arrayList.add(1003);
        }
        oq4.l.g("favorite");
        arrayList.add(1006);
        SnsMethodCalculate.markEndTimeMs("initMenu", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
        SnsMethodCalculate.markStartTimeMs("initSecondMenu", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(1013);
        if (x8.D1(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("SIGHTCannotTransmitForFav"), 0) == 0) {
            String strO = d7.o(pVar.c1(), q84VarW0);
            if (!w6.k(strO)) {
                strO = d7.m(pVar.c1());
                m2.s(d05.o.TAG, "initSecondMenu get relocated video path: %s", strO);
            }
            boolean zK = w6.k(getIntent().getStringExtra("intent_thumbpath"));
            boolean z16 = !TextUtils.isEmpty(strO) && w6.k(strO);
            m2.j(d05.o.TAG, "config can forward sight, thumb existed %B, video existed %B", Boolean.valueOf(zK), Boolean.valueOf(z16));
            if (zK && z16) {
                ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
                exDeviceHaveBindNetworkDeviceEvent.f51489g.f212579c = pVar.c1();
                exDeviceHaveBindNetworkDeviceEvent.e();
                if (exDeviceHaveBindNetworkDeviceEvent.f51490h.f212685a) {
                    arrayList2.add(1008);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("initSecondMenu", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
        l1Var.n(arrayList, arrayList2, null);
        l1Var.l(this.f368172d);
        l1Var.k(h0.f368163d);
        l1Var.m();
        this.f368177i = l1Var;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity");
        SnsFlexibleVideoActivity snsFlexibleVideoActivity = (SnsFlexibleVideoActivity) activity;
        SnsMethodCalculate.markStartTimeMs("tryEnableOpenMaterialsForCurrentMaterial", "com.tencent.mm.plugin.sns.ui.sheet.SnsFlexibleVideoActivityOpenMaterials");
        c1 c1VarA = d05.z.f207384a.a(snsFlexibleVideoActivity).a(j0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        j0 j0Var = (j0) c1VarA;
        SnsMethodCalculate.markStartTimeMs("getCurrentMaterialInfo", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
        String strC3 = j0Var.C3();
        if (strC3 == null || strC3.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("getCurrentMaterialInfo", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
            gVar = null;
        } else {
            m04.g gVar2 = new m04.g(MaterialModel.b(strC3, "mp4"), ta1.g.SNS_VIDEO);
            SnsMethodCalculate.markEndTimeMs("getCurrentMaterialInfo", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
            gVar = gVar2;
        }
        if (gVar == null) {
            m2.s("MicroMsg.AppBrandOpenMaterials_SnsFlexibleVideoActivity", "tryEnableOpenMaterialsForCurrentMaterial, currentMaterialInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("tryEnableOpenMaterialsForCurrentMaterial", "com.tencent.mm.plugin.sns.ui.sheet.SnsFlexibleVideoActivityOpenMaterials");
        } else {
            String strC32 = j0Var.C3();
            m2.j("MicroMsg.AppBrandOpenMaterials_SnsFlexibleVideoActivity", "tryEnableOpenMaterialsForCurrentMaterial, currentMaterialInfo: " + gVar, null);
            kotlinx.coroutines.l.d(us4.m.b(snsFlexibleVideoActivity), null, null, new q1(snsFlexibleVideoActivity, gVar, j0Var, strC32, null), 3, null);
            SnsMethodCalculate.markEndTimeMs("tryEnableOpenMaterialsForCurrentMaterial", "com.tencent.mm.plugin.sns.ui.sheet.SnsFlexibleVideoActivityOpenMaterials");
        }
        SnsMethodCalculate.markEndTimeMs("showShareSheet", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object E3(java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            java.lang.String r0 = "startDownload"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r8 instanceof ty3.i0
            if (r2 == 0) goto L1b
            r2 = r8
            ty3.i0 r2 = (ty3.i0) r2
            int r3 = r2.f368170g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.f368170g = r3
            goto L20
        L1b:
            ty3.i0 r2 = new ty3.i0
            r2.<init>(r6, r8)
        L20:
            java.lang.Object r8 = r2.f368168e
            uh5.a r3 = uh5.a.f373049d
            int r4 = r2.f368170g
            r5 = 1
            if (r4 == 0) goto L3e
            if (r4 != r5) goto L33
            java.lang.Object r7 = r2.f368167d
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L53
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r7
        L3e:
            kotlin.ResultKt.throwOnFailure(r8)
            r2.f368167d = r7
            r2.f368170g = r5
            tz3.e0 r8 = r6.f368176h
            r4 = 30
            java.lang.Object r8 = r8.b(r4, r2)
            if (r8 != r3) goto L53
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        L53:
            java.lang.String r8 = (java.lang.String) r8
            com.tencent.mm.vfs.w6.c(r8, r7)
            boolean r7 = com.tencent.mm.vfs.w6.k(r7)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ty3.j0.E3(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x008c  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r21, int r22, android.content.Intent r23) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ty3.j0.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
        this.f368173e = getIntent().getIntExtra("intent_from_scene", -1);
        String stringExtra = getIntent().getStringExtra("intent_localid");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f368174f = stringExtra;
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(pz3.g.class);
        }
        nz3.p pVarO3 = ((pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class)).O3(this.f368174f);
        this.f368175g = pVarO3;
        if (pVarO3 != null) {
            tz3.e0 e0Var = this.f368176h;
            Activity context = getContext();
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.rpo);
            kotlin.jvm.internal.o.f(callbackFindViewById, "findViewById(...)");
            e0Var.d(context, (t0) callbackFindViewById, pVarO3);
        }
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
        this.f368176h.e();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
    }
}
