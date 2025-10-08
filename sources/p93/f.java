package p93;

import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import oh5.f0;

/* loaded from: classes9.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTaskInfo f325839d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f325840e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f325841f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f325842g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s0 f325843h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(MultiTaskInfo multiTaskInfo, ImageView imageView, ImageView imageView2, View view, s0 s0Var) {
        super(0);
        this.f325839d = multiTaskInfo;
        this.f325840e = imageView;
        this.f325841f = imageView2;
        this.f325842g = view;
        this.f325843h = s0Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        MultiTaskInfo multiTaskInfo = this.f325839d;
        multiTaskInfo.E0().set(7, Boolean.TRUE);
        ImageView imageView = this.f325840e;
        imageView.setVisibility(0);
        this.f325841f.setVisibility(8);
        this.f325842g.setBackgroundColor(this.f325843h.f20431e.getResources().getColor(R.color.f36278zf));
        imageView.setImageResource(o93.a.f317424a.b(multiTaskInfo.field_type));
        return f0.f319900a;
    }
}
