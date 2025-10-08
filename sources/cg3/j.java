package cg3;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceSmallCategory;
import com.tencent.mm.ui.base.preference.h0;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.jr3;
import wq4.lr3;
import wq4.za;
import yy0.t1;

/* loaded from: classes4.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ lr3 f23677d;

    /* renamed from: e */
    public final /* synthetic */ jr3 f23678e;

    /* renamed from: f */
    public final /* synthetic */ o f23679f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(lr3 lr3Var, jr3 jr3Var, o oVar, Continuation continuation) {
        super(2, continuation);
        this.f23677d = lr3Var;
        this.f23678e = jr3Var;
        this.f23679f = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f23677d, this.f23678e, this.f23679f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        j jVar = (j) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        jVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        lr3 lr3Var = this.f23677d;
        jr3 jr3Var = this.f23678e;
        o oVar = this.f23679f;
        if (lr3Var == null && jr3Var == null && !oVar.B3().f145121f.u2()) {
            m2.j("NewBizInfoSettingJsApiUIC", "show empty view!", null);
            oVar.C3(true, oVar.B3().f145120e);
        } else {
            if (t1.b(oVar.f23691g)) {
                oVar.f23691g = jr3Var != null ? jr3Var.f402646d : null;
            }
            oVar.B3().f145131s.add(oVar);
            o.f23687m = jr3Var;
            if (jr3Var == null) {
                m2.j("NewBizInfoSettingJsApiUIC", "resp == null", null);
            } else {
                LinkedList<za> linkedList = jr3Var.f402647e;
                m2.j("NewBizInfoSettingJsApiUIC", "scopeList.size = " + linkedList.size(), null);
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    if (((za) it.next()).f415876f != 0) {
                        oVar.f23688d++;
                    }
                }
                m2.j("NewBizInfoSettingJsApiUIC", "effectiveAuthScopeItemNum = " + oVar.f23688d, null);
                int i16 = oVar.f23688d;
                if (i16 > 0) {
                    for (int i17 = 0; i17 < 4; i17++) {
                        ((h0) oVar.B3().f145120e).d(new PreferenceSmallCategory(oVar.getContext(), null), -1);
                    }
                    Preference preference = new Preference(oVar.getContext());
                    preference.G = R.layout.a23;
                    String string = oVar.getResources().getString(R.string.bc6);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{oVar.f23689e}, 1));
                    kotlin.jvm.internal.o.f(str, "format(...)");
                    preference.S(str);
                    ((h0) oVar.B3().f145120e).d(preference, -1);
                    for (za zaVar : linkedList) {
                        if (zaVar.f415876f != 0) {
                            CheckBoxPreference checkBoxPreference = new CheckBoxPreference(oVar.getContext());
                            checkBoxPreference.S(zaVar.f415875e);
                            checkBoxPreference.K = zaVar.f415876f == 1;
                            checkBoxPreference.J(zaVar.f415874d);
                            checkBoxPreference.f186195v = false;
                            ((h0) oVar.B3().f145120e).d(checkBoxPreference, -1);
                            m2.j("NewBizInfoSettingJsApiUIC", "add preference: %s", zaVar.f415875e);
                        }
                    }
                    oVar.C3(false, oVar.B3().f145120e);
                } else if (i16 == 0 && jr3Var.f402648f.size() == 0) {
                    oVar.B3().f145121f.u2();
                }
            }
            if (jr3Var == null) {
                m2.j("NewBizInfoSettingJsApiUIC", "resp == null", null);
            } else if (jr3Var.f402648f.size() == 0) {
                m2.j("NewBizInfoSettingJsApiUIC", "privacy_scope_item_list.size == 0", null);
            } else {
                ((h0) oVar.B3().f145120e).d(new PreferenceSmallCategory(oVar.getContext(), null), -1);
                Preference preference2 = new Preference(oVar.getContext());
                preference2.G = R.layout.byv;
                preference2.S(oVar.getResources().getString(R.string.bc8));
                preference2.J("NewBizInfoAuthMainUI");
                ((h0) oVar.B3().f145120e).d(preference2, -1);
            }
            ((h0) oVar.B3().f145120e).d(new PreferenceSmallCategory(oVar.getContext(), null), -1);
            Preference preference3 = new Preference(oVar.getContext());
            preference3.G = R.layout.byv;
            preference3.S(oVar.getResources().getString(R.string.an6));
            preference3.J("NewBizInfoRecordUI");
            ((h0) oVar.B3().f145120e).d(preference3, -1);
            oVar.C3(false, oVar.B3().f145120e);
        }
        return f0.f319900a;
    }
}
