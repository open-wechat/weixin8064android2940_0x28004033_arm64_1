package xu1;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.m5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import wk5.n0;

/* loaded from: classes10.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final Context f427640a;

    /* renamed from: b, reason: collision with root package name */
    public final m5 f427641b;

    /* renamed from: c, reason: collision with root package name */
    public final String f427642c;

    /* renamed from: d, reason: collision with root package name */
    public final r3 f427643d;

    public e(Context context, String str, m5 onResult) throws Resources.NotFoundException {
        String lensId;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(onResult, "onResult");
        this.f427640a = context;
        this.f427641b = onResult;
        this.f427642c = "MicroMsg.CheckLensInfo";
        String string = context.getResources().getString(R.string.gga);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        boolean z16 = true;
        this.f427643d = r3.g(context, string, true, 0, new d(this));
        int I = str != null ? n0.I(str, "lensid=", 0, false, 6, null) : 0;
        if (str != null) {
            lensId = str.substring(I + 7);
            kotlin.jvm.internal.o.f(lensId, "substring(...)");
        } else {
            lensId = null;
        }
        if (lensId != null && lensId.length() != 0) {
            z16 = false;
        }
        if (z16) {
            onResult.a(false);
            return;
        }
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        c cVar = new c(this, lensId);
        kotlin.jvm.internal.o.g(lensId, "lensId");
        if (a3.q()) {
            new su4.f(mMActivity, lensId, cVar);
        } else {
            new su4.i(mMActivity, lensId, cVar);
        }
    }
}
