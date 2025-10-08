package cl3;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class p4 extends androidx.appcompat.app.i0 {

    /* renamed from: f, reason: collision with root package name */
    public final Context f24922f;

    /* renamed from: g, reason: collision with root package name */
    public final String f24923g;

    /* renamed from: h, reason: collision with root package name */
    public final String f24924h;

    /* renamed from: i, reason: collision with root package name */
    public final n f24925i;

    /* renamed from: m, reason: collision with root package name */
    public EditText f24926m;

    /* renamed from: n, reason: collision with root package name */
    public Button f24927n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(Context dialogContext, String str, String str2, n nVar) {
        super(dialogContext, R.style.f50026os);
        kotlin.jvm.internal.o.g(dialogContext, "dialogContext");
        this.f24922f = dialogContext;
        this.f24923g = str;
        this.f24924h = str2;
        this.f24925i = nVar;
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.addFlags(67108864);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setDimAmount(0.5f);
        }
        View viewInflate = LayoutInflater.from(this.f24922f).inflate(R.layout.f45423cg5, (ViewGroup) null, false);
        setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        ((TextView) viewInflate.findViewById(R.id.odf)).setText(this.f24923g);
        this.f24926m = (EditText) viewInflate.findViewById(R.id.owl);
        this.f24927n = (Button) viewInflate.findViewById(R.id.khs);
        EditText editText = this.f24926m;
        if (editText != null) {
            editText.requestFocus();
        }
        String str = this.f24924h;
        if (str != null) {
            EditText editText2 = this.f24926m;
            if (editText2 != null) {
                editText2.setText(str);
            }
            EditText editText3 = this.f24926m;
            if (editText3 != null) {
                editText3.setSelection(str.length());
            }
        }
        viewInflate.findViewById(R.id.cz9).setOnTouchListener(new l4(this));
        setCancelable(true);
        rd5.u0 u0Var = rd5.t0.f344539d;
        m4 m4Var = new m4(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(m4Var, 128L, false);
        Button button = this.f24927n;
        if (button != null) {
            button.setOnClickListener(new n4(this));
        }
        setOnDismissListener(new o4(this));
    }
}
