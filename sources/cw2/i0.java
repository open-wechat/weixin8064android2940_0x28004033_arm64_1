package cw2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ci;
import com.tencent.mm.ui.di;

/* loaded from: classes7.dex */
public final class i0 implements dw2.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f206519a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f206520b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f206521c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f206522d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f206523e;

    public i0(String str, kotlin.jvm.internal.c0 c0Var, zc1.e0 e0Var, Context context, j jVar) {
        this.f206519a = str;
        this.f206520b = c0Var;
        this.f206521c = e0Var;
        this.f206522d = context;
        this.f206523e = jVar;
    }

    @Override // dw2.w
    public final void a(boolean z16) {
        m2.j("GameLife.PluginGameLife", "setBlackListAssociateWithWAGame addBlackList userName:%s isSuccess:%b, dealWaGameTogether:%b ", this.f206519a, Boolean.valueOf(z16), Boolean.valueOf(this.f206520b.f292771d));
        if (z16) {
            this.f206521c.f443487a = Boolean.valueOf(!((Boolean) r4.f443487a).booleanValue());
        } else {
            co.a.makeText(this.f206522d, R.string.fq_, 0).show();
        }
        j jVar = this.f206523e;
        Object value = this.f206521c.f443487a;
        kotlin.jvm.internal.o.f(value, "value");
        boolean zBooleanValue = ((Boolean) value).booleanValue();
        di diVar = (di) jVar;
        diVar.getClass();
        diVar.f195410a.runOnUiThread(new ci(diVar, zBooleanValue));
    }
}
