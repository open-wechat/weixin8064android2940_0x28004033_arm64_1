package com.tencent.mm.plugin.finder.viewmodel.component;

import android.graphics.Paint;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import wq4.hp2;
import wq4.ip2;
import wq4.n47;

/* loaded from: classes2.dex */
public final class s60 extends UIComponent {

    /* renamed from: d */
    public final HashMap f127734d;

    /* renamed from: e */
    public final int f127735e;

    /* renamed from: f */
    public View f127736f;

    /* renamed from: g */
    public TextView f127737g;

    /* renamed from: h */
    public TextView f127738h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s60(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127734d = new HashMap();
        this.f127735e = D3();
    }

    public static final String B3(s60 s60Var, String str, Paint paint, int i16) {
        s60Var.getClass();
        String strSubstring = "";
        if ((str.length() == 0) || paint == null || paint.getTextSize() <= 0.0f || i16 <= 0) {
            return "";
        }
        int length = str.length();
        int i17 = 0;
        int i18 = 0;
        while (i17 < length) {
            i18 = ((i17 + length) + 1) / 2;
            strSubstring = str.substring(0, i18);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            float fMeasureText = paint.measureText(strSubstring);
            float f16 = i16;
            if (fMeasureText < f16) {
                i17 = i18;
            } else if (fMeasureText > f16) {
                length = i18 - 1;
            } else {
                length = i18;
                i17 = length;
            }
        }
        if (i17 == i18) {
            return strSubstring;
        }
        String strSubstring2 = str.substring(0, i17);
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    public final String C3(long j16) {
        r60 r60Var = (r60) this.f127734d.get(Long.valueOf(j16));
        List list = r60Var != null ? r60Var.f127634k : null;
        if (list == null || list.isEmpty()) {
            return "30000";
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            n47 n47VarA = n47.a(((hp2) it.next()).getInteger(0));
            String string = n47VarA != null ? n47VarA.toString() : null;
            if (string != null) {
                arrayList.add(string);
            }
        }
        String strE0 = ph5.n0.e0(arrayList, "#", null, null, 0, null, null, 62, null);
        String str = strE0.length() > 0 ? strE0 : null;
        return str == null ? "30000" : str;
    }

    public final int D3() {
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(getContext());
        return pgVarA.f196354a - (getContext().getResources().getDimensionPixelSize(R.dimen.c9) * 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:263:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x01a6 A[LOOP:1: B:253:0x0174->B:265:0x01a6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:336:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x01ac A[EDGE_INSN: B:353:0x01ac->B:266:0x01ac BREAK  A[LOOP:1: B:253:0x0174->B:265:0x01a6], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E3(long r35, int r37) {
        /*
            Method dump skipped, instructions count: 1158
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.s60.E3(long, int):void");
    }

    public final void F3(c75.s0 s0Var, boolean z16) {
        View view;
        sh shVarF3;
        if (s0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderSubtitleUIC", "resetContainer holder is null", null);
            this.f127736f = null;
        }
        if (z16) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            di diVar = (di) d05.z.f207384a.a(activity).e(di.class);
            if (diVar == null || (shVarF3 = diVar.F3()) == null) {
                this.f127736f = null;
                com.tencent.mm.sdk.platformtools.m2.j("FinderSubtitleUIC", "resetContainer find container error", null);
            } else {
                this.f127736f = shVarF3.findViewById(R.id.t58);
            }
        } else {
            this.f127736f = (s0Var == null || (view = s0Var.itemView) == null) ? null : view.findViewById(R.id.t58);
        }
        View view2 = this.f127736f;
        this.f127737g = view2 != null ? (TextView) view2.findViewById(R.id.t59) : null;
        View view3 = this.f127736f;
        this.f127738h = view3 != null ? (TextView) view3.findViewById(R.id.t5_) : null;
    }

    public final void G3(long j16, List languages) {
        kotlin.jvm.internal.o.g(languages, "languages");
        r60 r60Var = (r60) this.f127734d.get(Long.valueOf(j16));
        if (r60Var != null) {
            r60Var.f127634k = languages;
            int size = languages.size();
            s60 s60Var = r60Var.f127636m;
            if (size == 0) {
                tw4.u7.h(s60Var.getContext(), s60Var.getString(R.string.nsq));
            } else {
                tw4.u7.h(s60Var.getContext(), s60Var.getString(R.string.nsp));
            }
            r60Var.e((ip2) ph5.n0.Y(r60Var.f127632i, r60Var.f127633j));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s60(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f127734d = new HashMap();
        this.f127735e = D3();
    }
}
