package b62;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import md2.n4;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a */
    public final Context f12775a;

    /* renamed from: b */
    public final View f12776b;

    /* renamed from: c */
    public final TextView f12777c;

    /* renamed from: d */
    public final TextView f12778d;

    /* renamed from: e */
    public final w52.g f12779e;

    /* renamed from: f */
    public String f12780f;

    public h(Context context, di5.a block) {
        o.g(context, "context");
        o.g(block, "block");
        this.f12775a = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ag5, (ViewGroup) null);
        o.f(viewInflate, "inflate(...)");
        this.f12776b = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.j93);
        o.f(viewFindViewById, "findViewById(...)");
        this.f12777c = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.cgv);
        Button button = (Button) viewFindViewById2;
        button.setOnClickListener(new g(button, block, this));
        o.f(viewFindViewById2, "apply(...)");
        this.f12778d = (TextView) viewFindViewById2;
        w52.g gVar = new w52.g(context, true, n4.f304134d, false);
        gVar.f389045f.addView(viewInflate);
        this.f12779e = gVar;
        this.f12780f = "";
    }
}
