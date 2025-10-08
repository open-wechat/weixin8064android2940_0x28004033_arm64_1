package b54;

import android.content.Context;
import com.tencent.mm.R;
import java.util.List;
import s44.v0;
import tw4.e1;

/* loaded from: classes9.dex */
public final class u implements v0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f12717a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12718b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f12719c;

    public u(x xVar, String str, Context context) {
        this.f12717a = xVar;
        this.f12718b = str;
        this.f12719c = context;
    }

    @Override // s44.v0
    public final void a(boolean z16, List list) {
        Context context = this.f12719c;
        if (z16) {
            this.f12717a.fa(this.f12718b, context);
        } else {
            e1.r(context, context.getString(R.string.msg_net_error), "");
        }
    }
}
