package ce4;

import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public int[] f23270a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f23271b;

    /* renamed from: c, reason: collision with root package name */
    public int f23272c;

    /* renamed from: d, reason: collision with root package name */
    public final e4 f23273d = new e4(new b(this), true);

    public void a() {
        e4 e4Var = this.f23273d;
        if (e4Var != null) {
            e4Var.d();
        }
        m2.m("MicroMsg.DynamicTextWrap", "stop textview: " + this.f23271b, new Object[0]);
        this.f23271b = null;
    }
}
