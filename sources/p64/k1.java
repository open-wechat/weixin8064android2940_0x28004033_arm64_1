package p64;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.transition.Transition;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ Transition f325370d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f325371e;

    /* renamed from: f */
    public final /* synthetic */ TextView f325372f;

    /* renamed from: g */
    public final /* synthetic */ CharSequence f325373g;

    /* renamed from: h */
    public final /* synthetic */ x1 f325374h;

    /* renamed from: i */
    public final /* synthetic */ ViewGroup f325375i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(Transition transition, di5.l lVar, TextView textView, CharSequence charSequence, x1 x1Var, ViewGroup viewGroup) {
        super(1);
        this.f325370d = transition;
        this.f325371e = lVar;
        this.f325372f = textView;
        this.f325373g = charSequence;
        this.f325374h = x1Var;
        this.f325375i = viewGroup;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CharSequence result = (CharSequence) obj;
        kotlin.jvm.internal.o.g(result, "result");
        Transition transition = this.f325370d;
        if (transition == null) {
            di5.l lVar = this.f325371e;
            if (lVar != null) {
                lVar.invoke(result);
            }
        } else {
            TextView textView = this.f325372f;
            CharSequence text = textView.getText();
            int height = textView.getLayout().getHeight() + textView.getPaddingTop() + textView.getPaddingBottom();
            textView.setText(z05.d.a(a3.f181960a, this.f325373g));
            textView.getLayoutParams().height = height;
            textView.setLayoutParams(textView.getLayoutParams());
            j1 j1Var = new j1(this.f325374h, this.f325372f, text, this.f325371e, result);
            transition.a(j1Var);
            ((LinkedList) this.f325374h.f325481b).add(j1Var);
            n5.g1.a(this.f325375i, transition);
        }
        return oh5.f0.f319900a;
    }
}
