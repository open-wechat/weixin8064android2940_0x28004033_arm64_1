package u83;

import android.animation.Animator;
import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes3.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f371500d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f371501e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f371502f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f371503g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Activity activity, ImageView imageView, View view, TextView textView) {
        super(1);
        this.f371500d = activity;
        this.f371501e = imageView;
        this.f371502f = view;
        this.f371503g = textView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Animator it = (Animator) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.MultiTaskAnimHelper", "onAnimationEnd", null);
        it.removeAllListeners();
        m2.j("MicroMsg.MultiTaskAnimHelper", "animEnd", null);
        View view = this.f371502f;
        TextView textView = (TextView) view.findViewById(R.id.hbi);
        Activity activity = this.f371500d;
        Resources resources = activity.getResources();
        textView.setText(resources != null ? resources.getString(R.string.f48390o10) : null);
        textView.setVisibility(0);
        textView.setAlpha(0.0f);
        textView.animate().alpha(1.0f).setDuration(600L).setStartDelay(100L).start();
        TextView textView2 = this.f371503g;
        textView2.animate().alpha(0.0f).setDuration(600L).setStartDelay(100L).setListener(new a(new d(activity, this.f371501e, textView2, view), new e(activity, view, textView2))).start();
        return f0.f319900a;
    }
}
