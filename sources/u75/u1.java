package u75;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class u1 implements com.tencent.mm.plugin.voipmp.platform.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f371204a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f371205b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f371206c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f371207d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f371208e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f371209f;

    public u1(Context context, List list, boolean z16, String str, boolean z17, boolean z18) {
        this.f371204a = context;
        this.f371205b = list;
        this.f371206c = z16;
        this.f371207d = str;
        this.f371208e = z17;
        this.f371209f = z18;
    }

    @Override // com.tencent.mm.plugin.voipmp.platform.d
    public final void complete(boolean z16) throws Resources.NotFoundException {
        if (z16) {
            t2.f371180d.b(this.f371204a, this.f371205b, this.f371206c, this.f371207d, this.f371208e, this.f371209f);
            return;
        }
        Context context = this.f371204a;
        String string = context.getResources().getString(R.string.hh8);
        Context context2 = this.f371204a;
        tw4.e1.B(context, string, context2.getResources().getString(R.string.f46760aq2), context2.getResources().getString(R.string.kct), context2.getResources().getString(R.string.f46425vi), false, new s1(context2), t1.f371179d);
    }
}
