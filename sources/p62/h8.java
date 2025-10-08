package p62;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class h8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f324809d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h8(AppCompatActivity appCompatActivity) {
        super(0);
        this.f324809d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (WeImageView) this.f324809d.findViewById(R.id.tdq);
    }
}
