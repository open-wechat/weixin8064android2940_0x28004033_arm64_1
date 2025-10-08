package y22;

import android.content.res.Resources;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import b22.q;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.card.FinderProfileCardView;
import com.tencent.mm.ui.oj;

/* loaded from: classes2.dex */
public final class f extends q {

    /* renamed from: g, reason: collision with root package name */
    public TextView f428790g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f428791h;

    /* renamed from: i, reason: collision with root package name */
    public FinderProfileCardView f428792i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f428793m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f428793m = oh5.h.a(new d(this));
    }

    @Override // b22.q
    public void E3() throws Resources.NotFoundException {
        super.E3();
        FrameLayout frameLayout = this.f11290e;
        this.f428790g = frameLayout != null ? (TextView) frameLayout.findViewById(R.id.ohd) : null;
        FrameLayout frameLayout2 = this.f11290e;
        this.f428791h = frameLayout2 != null ? (TextView) frameLayout2.findViewById(R.id.ogu) : null;
        FrameLayout frameLayout3 = this.f11290e;
        this.f428792i = frameLayout3 != null ? (FinderProfileCardView) frameLayout3.findViewById(R.id.oh7) : null;
        String stringExtra = getIntent().getStringExtra("key_topic_title");
        if (stringExtra == null) {
            stringExtra = "";
        }
        J3(stringExtra);
        TextView textView = this.f428790g;
        if (textView != null) {
            oj.o0(textView.getPaint(), 0.8f);
        }
        TextView textView2 = this.f428791h;
        if (textView2 == null) {
            return;
        }
        textView2.setText(getContext().getResources().getString(R.string.f8n, "0"));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    @Override // b22.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void I3() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y22.f.I3():void");
    }

    public final void J3(String str) throws Resources.NotFoundException {
        String string;
        TextView textView = this.f428790g;
        if (textView == null) {
            return;
        }
        if (((Boolean) ((oh5.n) this.f428793m).getValue()).booleanValue()) {
            string = getResources().getString(R.string.m16, str);
        } else {
            string = "#" + str;
        }
        textView.setText(string);
    }
}
