package qi1;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes7.dex */
public class h implements m90.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f337256a;

    public h(Context context) {
        this.f337256a = context;
    }

    @Override // m90.f
    public void a(boolean z16, String str, int i16) {
        if (z16) {
            this.f337256a.getSharedPreferences(a3.e(), 0).edit().putBoolean("no_more_show_add_short_cut_dialog", true).commit();
        }
    }
}
