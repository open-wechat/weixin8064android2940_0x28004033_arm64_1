package rs1;

import android.content.Context;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.pluginsdk.model.app.t4;
import com.tencent.mm.pluginsdk.model.app.w;

/* loaded from: classes4.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f348930d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.m f348931e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WXMediaMessage f348932f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t4 f348933g;

    public d(Context context, com.tencent.mm.pluginsdk.model.app.m mVar, WXMediaMessage wXMediaMessage, t4 t4Var) {
        this.f348930d = context;
        this.f348931e = mVar;
        this.f348932f = wXMediaMessage;
        this.f348933g = t4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f348930d;
        com.tencent.mm.pluginsdk.model.app.m mVar = this.f348931e;
        w.v(context, mVar.field_packageName, this.f348932f, mVar.field_appId, mVar.field_openId, 0, this.f348933g, null);
    }
}
