package b35;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class e extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f11719d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f11720e;

    /* renamed from: f, reason: collision with root package name */
    public fs2.c f11721f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f11719d = oh5.h.a(new d(this));
        this.f11720e = oh5.h.a(b.f11697d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Throwable] */
    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        Object[] objArr;
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("chatroommemberlist");
        List listT0 = stringArrayListExtra != null ? ph5.n0.T0(ph5.n0.T(stringArrayListExtra)) : new ArrayList();
        ArrayList<String> stringArrayListExtra2 = getIntent().getStringArrayListExtra("chatroomlist");
        List listT02 = stringArrayListExtra2 != null ? ph5.n0.T0(ph5.n0.T(stringArrayListExtra2)) : new ArrayList();
        ArrayList arrayList = new ArrayList();
        Object[] objArr2 = null;
        if ((!listT02.isEmpty()) && (!listT0.isEmpty())) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getActivity().getString(R.string.o6l));
            ArrayList arrayList2 = new ArrayList();
            zu4.d dVar = zu4.e.f447591a;
            Iterator it = ((ArrayList) dVar.f(listT0)).iterator();
            while (it.hasNext()) {
                String strS0 = ((d3) it.next()).S0();
                SpannableString spannableString = new SpannableString(strS0);
                spannableString.setSpan(new ForegroundColorSpan(getActivity().getColor(R.color.Brand_100)), 0, strS0.length(), 33);
                arrayList2.add(spannableString);
            }
            Iterator it5 = arrayList2.iterator();
            int i16 = 0;
            while (it5.hasNext()) {
                Object next = it5.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                CharSequence charSequence = (CharSequence) next;
                if (i16 > 0) {
                    spannableStringBuilder.append((CharSequence) getActivity().getString(R.string.o6m));
                }
                spannableStringBuilder.append(charSequence);
                i16 = i17;
            }
            List listF = dVar.f(listT02);
            List listA = zu4.b.f447590a.a(listT02);
            int i18 = 0;
            for (Object obj : listF) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    ?? r96 = objArr2;
                    ph5.c0.p();
                    throw r96;
                }
                d3 d3Var = (d3) obj;
                m2.j("MicroMsg.MoreDuplicateGroupUIC", "Processing contact " + i18 + ": " + d3Var.h1(), objArr2);
                e2 e2Var = (e2) ph5.n0.Y(listA, i18);
                if (e2Var != null) {
                    u25.d dVar2 = new u25.d(null, null, 0, 0, i18, 0, null, false, 239, null);
                    s25.h hVar = s25.j.G;
                    int i26 = s25.j.I;
                    String strH1 = d3Var.h1();
                    kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                    s25.j jVarA = u25.d.f369206i.a(getActivity(), hVar.a(strH1, i26, i18), d3Var, i26, dVar2);
                    jVarA.f351545x = false;
                    jVarA.f351547z = true;
                    jVarA.A = true;
                    jVarA.E = e2Var.field_memberCount;
                    jVarA.k(spannableStringBuilder);
                    arrayList.add(jVarA);
                    objArr = null;
                } else {
                    objArr = null;
                    m2.s("MicroMsg.MoreDuplicateGroupUIC", "chatroomMemberList missing for index " + i18, null);
                }
                objArr2 = objArr;
                i18 = i19;
            }
        }
        String stringExtra = getIntent().getStringExtra("detail_query");
        m2.j("MicroMsg.MoreDuplicateGroupUIC", "selectedMemberList: " + listT0.size() + ", chatroomList: " + listT02.size() + ", originQuery: " + stringExtra, null);
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new c(arrayList, this, stringExtra));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        if (this.f11721f != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(this.f11721f);
        }
        this.f11721f = null;
    }
}
