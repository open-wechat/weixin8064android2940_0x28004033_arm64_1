package fp1;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import java.lang.ref.WeakReference;
import tw4.e1;

/* loaded from: classes10.dex */
public abstract class c extends n1 implements l0 {

    /* renamed from: f, reason: collision with root package name */
    public String f232561f;

    /* renamed from: g, reason: collision with root package name */
    public WeakReference f232562g;

    /* renamed from: d, reason: collision with root package name */
    public int f232559d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f232560e = 0;

    /* renamed from: h, reason: collision with root package name */
    public boolean f232563h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f232564i = false;

    public boolean K() {
        return !(this instanceof d);
    }

    public abstract void L(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr);

    public c M(b bVar) {
        if (this.f232564i) {
            bVar.a(this.f232559d, this.f232560e, this.f232561f, this);
        }
        return this;
    }

    public c N(b bVar) {
        if (!this.f232563h && !this.f232564i) {
            bVar.a(this.f232559d, this.f232560e, this.f232561f, this);
        }
        return this;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        WeakReference weakReference;
        Activity activity;
        if (i17 != 0 || i18 != 0) {
            this.f232563h = true;
            if (K() && (weakReference = this.f232562g) != null && (activity = (Activity) weakReference.get()) != null) {
                e1.F(activity, activity.getString(R.string.l0g), null, false, new a(this));
            }
        }
        this.f232559d = i18;
        this.f232560e = i17;
        this.f232561f = str;
        L(i16, i17, i18, str, v0Var, bArr);
    }
}
