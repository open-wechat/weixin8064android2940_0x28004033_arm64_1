package y32;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class x implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f429356a;

    /* renamed from: b, reason: collision with root package name */
    public final CheckBox f429357b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f429358c;

    public x(RelativeLayout relativeLayout, CheckBox checkBox, TextView textView, TextView textView2) {
        this.f429356a = relativeLayout;
        this.f429357b = checkBox;
        this.f429358c = textView;
    }

    public static x a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z16) {
        View viewInflate = layoutInflater.inflate(R.layout.b5l, viewGroup, false);
        if (z16) {
            viewGroup.addView(viewInflate);
        }
        int i16 = R.id.f41416fw1;
        CheckBox checkBox = (CheckBox) q5.b.a(viewInflate, R.id.f41416fw1);
        if (checkBox != null) {
            i16 = R.id.fw9;
            TextView textView = (TextView) q5.b.a(viewInflate, R.id.fw9);
            if (textView != null) {
                i16 = R.id.obc;
                TextView textView2 = (TextView) q5.b.a(viewInflate, R.id.obc);
                if (textView2 != null) {
                    return new x((RelativeLayout) viewInflate, checkBox, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f429356a;
    }
}
