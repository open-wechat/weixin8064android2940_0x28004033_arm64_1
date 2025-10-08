package u75;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class v1 implements com.tencent.mm.plugin.voipmp.platform.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f371232a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f371233b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f371234c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f371235d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f371236e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f371237f;

    public v1(Context context, boolean z16, List list, String str, boolean z17, boolean z18) {
        this.f371232a = context;
        this.f371233b = z16;
        this.f371234c = list;
        this.f371235d = str;
        this.f371236e = z17;
        this.f371237f = z18;
    }

    @Override // com.tencent.mm.plugin.voipmp.platform.d
    public final void complete(boolean z16) throws Resources.NotFoundException {
        if (!z16) {
            Context context = this.f371232a;
            String string = context.getResources().getString(R.string.hhn);
            Context context2 = this.f371232a;
            tw4.e1.B(context, string, context2.getResources().getString(R.string.gv_), context2.getResources().getString(R.string.kct), context2.getResources().getString(R.string.f46425vi), false, new q1(context2), r1.f371148d);
            return;
        }
        boolean z17 = this.f371233b;
        if (z17) {
            com.tencent.mm.plugin.voipmp.platform.e.f167270b.a(de4.x.VoIPMPSystemAuthRequestTypeCamera, new u1(this.f371232a, this.f371234c, z17, this.f371235d, this.f371236e, this.f371237f));
        } else {
            t2.f371180d.b(this.f371232a, this.f371234c, z17, this.f371235d, this.f371236e, this.f371237f);
        }
    }
}
