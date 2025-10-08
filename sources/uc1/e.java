package uc1;

import com.tencent.mm.plugin.appbrand.ui.privacy.use_record.AppBrandPrivacyUseRecordPage;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.ui.widget.dialog.r3;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class e extends vh5.l implements p {

    /* renamed from: d */
    public Object f372033d;

    /* renamed from: e */
    public Object f372034e;

    /* renamed from: f */
    public Object f372035f;

    /* renamed from: g */
    public Object f372036g;

    /* renamed from: h */
    public Object f372037h;

    /* renamed from: i */
    public Object f372038i;

    /* renamed from: m */
    public Object f372039m;

    /* renamed from: n */
    public Object f372040n;

    /* renamed from: o */
    public Object f372041o;

    /* renamed from: p */
    public Object f372042p;

    /* renamed from: q */
    public int f372043q;

    /* renamed from: r */
    public final /* synthetic */ AppBrandPrivacyUseRecordPage f372044r;

    /* renamed from: s */
    public final /* synthetic */ r3 f372045s;

    /* renamed from: t */
    public final /* synthetic */ rc1.a f372046t;

    /* renamed from: u */
    public final /* synthetic */ h0 f372047u;

    /* renamed from: v */
    public final /* synthetic */ k f372048v;

    /* renamed from: w */
    public final /* synthetic */ LoadMoreRecyclerView f372049w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppBrandPrivacyUseRecordPage appBrandPrivacyUseRecordPage, r3 r3Var, rc1.a aVar, h0 h0Var, k kVar, LoadMoreRecyclerView loadMoreRecyclerView, Continuation continuation) {
        super(2, continuation);
        this.f372044r = appBrandPrivacyUseRecordPage;
        this.f372045s = r3Var;
        this.f372046t = aVar;
        this.f372047u = h0Var;
        this.f372048v = kVar;
        this.f372049w = loadMoreRecyclerView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f372044r, this.f372045s, this.f372046t, this.f372047u, this.f372048v, this.f372049w, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00c2  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uc1.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
