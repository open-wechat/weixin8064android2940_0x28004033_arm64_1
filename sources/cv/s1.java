package cv;

import androidx.appcompat.app.AppCompatActivity;
import b45.u5;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class s1 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f206320a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f206321b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f206322c;

    public s1(String str, AppCompatActivity appCompatActivity, String str2) {
        this.f206320a = str;
        this.f206321b = appCompatActivity;
        this.f206322c = str2;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        if (z16) {
            lq4.b.f299301a.a(this.f206320a, str, 0);
            ((u5) p53.s1.a()).ya(this.f206321b, this.f206320a, this.f206322c, 1, "", "", null);
            AppCompatActivity appCompatActivity = this.f206321b;
            com.tencent.mm.ui.widget.snackbar.j.b(appCompatActivity.getString(R.string.fw6), null, appCompatActivity, null, null);
        }
    }
}
