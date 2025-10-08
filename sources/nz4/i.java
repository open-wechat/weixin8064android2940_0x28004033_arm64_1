package nz4;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.progress.RoundProgressBtn;

/* loaded from: classes7.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k f315679d;

    /* renamed from: e */
    public final /* synthetic */ i73.m f315680e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, i73.m mVar) {
        super(0);
        this.f315679d = kVar;
        this.f315680e = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        k kVar = this.f315679d;
        RoundProgressBtn roundProgressBtn = (RoundProgressBtn) kVar.findViewById(R.id.u3j);
        TextView textView = (TextView) kVar.findViewById(R.id.u3i);
        i73.m mVar = this.f315680e;
        if (roundProgressBtn != null) {
            roundProgressBtn.setProgress(fi5.d.b(mVar.f268058g));
        }
        if (textView != null) {
            textView.setText(kVar.getString(R.string.mes) + '(' + yh.b0.e(mVar.f268058g, 1) + "%)");
        }
        if (mVar.f268052a == i73.o.f268067m) {
            if (roundProgressBtn != null) {
                roundProgressBtn.setVisibility(8);
            }
            i73.l lVar = mVar.f268056e;
            if (lVar != null) {
                i16 = lVar.f268045a;
            } else {
                i73.q qVar = mVar.f268055d;
                if (qVar != null) {
                    i16 = qVar.f268071a;
                } else {
                    i73.n nVar = mVar.f268054c;
                    i16 = nVar != null ? nVar.f268059a : 0;
                }
            }
            if (i16 == 0) {
                if (textView != null) {
                    textView.setText(R.string.f_p);
                }
            } else if (textView != null) {
                textView.setText(R.string.h0a);
            }
        }
        return oh5.f0.f319900a;
    }
}
