package e22;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f218013a;

    /* renamed from: b, reason: collision with root package name */
    public Button f218014b;

    /* renamed from: c, reason: collision with root package name */
    public LinearLayout f218015c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f218016d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f218017e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageView f218018f;

    public b(AppCompatActivity activity) {
        o.g(activity, "activity");
        this.f218013a = activity;
    }

    public void a(int i16, String str) throws Resources.NotFoundException {
        AppCompatActivity appCompatActivity = this.f218013a;
        String string = appCompatActivity.getResources().getString(R.string.ciw);
        o.f(string, "getString(...)");
        int color = appCompatActivity.getResources().getColor(R.color.Blue_100);
        if (i16 == -4063) {
            string = appCompatActivity.getResources().getString(R.string.cit);
            o.f(string, "getString(...)");
            TextView textView = this.f218016d;
            if (textView != null) {
                textView.setText(string);
            }
            TextView textView2 = this.f218017e;
            if (textView2 != null) {
                textView2.setVisibility(4);
            }
        } else if (i16 == -4058) {
            if (str == null) {
                str = appCompatActivity.getResources().getString(R.string.cjq);
                o.f(str, "getString(...)");
            }
            color = appCompatActivity.getResources().getColor(R.color.Red_100);
            string = str;
        }
        TextView textView3 = this.f218017e;
        if (textView3 != null) {
            textView3.setText(string);
        }
        WeImageView weImageView = this.f218018f;
        if (weImageView == null) {
            return;
        }
        weImageView.setIconColor(color);
    }

    public void b() {
        TextView textView;
        Button button;
        View viewInflate;
        ViewStub viewStub = (ViewStub) this.f218013a.findViewById(R.id.e8q);
        Button button2 = null;
        LinearLayout linearLayout = (viewStub == null || (viewInflate = viewStub.inflate()) == null) ? null : (LinearLayout) viewInflate.findViewById(R.id.e8p);
        this.f218015c = linearLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.f218015c;
        if (linearLayout2 == null || (textView = (TextView) linearLayout2.findViewById(R.id.e8t)) == null) {
            textView = null;
        } else {
            oj.o0(textView.getPaint(), 0.8f);
        }
        this.f218016d = textView;
        LinearLayout linearLayout3 = this.f218015c;
        this.f218017e = linearLayout3 != null ? (TextView) linearLayout3.findViewById(R.id.e8r) : null;
        LinearLayout linearLayout4 = this.f218015c;
        this.f218018f = linearLayout4 != null ? (WeImageView) linearLayout4.findViewById(R.id.e8s) : null;
        LinearLayout linearLayout5 = this.f218015c;
        if (linearLayout5 != null && (button = (Button) linearLayout5.findViewById(R.id.e8o)) != null) {
            button.setOnClickListener(new a(this));
            button2 = button;
        }
        this.f218014b = button2;
    }
}
