package ki3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import wq4.lj0;

/* loaded from: classes13.dex */
public final class m4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f290137d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xh3.f0 f290138e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f290139f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ lj0 f290140g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(r4 r4Var, xh3.f0 f0Var, String str, lj0 lj0Var) {
        super(0);
        this.f290137d = r4Var;
        this.f290138e = f0Var;
        this.f290139f = str;
        this.f290140g = lj0Var;
    }

    @Override // di5.a
    public Object invoke() {
        r4 r4Var = this.f290137d;
        r4.b(r4Var);
        Intent intent = new Intent();
        intent.putExtra("key_thumb_path", this.f290138e.f423832a.f436946a.f221625e);
        intent.putExtra("key_bg_mix_task_id", this.f290139f);
        intent.putExtra("key_video_duration", this.f290140g.f404094d);
        intent.putExtra("key_extra_data", gi3.e.f247261c.f247263b);
        Context context = r4Var.f290243d;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).setResult(888, intent);
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).finish();
        return oh5.f0.f319900a;
    }
}
