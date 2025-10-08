package b45;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class t6 implements j2 {

    /* renamed from: a */
    public final /* synthetic */ g6 f12353a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.m f12354b;

    /* renamed from: c */
    public final /* synthetic */ WXMediaMessage f12355c;

    /* renamed from: d */
    public final /* synthetic */ LinkedList f12356d;

    /* renamed from: e */
    public final /* synthetic */ String f12357e;

    /* renamed from: f */
    public final /* synthetic */ String f12358f;

    /* renamed from: g */
    public final /* synthetic */ int f12359g;

    /* renamed from: h */
    public final /* synthetic */ boolean f12360h;

    /* renamed from: i */
    public final /* synthetic */ boolean f12361i;

    /* renamed from: j */
    public final /* synthetic */ String f12362j;

    /* renamed from: k */
    public final /* synthetic */ h6 f12363k;

    public t6(g6 g6Var, com.tencent.mm.pluginsdk.model.app.m mVar, WXMediaMessage wXMediaMessage, LinkedList linkedList, String str, String str2, int i16, boolean z16, boolean z17, String str3, h6 h6Var) {
        this.f12353a = g6Var;
        this.f12354b = mVar;
        this.f12355c = wXMediaMessage;
        this.f12356d = linkedList;
        this.f12357e = str;
        this.f12358f = str2;
        this.f12359g = i16;
        this.f12360h = z16;
        this.f12361i = z17;
        this.f12362j = str3;
        this.f12363k = h6Var;
    }

    @Override // b45.j2
    public final void a(String str, boolean z16) {
        g6 g6Var = this.f12353a;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SendWXMediaMessageHelper", "thumb img CDN upload fail!", null);
            if (g6Var != null) {
                g6.a(g6Var, 5, null, 2, null);
                return;
            }
            return;
        }
        if (g6Var != null) {
            g6.a(g6Var, 4, null, 2, null);
        }
        a7.f11973a.j(this.f12354b, this.f12355c, this.f12356d, this.f12357e, this.f12358f, this.f12359g, this.f12360h, this.f12361i, this.f12362j, str, null, this.f12353a, this.f12363k);
        if (g6Var != null) {
            g6.a(g6Var, 6, null, 2, null);
        }
    }
}
