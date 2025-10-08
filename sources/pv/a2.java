package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;
import kotlin.Result;

/* loaded from: classes.dex */
public final class a2 implements oq1.d {

    /* renamed from: a */
    public final /* synthetic */ FlutterBizPlugin f330828a;

    /* renamed from: b */
    public final /* synthetic */ di5.l f330829b;

    public a2(FlutterBizPlugin flutterBizPlugin, di5.l lVar) {
        this.f330828a = flutterBizPlugin;
        this.f330829b = lVar;
    }

    @Override // oq1.d
    public final void a(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f330828a.f62144d, "bobkw getSessionJumpPaths paths=" + obj, null);
        di5.l lVar = this.f330829b;
        if (lVar != null) {
            Result.Companion companion = Result.INSTANCE;
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                str = "";
            }
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(str)));
        }
    }
}
