package b45;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class w6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f12441d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f12442e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.m f12443f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WXMediaMessage f12444g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ LinkedList f12445h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f12446i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f12447m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f12448n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f12449o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f12450p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f12451q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f12452r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ g6 f12453s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w6(Context context, Intent intent, com.tencent.mm.pluginsdk.model.app.m mVar, WXMediaMessage wXMediaMessage, LinkedList linkedList, int i16, boolean z16, boolean z17, String str, int i17, String str2, int i18, g6 g6Var) {
        super(1);
        this.f12441d = context;
        this.f12442e = intent;
        this.f12443f = mVar;
        this.f12444g = wXMediaMessage;
        this.f12445h = linkedList;
        this.f12446i = i16;
        this.f12447m = z16;
        this.f12448n = z17;
        this.f12449o = str;
        this.f12450p = i17;
        this.f12451q = str2;
        this.f12452r = i18;
        this.f12453s = g6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Throwable {
        int iIntValue = ((Number) obj).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendWXMediaMessageHelper", "checkAndCopyFileIfNeed  callBack:" + iIntValue, null);
        a7 a7Var = a7.f11973a;
        if (iIntValue == 0 || iIntValue == 2) {
            a7Var.d(this.f12441d, this.f12442e, this.f12443f, this.f12444g, this.f12445h, this.f12446i, this.f12447m, this.f12448n, this.f12449o, this.f12450p, this.f12451q, this.f12452r, this.f12453s, (8192 & 8192) != 0 ? null : null);
        } else if (iIntValue == 3) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SendWXMediaMessageHelper", "sendWXMediaMessage fail, WXMediaMessage file check fail", null);
            g6 g6Var = this.f12453s;
            if (g6Var != null) {
                ((b5) g6Var).b(3, "cb_key_file_check_invalid");
            }
        }
        return oh5.f0.f319900a;
    }
}
