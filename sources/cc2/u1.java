package cc2;

import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.rc;
import org.json.JSONException;
import wq4.nv1;
import wq4.rv1;
import wq4.sv1;

/* loaded from: classes.dex */
public final class u1 implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMActivity f22668a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ sv1 f22669b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ nv1 f22670c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f22671d;

    public u1(MMActivity mMActivity, sv1 sv1Var, nv1 nv1Var, boolean z16) {
        this.f22668a = mMActivity;
        this.f22669b = sv1Var;
        this.f22670c = nv1Var;
        this.f22671d = z16;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) throws JSONException, Resources.NotFoundException {
        if (i16 == -1) {
            rv1 rv1Var = null;
            byte[] byteArrayExtra = intent != null ? intent.getByteArrayExtra("KEY_FINDER_LIVE_NOTICE_INFO") : null;
            sv1 sv1Var = this.f22669b;
            if (byteArrayExtra != null) {
                rv1 rv1Var2 = new rv1();
                try {
                    rv1Var2.parseFrom(byteArrayExtra);
                    rv1Var = rv1Var2;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
                if (rv1Var != null && sv1Var != null) {
                    sv1Var.getList(0).add(rv1Var);
                    sv1Var.set(2, Integer.valueOf(sv1Var.getInteger(2) + 1));
                }
            }
            g2.f22260l.d(this.f22668a, sv1Var, this.f22670c, this.f22671d);
        }
    }
}
