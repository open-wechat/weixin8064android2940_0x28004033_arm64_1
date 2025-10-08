package xj3;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.b1;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ii3.f0;
import ii3.h0;
import kotlin.jvm.internal.o;
import wq4.hr0;
import wq4.ks;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: a */
    public final com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d f424272a;

    /* renamed from: b */
    public final hr0 f424273b;

    /* renamed from: c */
    public final c65.b f424274c;

    /* renamed from: d */
    public final long f424275d;

    /* renamed from: e */
    public tj3.a f424276e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f424277f;

    public b(com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d searchComponent, hr0 finderCgiType, c65.b lifeCycleKeeper, long j16) {
        o.g(searchComponent, "searchComponent");
        o.g(finderCgiType, "finderCgiType");
        o.g(lifeCycleKeeper, "lifeCycleKeeper");
        this.f424272a = searchComponent;
        this.f424273b = finderCgiType;
        this.f424274c = lifeCycleKeeper;
        this.f424275d = j16;
    }

    public final void a(String str, boolean z16, b1 searchType, ks ksVar) {
        o.g(searchType, "searchType");
        m2.j("FinderGetSearchBgmListHelper", "doSearch " + str, null);
        if (x8.K0(str)) {
            return;
        }
        com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d dVar = this.f424272a;
        if (!z16) {
            this.f424277f = null;
            dVar.x();
            Bundle bundle = new Bundle();
            bundle.putString("key_string_1", str);
            dVar.f(y.f147013g, bundle);
        }
        String str2 = str == null ? "" : str;
        Activity activity = dVar.getActivity();
        tj3.a aVar = this.f424276e;
        if (aVar != null) {
            aVar.e();
        }
        tj3.a aVar2 = new tj3.a(this.f424273b.f400982d, 30, this.f424277f, this.f424275d, null, null, null, f0.a(h0.f270354g, activity, null, 2, null).toString(), str2, 112, null);
        this.f424276e = aVar2;
        ma5.g gVarJ = aVar2.j();
        if (gVarJ != null) {
            gVarJ.m(this.f424274c);
            gVarJ.s(new a(str2, str, this, z16, searchType, ksVar));
        }
    }
}
