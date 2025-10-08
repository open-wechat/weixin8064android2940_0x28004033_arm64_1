package l10;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.tencent.mm.R;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final a f295080d = new a();

    public a() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String string;
        TextView textView;
        CharSequence text;
        View it = (View) obj;
        o.g(it, "it");
        Context context = it.getContext();
        Object[] objArr = new Object[1];
        ViewParent parent = it.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null || (textView = (TextView) viewGroup.findViewById(R.id.kbq)) == null || (text = textView.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        objArr[0] = string;
        String string2 = context.getString(R.string.j1u, objArr);
        o.f(string2, "getString(...)");
        return string2;
    }
}
