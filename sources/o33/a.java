package o33;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.plugin.magicbrush.texture.IPCMBExternalCallbackData;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class a implements a43.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f316327a;

    public a(r rVar) {
        this.f316327a = rVar;
    }

    public void a(int i16, String errorMsg) {
        o.g(errorMsg, "errorMsg");
        r rVar = this.f316327a;
        if (rVar != null) {
            rVar.a(new IPCMBExternalCallbackData(i16, errorMsg));
        }
    }
}
