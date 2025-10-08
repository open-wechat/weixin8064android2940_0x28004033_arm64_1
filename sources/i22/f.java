package i22;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.sn2;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f266307d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f266308e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sn2 f266309f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, Context context, sn2 sn2Var) {
        super(1);
        this.f266307d = str;
        this.f266308e = context;
        this.f266309f = sn2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = this.f266307d;
        if (zBooleanValue) {
            m2.j("FinderMusicTopicHeaderUIC", "OpenLiteApp: " + str + " sucess", null);
        } else {
            m2.j("FinderMusicTopicHeaderUIC", "OpenLiteApp: " + str + " failed", null);
            String string = this.f266309f.getString(2);
            if (!(string == null || string.length() == 0)) {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", string);
                oq4.l.j(this.f266308e, "webview", ".ui.tools.WebViewUI", intent, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
