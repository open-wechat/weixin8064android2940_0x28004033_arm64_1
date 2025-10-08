package p92;

import ah0.v;
import android.content.Context;
import android.view.View;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import pp2.qa;
import qa2.s;
import yc2.h0;
import yc2.i4;
import yc2.m2;
import yc2.n2;

/* loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f325821d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f325822e;

    public a(e eVar, c cVar) {
        this.f325821d = eVar;
        this.f325822e = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/condition/FinderLiveMicConditionPanelWidget$MicConditionAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e eVar = this.f325821d;
        Iterator it = eVar.f325832o.iterator();
        while (it.hasNext()) {
            ((c) it.next()).f325825b = false;
        }
        c cVar = this.f325822e;
        int i17 = 1;
        cVar.f325825b = true;
        eVar.a();
        int i18 = (int) eVar.f325833p;
        String str = cVar.f325824a;
        Context context = eVar.f111732d;
        if (o.b(str, context.getResources().getString(R.string.duu))) {
            m mVarC = n0.c(h0.class);
            o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            i4 i4Var = i4.f434028x;
            n2 n2Var = n2.f434156e;
            qa.L6(qaVar, i4Var, String.valueOf(4), null, 4, null);
            Pattern pattern = v.f3296a;
            i16 = (i18 & (-5) & (-3) & (-129)) | 1;
            i17 = 2;
        } else {
            if (o.b(str, context.getResources().getString(R.string.dur)) ? true : o.b(str, context.getResources().getString(R.string.mjd))) {
                m mVarC2 = n0.c(h0.class);
                o.f(mVarC2, "getService(...)");
                qa qaVar2 = (qa) mVarC2;
                i4 i4Var2 = i4.f434028x;
                n2 n2Var2 = n2.f434156e;
                qa.L6(qaVar2, i4Var2, String.valueOf(5), null, 4, null);
                Pattern pattern2 = v.f3296a;
                i16 = (i18 & (-5) & (-2) & (-129)) | 2;
                i17 = 3;
            } else if (o.b(str, context.getResources().getString(R.string.dup))) {
                m mVarC3 = n0.c(h0.class);
                o.f(mVarC3, "getService(...)");
                qa qaVar3 = (qa) mVarC3;
                i4 i4Var3 = i4.f434028x;
                n2 n2Var3 = n2.f434156e;
                qa.L6(qaVar3, i4Var3, String.valueOf(7), null, 4, null);
                Pattern pattern3 = v.f3296a;
                i16 = (i18 & (-2) & (-3) & (-129)) | 4;
                i17 = 4;
            } else if (o.b(str, context.getResources().getString(R.string.lz6))) {
                Pattern pattern4 = v.f3296a;
                i16 = (i18 & (-2) & (-3) & (-5)) | 128;
            } else {
                m mVarC4 = n0.c(h0.class);
                o.f(mVarC4, "getService(...)");
                qa qaVar4 = (qa) mVarC4;
                i4 i4Var4 = i4.f434028x;
                n2 n2Var4 = n2.f434156e;
                qa.L6(qaVar4, i4Var4, String.valueOf(3), null, 4, null);
                Pattern pattern5 = v.f3296a;
                i16 = i18 & (-5) & (-2) & (-3) & (-129);
            }
        }
        s.b(s.f334078a, m2.A, String.valueOf(i17), null, 0, 0, 28, null);
        eVar.f325829i.invoke(Boolean.TRUE, Long.valueOf(i16));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/condition/FinderLiveMicConditionPanelWidget$MicConditionAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
