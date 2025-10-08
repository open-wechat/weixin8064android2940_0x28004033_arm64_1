package hw3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.s2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.y0;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class g implements y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f265476d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f265477e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f265478f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f265479g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p f265480h;

    public g(p pVar, String str, String str2, SnsInfo snsInfo, int i16) {
        this.f265480h = pVar;
        this.f265476d = str;
        this.f265477e = str2;
        this.f265478f = snsInfo;
        this.f265479g = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$1");
        m2.j("HalfSubscribeController", "onDismiss", null);
        p pVar = this.f265480h;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
        boolean z16 = pVar.f265500a;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
        if (!z16) {
            bw3.c.b(this.f265478f, this.f265479g, new s2(this.f265476d, this.f265477e, 0, -1));
        }
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$1");
    }
}
