package jk2;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f280611d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeImageView f280612e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(TextView textView, WeImageView weImageView) {
        super(0);
        this.f280611d = textView;
        this.f280612e = weImageView;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = this.f280611d;
        if (textView != null) {
            textView.setVisibility(4);
        }
        ViewParent parent = this.f280612e.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            return Boolean.valueOf(viewGroup.post(new s(viewGroup)));
        }
        return null;
    }
}
