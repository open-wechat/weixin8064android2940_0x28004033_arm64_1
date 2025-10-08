package pd;

import android.text.Editable;
import com.tencent.luggage.game.widget.input.WAGamePanelInputEditText;
import com.tencent.mm.plugin.appbrand.widget.input.i4;

/* loaded from: classes12.dex */
public class e extends Editable.Factory {

    /* renamed from: a */
    public final /* synthetic */ WAGamePanelInputEditText f326614a;

    public e(WAGamePanelInputEditText wAGamePanelInputEditText) {
        this.f326614a = wAGamePanelInputEditText;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        WAGamePanelInputEditText wAGamePanelInputEditText = this.f326614a;
        i4 i4Var = wAGamePanelInputEditText.f28792d;
        Editable editable = (Editable) WAGamePanelInputEditText.a(wAGamePanelInputEditText, super.newEditable(charSequence));
        i4Var.a(editable);
        return editable;
    }
}
