package p55;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class w extends o9.i {

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f324494n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f324495o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f324496p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f324497q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f324498r;

    /* renamed from: s, reason: collision with root package name */
    public final View f324499s;

    /* renamed from: t, reason: collision with root package name */
    public int f324500t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context context) {
        super(context, 0);
        kotlin.jvm.internal.o.g(context, "context");
        oh5.g gVarA = oh5.h.a(new u(this));
        this.f324494n = gVarA;
        oh5.g gVarA2 = oh5.h.a(new s(this));
        this.f324495o = gVarA2;
        oh5.g gVarA3 = oh5.h.a(new t(this));
        this.f324496p = gVarA3;
        oh5.g gVarA4 = oh5.h.a(new v(this));
        this.f324497q = gVarA4;
        oh5.g gVarA5 = oh5.h.a(new r(this));
        this.f324498r = gVarA5;
        oh5.g gVarA6 = oh5.h.a(new q(this));
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bog, (ViewGroup) null, false);
        this.f324499s = viewInflate;
        setContentView(viewInflate);
        Object value = ((oh5.n) gVarA).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((EditText) value).setText(String.valueOf(x.f324504d));
        Object value2 = ((oh5.n) gVarA2).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((EditText) value2).setText(String.valueOf(x.f324505e));
        Object value3 = ((oh5.n) gVarA4).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        ((EditText) value3).setText(String.valueOf(x.f324503c));
        Object value4 = ((oh5.n) gVarA3).getValue();
        kotlin.jvm.internal.o.f(value4, "getValue(...)");
        ((EditText) value4).setText(String.valueOf(x.f324502b));
        Object value5 = ((oh5.n) gVarA5).getValue();
        kotlin.jvm.internal.o.f(value5, "getValue(...)");
        ((EditText) value5).setText(String.valueOf(x.f324501a));
        Object value6 = ((oh5.n) gVarA6).getValue();
        kotlin.jvm.internal.o.f(value6, "getValue(...)");
        ((Button) value6).setOnClickListener(new n(this));
        ArrayList arrayList = new ArrayList();
        arrayList.add("default");
        arrayList.add("scale");
        View viewFindViewById = findViewById(R.id.kk9);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewFindViewById;
        int i16 = x.f324506f;
        this.f324500t = i16;
        textView.setText((CharSequence) arrayList.get(i16));
        View viewFindViewById2 = findViewById(R.id.f42542kk4);
        kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.Button");
        ((Button) viewFindViewById2).setOnClickListener(new p(this, arrayList, textView));
    }
}
