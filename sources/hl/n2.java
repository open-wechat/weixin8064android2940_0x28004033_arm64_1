package hl;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMClearEditText;

/* loaded from: classes6.dex */
public class n2 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262818a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f262819b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f262820c;

    /* renamed from: d, reason: collision with root package name */
    public MMClearEditText f262821d;

    /* renamed from: e, reason: collision with root package name */
    public Button f262822e;

    public n2(View view) {
        this.f262818a = view;
    }

    public MMClearEditText a() {
        if (this.f262821d == null) {
            this.f262821d = (MMClearEditText) this.f262818a.findViewById(R.id.st8);
        }
        return this.f262821d;
    }

    public TextView b() {
        if (this.f262820c == null) {
            this.f262820c = (TextView) this.f262818a.findViewById(R.id.dhj);
        }
        return this.f262820c;
    }

    public Button c() {
        if (this.f262822e == null) {
            this.f262822e = (Button) this.f262818a.findViewById(R.id.kao);
        }
        return this.f262822e;
    }
}
