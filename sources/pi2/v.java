package pi2;

import android.content.Context;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.TextView;
import c75.s0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import java.util.LinkedList;
import ph5.n0;
import wq4.q05;

/* loaded from: classes7.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s0 f327513d;

    /* renamed from: e */
    public final /* synthetic */ y f327514e;

    /* renamed from: f */
    public final /* synthetic */ mi2.a f327515f;

    /* renamed from: g */
    public final /* synthetic */ TextView f327516g;

    /* renamed from: h */
    public final /* synthetic */ TextView f327517h;

    public v(s0 s0Var, y yVar, mi2.a aVar, TextView textView, TextView textView2) {
        this.f327513d = s0Var;
        this.f327514e = yVar;
        this.f327515f = aVar;
        this.f327516g = textView;
        this.f327517h = textView2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oh5.l lVar;
        s0 s0Var = this.f327513d;
        float width = s0Var.itemView.getWidth();
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        LinkedList list = this.f327515f.f305446d.getList(23);
        kotlin.jvm.internal.o.f(list, "getPrice_wording_part_list(...)");
        TextView textView = this.f327516g;
        TextPaint paint = textView.getPaint();
        kotlin.jvm.internal.o.f(paint, "getPaint(...)");
        y yVar = this.f327514e;
        yVar.getClass();
        if (list.isEmpty()) {
            lVar = new oh5.l("", "");
        } else {
            CharSequence charSequenceO = yVar.o((q05) n0.V(list));
            String strO = list.size() >= 2 ? yVar.o((q05) list.get(1)) : "";
            m2.j("Finder.OrderConvert", "price desc first line = " + ((Object) charSequenceO), null);
            m2.j("Finder.OrderConvert", "price desc second line = " + ((Object) strO), null);
            CharSequence charSequenceConcat = TextUtils.concat(charSequenceO, strO);
            float desiredWidth = Layout.getDesiredWidth(charSequenceConcat, paint) + ((float) lk.a(context, 32));
            m2.j("Finder.OrderConvert", "price desc combined width = " + desiredWidth + ", available width = " + width, null);
            lVar = desiredWidth >= width ? new oh5.l(charSequenceO, strO) : new oh5.l(charSequenceConcat, "");
        }
        textView.setText((CharSequence) lVar.f319907d);
        Object obj = lVar.f319908e;
        boolean z16 = ((CharSequence) obj).length() > 0;
        TextView textView2 = this.f327517h;
        if (!z16) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText((CharSequence) obj);
        }
    }
}
