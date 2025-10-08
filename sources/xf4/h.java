package xf4;

import android.content.Context;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes9.dex */
public class h implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f423058a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f423059b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TextView f423060c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f423061d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f423062e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f423063f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f423064g;

    public h(Context context, k kVar, TextView textView, EditText editText, String str, String str2, TextView textView2) {
        this.f423058a = context;
        this.f423059b = kVar;
        this.f423060c = textView;
        this.f423061d = editText;
        this.f423062e = str;
        this.f423063f = str2;
        this.f423064g = textView2;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        Context context = this.f423058a;
        if (context instanceof MMActivity) {
            k kVar = this.f423059b;
            if (kVar != null) {
                ((com.tencent.mm.plugin.remittance.ui.v0) kVar).a(x8.K0(this.f423060c.getText().toString().trim()), this.f423061d.getText().toString().trim(), this.f423062e, this.f423063f, this.f423064g.getText().toString().trim());
            }
            if (context instanceof MMActivity) {
                x3.h(new g(this));
            }
        }
    }
}
