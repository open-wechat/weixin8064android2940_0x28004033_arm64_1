package at0;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.plugin.common.PluginRegistry;
import kotlin.Result;

/* loaded from: classes12.dex */
public final class o implements PluginRegistry.ActivityResultListener {

    /* renamed from: d */
    public final /* synthetic */ di5.l f9081d;

    /* renamed from: e */
    public final /* synthetic */ r f9082e;

    public o(di5.l lVar, r rVar) {
        this.f9081d = lVar;
        this.f9082e = rVar;
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public final boolean onActivityResult(int i16, int i17, Intent intent) {
        di5.l lVar = this.f9081d;
        if (i16 == 1 && i17 == -1) {
            m2.j("MicroMsg.MJTemplateApiFlutterPlugin", "square finished", null);
            Result.Companion companion = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.TRUE)));
        } else {
            m2.j("MicroMsg.MJTemplateApiFlutterPlugin", "square not finished ", null);
            Result.Companion companion2 = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.FALSE)));
        }
        this.f9082e.f9089g = null;
        return true;
    }
}
