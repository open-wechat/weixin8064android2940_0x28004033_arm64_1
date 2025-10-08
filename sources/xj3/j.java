package xj3;

import android.content.Context;
import android.content.res.Resources;
import bk3.y;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes12.dex */
public final class j extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f424290d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f424291e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ bk3.g f424292f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ vj3.a f424293g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(boolean z16, k kVar, bk3.g gVar, vj3.a aVar) {
        super(0);
        this.f424290d = z16;
        this.f424291e = kVar;
        this.f424292f = gVar;
        this.f424293g = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        Resources resources;
        String string;
        Resources resources2;
        String string2;
        boolean z16 = this.f424290d;
        bk3.g gVar = this.f424292f;
        k kVar = this.f424291e;
        if (z16) {
            kVar.getClass();
            AudioCacheInfo audioCacheInfo = gVar.f16837d;
            vj3.a aVar = this.f424293g;
            audioCacheInfo.f146505q = (int) aVar.f383482c;
            audioCacheInfo.f146500i = aVar.f383481b;
            audioCacheInfo.f146501m = true;
            kVar.g(gVar, y.f16863e);
            nj3.d dVar = kVar.f424300f;
            if (dVar != null) {
                dVar.close();
            }
            Context context = kVar.f424295a;
            if (context != null && (resources2 = context.getResources()) != null && (string2 = resources2.getString(R.string.o18)) != null) {
                int i16 = c4.f198366n;
                b4 b4Var = new b4(context);
                b4Var.f198353c = string2;
                b4Var.b(R.raw.check_mark_regular);
                b4Var.c();
            }
        } else {
            kVar.g(gVar, y.f16862d);
            Context context2 = kVar.f424295a;
            if (context2 != null && (resources = context2.getResources()) != null && (string = resources.getString(R.string.lfd)) != null) {
                int i17 = c4.f198366n;
                b4 b4Var2 = new b4(context2);
                b4Var2.f198353c = string;
                b4Var2.c();
            }
        }
        return f0.f319900a;
    }
}
