package y62;

import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import com.tencent.mm.plugin.finder.reward.view.MagicRewardView;
import wq4.b70;
import wq4.d70;

/* loaded from: classes3.dex */
public final class sh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ th f431709d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditText f431710e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sh(th thVar, EditText editText) {
        super(0);
        this.f431709d = thVar;
        this.f431710e = editText;
    }

    @Override // di5.a
    public Object invoke() {
        String string;
        b70 b70VarJ0;
        d70 d70Var;
        String string2;
        MagicRewardView magicRewardView;
        Editable text;
        Editable text2;
        th thVar = this.f431709d;
        View view = thVar.D;
        EditText editText = this.f431710e;
        if (view != null) {
            String string3 = (editText == null || (text2 = editText.getText()) == null) ? null : text2.toString();
            view.setEnabled(!kotlin.jvm.internal.o.b(string3, thVar.f431790J != null ? r6.I0() : null));
        }
        th.X3(editText, thVar);
        if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        z52.h hVar = thVar.f431790J;
        if (hVar != null && (b70VarJ0 = hVar.J0()) != null && (d70Var = (d70) b70VarJ0.getCustom(1)) != null) {
            com.tencent.mm.sdk.platformtools.m2.j(thVar.f431791m, "updateCustomTextEdit:".concat(string), null);
            if (d70Var.getBoolean(0) && (string2 = d70Var.getString(7)) != null && (magicRewardView = thVar.f431797s) != null) {
                magicRewardView.j(string2, string);
            }
        }
        return oh5.f0.f319900a;
    }
}
