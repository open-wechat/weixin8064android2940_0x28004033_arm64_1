package i22;

import android.content.res.Resources;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class m0 extends b22.n {

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f266330o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f266330o = oh5.h.a(new l0(activity));
    }

    @Override // b22.n, b22.q
    public void B3(int i16, String str) throws Resources.NotFoundException {
        super.B3(i16, str);
        ((h22.a) ((oh5.n) this.f266330o).getValue()).a(i16, str);
    }

    @Override // b22.n, b22.q
    public void C3(int i16, String str) throws Resources.NotFoundException {
        super.C3(i16, str);
        m2.j("FinderMusicTopicTipsUIC", "responseCode:" + i16 + " errMsg:" + str, null);
        if (str == null || str.length() == 0) {
            if (getActivity().isFinishing()) {
                return;
            }
            getActivity().finish();
            return;
        }
        h22.a aVar = (h22.a) ((oh5.n) this.f266330o).getValue();
        TextView textView = aVar.f218016d;
        AppCompatActivity appCompatActivity = aVar.f218013a;
        if (textView != null) {
            if (str == null) {
                str = appCompatActivity.getResources().getString(R.string.eqa);
            }
            textView.setText(str);
        }
        TextView textView2 = aVar.f218017e;
        if (textView2 != null) {
            textView2.setText("");
        }
        Button button = aVar.f218014b;
        if (button != null) {
            button.setTextColor(appCompatActivity.getResources().getColor(R.color.Brand_BG_100));
        }
    }
}
