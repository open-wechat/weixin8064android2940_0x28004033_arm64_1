package op1;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class s extends a {

    /* renamed from: e */
    public final WXRTEditText f321326e;

    public s(View view, vp1.z zVar) {
        super(view, zVar);
        WXRTEditText wXRTEditText = (WXRTEditText) view.findViewById(R.id.m8b);
        this.f321326e = wXRTEditText;
        wXRTEditText.F = this;
        wXRTEditText.setEditTextType(0);
        this.f321291d.f(wXRTEditText);
        wXRTEditText.getViewTreeObserver().addOnGlobalLayoutListener(new p(this));
    }

    @Override // op1.a
    public int h() {
        return 1;
    }

    @Override // op1.a
    public void i(qp1.a aVar, int i16, int i17) {
        Integer numValueOf = Integer.valueOf(getLayoutPosition());
        vp1.z zVar = this.f321291d;
        m2.j("MicroMsg.Note.EditorTextItemHolder", "TextItemHolder position is %d, editable:%b", numValueOf, Boolean.valueOf(zVar.f385364d));
        WXRTEditText wXRTEditText = this.f321326e;
        wXRTEditText.setPosInDataList(i16);
        qp1.l lVar = (qp1.l) aVar;
        lVar.f338702f = wXRTEditText;
        lVar.f338700d = null;
        lVar.f338701e = null;
        qp1.a aVarL = vp1.d.q().l(i16 - 1);
        if (aVarL != null && aVarL.b() == 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) wXRTEditText.getLayoutParams();
            layoutParams.topMargin = 0;
            wXRTEditText.setLayoutParams(layoutParams);
        }
        qp1.a aVarL2 = vp1.d.q().l(i16 + 1);
        if (aVarL2 != null && aVarL2.b() == 1) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) wXRTEditText.getLayoutParams();
            layoutParams2.bottomMargin = 0;
            wXRTEditText.setLayoutParams(layoutParams2);
        }
        if (zVar.f385364d) {
            x3.h(new r(this, lVar));
        } else {
            wXRTEditText.setRichTextEditing(lVar.f338724s);
            zVar.f385362b.a3(wXRTEditText);
        }
    }
}
