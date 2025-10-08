package u83;

import android.animation.Animator;
import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes3.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f371483d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f371484e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f371485f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Activity activity, View view, TextView textView) {
        super(1);
        this.f371483d = activity;
        this.f371484e = view;
        this.f371485f = textView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Animator it = (Animator) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.MultiTaskAnimHelper", "actionBarTitle doFadeInAnim onAnimationCancel", null);
        it.removeAllListeners();
        j.f371507a.a(this.f371483d, this.f371484e, this.f371485f);
        return f0.f319900a;
    }
}
