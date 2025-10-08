package ew1;

import android.widget.TextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f224355d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f224356e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeImageView f224357f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(TextView textView, int i16, WeImageView weImageView) {
        super(0);
        this.f224355d = textView;
        this.f224356e = i16;
        this.f224357f = weImageView;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f224356e;
        TextView textView = this.f224355d;
        if (textView != null) {
            textView.setTextColor(i16);
        }
        WeImageView weImageView = this.f224357f;
        if (weImageView != null) {
            weImageView.setIconColor(i16);
        }
        return f0.f319900a;
    }
}
