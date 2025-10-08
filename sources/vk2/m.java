package vk2;

import android.widget.EditText;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f383840d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f383841e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(EditText editText, ImageView imageView) {
        super(0);
        this.f383840d = editText;
        this.f383841e = imageView;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f383840d.getText().toString().length() > 0;
        ImageView imageView = this.f383841e;
        if (z16) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        return oh5.f0.f319900a;
    }
}
