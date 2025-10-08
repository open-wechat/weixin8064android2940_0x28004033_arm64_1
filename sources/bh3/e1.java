package bh3;

import android.content.DialogInterface;
import android.widget.EditText;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class e1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditText f15974d;

    /* renamed from: e */
    public final /* synthetic */ String f15975e;

    /* renamed from: f */
    public final /* synthetic */ String f15976f;

    /* renamed from: g */
    public final /* synthetic */ String f15977g;

    /* renamed from: h */
    public final /* synthetic */ g1 f15978h;

    public e1(g1 g1Var, EditText editText, String str, String str2, String str3) {
        this.f15978h = g1Var;
        this.f15974d = editText;
        this.f15975e = str;
        this.f15976f = str2;
        this.f15977g = str3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        EditText editText = this.f15974d;
        if (editText.getText() == null || x8.J0(editText.getText())) {
            return;
        }
        g1.a(this.f15978h, this.f15975e, this.f15976f, this.f15977g, editText.getText().toString());
    }
}
