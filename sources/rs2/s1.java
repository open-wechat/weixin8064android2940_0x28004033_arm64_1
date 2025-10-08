package rs2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import java.util.List;
import r53.i3;

/* loaded from: classes9.dex */
public class s1 extends js2.g {

    /* renamed from: q, reason: collision with root package name */
    public fs2.w f349152q;

    /* renamed from: r, reason: collision with root package name */
    public d3 f349153r;

    /* renamed from: s, reason: collision with root package name */
    public String f349154s;

    /* renamed from: t, reason: collision with root package name */
    public CharSequence f349155t;

    /* renamed from: u, reason: collision with root package name */
    public CharSequence f349156u;

    /* renamed from: v, reason: collision with root package name */
    public CharSequence f349157v;

    /* renamed from: w, reason: collision with root package name */
    public final r1 f349158w;

    /* renamed from: x, reason: collision with root package name */
    public final q1 f349159x;

    public s1(int i16) {
        super(2, i16);
        this.f349158w = new r1(this);
        this.f349159x = new q1(this);
    }

    @Override // js2.g
    public void a(Context context, js2.e eVar, Object... objArr) {
        this.f349154s = this.f349152q.f233145e;
        this.f349153r = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(this.f349154s, true);
        try {
            m(context);
        } catch (Exception e16) {
            m2.n("MicroMsg.FTS.FTSWXChatroomDataItem", e16, "format text exception", new Object[0]);
            if (this.f349155t == null) {
                this.f349155t = es2.n.d(this.f349153r.h1());
            }
        }
    }

    @Override // js2.g
    public int e() {
        List list;
        fs2.w wVar = this.f349152q;
        if (wVar.f233143c != 38 || (list = wVar.f233154n) == null || list.size() <= 0) {
            return 0;
        }
        return ((fs2.k) list.get(0)).f233081b;
    }

    @Override // js2.g
    public int h() {
        return this.f349152q.f233158r;
    }

    @Override // js2.g
    public js2.f i() {
        return this.f349158w;
    }

    @Override // js2.g
    public boolean k() {
        return this.f349152q.f233159s;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x017a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m(android.content.Context r15) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rs2.s1.m(android.content.Context):void");
    }
}
