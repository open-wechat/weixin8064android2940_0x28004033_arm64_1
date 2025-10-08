package m04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class m extends vh5.d {

    /* renamed from: d */
    public Object f301771d;

    /* renamed from: e */
    public Object f301772e;

    /* renamed from: f */
    public Object f301773f;

    /* renamed from: g */
    public Object f301774g;

    /* renamed from: h */
    public Object f301775h;

    /* renamed from: i */
    public Object f301776i;

    /* renamed from: m */
    public Object f301777m;

    /* renamed from: n */
    public Object f301778n;

    /* renamed from: o */
    public /* synthetic */ Object f301779o;

    /* renamed from: p */
    public final /* synthetic */ r f301780p;

    /* renamed from: q */
    public int f301781q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r rVar, Continuation continuation) {
        super(continuation);
        this.f301780p = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$1");
        this.f301779o = obj;
        this.f301781q |= Integer.MIN_VALUE;
        Object objC = this.f301780p.c(null, null, null, null, null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$1");
        return objC;
    }
}
