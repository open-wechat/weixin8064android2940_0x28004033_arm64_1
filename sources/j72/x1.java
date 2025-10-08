package j72;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f278408d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f278409e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f278410f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f278411g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f278412h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(c2 c2Var, String str, TextView textView, View view, String str2) {
        super(4);
        this.f278408d = c2Var;
        this.f278409e = str;
        this.f278410f = textView;
        this.f278411g = view;
        this.f278412h = str2;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) throws JSONException {
        androidx.recyclerview.widget.c2 adapter = (androidx.recyclerview.widget.c2) obj;
        View view = (View) obj2;
        int iIntValue = ((Number) obj3).intValue();
        c75.s0 holder = (c75.s0) obj4;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        c2 c2Var = this.f278408d;
        boolean z16 = c2Var.f278137g;
        String str = c2Var.f278133c;
        if (z16) {
            ArrayList arrayList = c2Var.f278135e;
            d2 d2Var = (d2) ph5.n0.Y(arrayList, iIntValue);
            if (d2Var != null) {
                boolean z17 = d2Var.f278148e;
                m2.j(str, "click pos:" + iIntValue + ", preSelected:" + z17, null);
                if (z17) {
                    d2Var.f278148e = false;
                    this.f278408d.d(this.f278409e, this.f278410f, this.f278411g, this.f278412h, false);
                    this.f278410f.setOnClickListener(u1.f278362d);
                } else {
                    Iterator it = arrayList.iterator();
                    int i16 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i16 = -1;
                            break;
                        }
                        if (((d2) it.next()).f278148e) {
                            break;
                        }
                        i16++;
                    }
                    if (i16 >= 0 && i16 < arrayList.size()) {
                        m2.j(str, "reset last:" + i16, null);
                        d2 d2Var2 = (d2) ph5.n0.Y(arrayList, i16);
                        if (d2Var2 != null) {
                            d2Var2.f278148e = false;
                        }
                        adapter.notifyItemChanged(i16);
                    }
                    d2Var.f278148e = true;
                    this.f278408d.d(this.f278409e, this.f278410f, this.f278411g, this.f278412h, false);
                    TextView textView = this.f278410f;
                    textView.setOnClickListener(new w1(this.f278409e, this.f278408d, d2Var, this.f278412h, textView, this.f278411g));
                }
                adapter.notifyItemChanged(iIntValue);
            }
        } else {
            m2.j(str, "enableChoiceClick false, ignore click", null);
        }
        return oh5.f0.f319900a;
    }
}
